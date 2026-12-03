
package com.example.chaomifootball;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.res.ColorStateList;
import android.view.Gravity;
import android.widget.*;
import java.util.Random;

public class MainActivity extends Activity {

    int level = 1;
    int[] stats = {80, 80, 80, 80, 80, 80};

    final long coins = 999999999L;
    final long diamonds = 999999999L;

    int protectCards = 9999;
    int recruitedPlayers = 1;

    String playerName = "传奇前锋";
    String message = "欢迎来到超迷足球！";

    String[] statNames = {
        "速度", "射门", "传球",
        "盘带", "防守", "体力"
    };

    LinearLayout root;
    Random random = new Random();
    boolean protectNext = false;

    final int BACKGROUND = Color.rgb(9, 24, 43);
    final int BLUE = Color.rgb(20, 83, 133);
    final int GOLD = Color.rgb(255, 204, 65);

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    int getPower() {
        int total = 0;
        for (int value : stats) total += value;
        return total / 6;
    }

    void showHome() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 25, 22, 30);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(BACKGROUND);

        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("⚽ 超迷足球");
        title.setTextSize(31);
        title.setTextColor(GOLD);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 10, 0, 15);
        root.addView(title);

        addText("独立足球经理测试版 1.1", 15, Color.LTGRAY);
        addText("━━━━━━━━━━━━━━━━", 16, GOLD);

        addText("💰 金币：无限", 19, GOLD);
        addText("💎 钻石：无限", 19, Color.CYAN);

        addText("🏆 球员信息", 23, GOLD);
        addText(playerName, 26, Color.WHITE);
        addText("球员等级：" + level, 19, Color.WHITE);
        addText("综合能力：" + getPower(), 24, GOLD);

        addText("━━━━ 六项球员属性 ━━━━", 20, Color.CYAN);

        for (int i = 0; i < 6; i++) {
            addStat(statNames[i], stats[i]);
        }

        addText("🛡 保护卡：" + protectCards, 18, Color.GREEN);
        addText("球队人数：" + recruitedPlayers, 18, Color.WHITE);

        addText("━━━━ 游戏功能 ━━━━", 20, GOLD);

        addButton("⚡ 球员强化", () -> upgrade());
        addButton("🛡 使用保护卡", () -> useProtect());
        addButton("🎁 免费球员卡包", () -> openPack());
        addButton("⚽ 免费招募球员", () -> recruit());
        addButton("🏆 球队阵容", () -> showTeam());
        addButton("🏋 训练中心", () -> train());

        addText(message, 17, GOLD);

        setContentView(scroll);
    }

    void addText(String text, int size, int color) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER);
        view.setPadding(5, 9, 5, 9);
        root.addView(view);
    }

    void addStat(String name, int value) {
        TextView view = new TextView(this);
        view.setText(name + "：" + value);
        view.setTextSize(18);
        view.setTextColor(Color.WHITE);
        view.setGravity(Gravity.CENTER);
        view.setPadding(5, 8, 5, 8);
        root.addView(view);

        ProgressBar bar = new ProgressBar(
            this, null,
            android.R.attr.progressBarStyleHorizontal
        );
        bar.setMax(200);
        bar.setProgress(Math.min(value, 200));
        bar.setProgressTintList(
            ColorStateList.valueOf(GOLD)
        );
        bar.setProgressBackgroundTintList(
            ColorStateList.valueOf(Color.DKGRAY)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, 12);
        params.setMargins(8, 0, 8, 8);
        root.addView(bar, params);
    }

    void addButton(String name, Runnable action) {
        Button button = new Button(this);
        button.setText(name);
        button.setTextSize(17);
        button.setTextColor(Color.WHITE);
        button.setAllCaps(false);
        button.setTypeface(null, Typeface.BOLD);

        button.setBackgroundTintList(
            ColorStateList.valueOf(BLUE)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, 62);

        params.setMargins(0, 7, 0, 7);

        root.addView(button, params);
        button.setOnClickListener(v -> action.run());
    }

    void upgrade() {
        if (random.nextInt(100) < 80) {
            level++;

            String result = "强化成功！\n";

            for (int i = 0; i < 6; i++) {
                int increase = 1 + random.nextInt(5);
                stats[i] += increase;
                result += statNames[i] + " +" + increase + "\n";
            }

            message = result;
        } else {
            if (protectNext && protectCards > 0) {
                protectCards--;
                message = "强化失败！保护卡生效，等级没有下降。";
            } else {
                level = Math.max(1, level - 1);
                message = "强化失败！球员等级下降。";
            }
        }

        protectNext = false;
        showHome();
    }

    void useProtect() {
        if (protectCards > 0) {
            protectNext = true;
            message = "保护卡已启用！下一次强化失败时保护等级。";
        } else {
            message = "保护卡不足！";
        }

        showHome();
    }

    void openPack() {
        String[] names = {
            "传奇前锋", "超级射手",
            "黄金中场", "铁血后卫",
            "闪电边锋", "全能球王"
        };

        playerName = names[random.nextInt(names.length)];

        for (int i = 0; i < 6; i++) {
            stats[i] = 70 + random.nextInt(41);
        }

        level = 1;
        message = "🎉 免费开包成功！获得：" + playerName;

        showHome();
    }

    void recruit() {
        recruitedPlayers++;
        message = "免费招募成功！球队人数：" + recruitedPlayers;
        showHome();
    }

    void showTeam() {
        new AlertDialog.Builder(this)
            .setTitle("🏆 球队阵容")
            .setMessage(
                "主力球员：" + playerName +
                "\n等级：" + level +
                "\n综合能力：" + getPower() +
                "\n球队人数：" + recruitedPlayers
            )
            .setPositiveButton("返回", (d, w) -> showHome())
            .show();
    }

    void train() {
        for (int i = 0; i < 6; i++) {
            stats[i] += 2;
        }

        message = "训练完成！六项属性各增加 2 点。";
        showHome();
    }
}
