
package com.example.chaomifootball;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import java.util.Random;

public class MainActivity extends Activity {

    int level = 1;
    int[] stats = {80, 80, 80, 80, 80, 80};
    int coins = 999999999;
    int diamonds = 999999999;
    int protectCards = 9999;
    int recruitedPlayers = 1;
    boolean protectNext = false;

    String playerName = "传奇前锋";
    String message = "欢迎来到超迷足球！";

    String[] statNames = {
        "速度", "射门", "传球", "盘带", "防守", "体力"
    };

    LinearLayout root;
    TextView info;
    Random random = new Random();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    int power() {
        int total = 0;
        for (int value : stats) total += value;
        return total / 6;
    }

    void showHome() {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 25, 24, 30);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(Color.rgb(10, 29, 48));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("⚽ 超迷足球");
        title.setTextSize(30);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        addText("独立测试版 1.0", 15, Color.LTGRAY);
        addText("💰 金币：无限       💎 钻石：无限", 18, Color.YELLOW);

        addText("🏆 " + playerName, 25, Color.WHITE);
        addText("球员等级：" + level, 19, Color.WHITE);
        addText("综合能力：" + power(), 23, Color.YELLOW);

        addText("━━━━ 六项球员属性 ━━━━", 19, Color.CYAN);

        for (int i = 0; i < 6; i++) {
            addText(statNames[i] + "：" + stats[i], 18, Color.WHITE);
        }

        addText("保护卡：" + protectCards + " 张", 17, Color.GREEN);
        addText(message, 16, Color.YELLOW);

        addButton("⚡ 球员强化", () -> upgrade());
        addButton("🛡 使用保护卡", () -> useProtect());
        addButton("🎁 免费卡包", () -> openPack());
        addButton("⚽ 免费招募球员", () -> recruit());
        addButton("🏆 球队阵容", () -> showTeam());
        addButton("🏋 训练中心", () -> train());
        addButton("🔄 返回主界面", () -> {
            message = "欢迎回来！";
            showHome();
        });

        setContentView(scroll);
    }

    void addText(String text, int size, int color) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER);
        view.setPadding(5, 10, 5, 10);
        root.addView(view);
    }

    void addButton(String name, Runnable action) {
        Button button = new Button(this);
        button.setText(name);
        button.setTextSize(17);
        root.addView(button, new LinearLayout.LayoutParams(
            -1, 58
        ));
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
                message = "强化失败！保护卡已生效，等级没有下降。";
            } else {
                level = Math.max(1, level - 1);
                message = "强化失败！球员等级下降了。";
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
            "传奇前锋", "超级射手", "黄金中场",
            "铁血后卫", "闪电边锋", "全能球王"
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
        message = "免费招募成功！球队球员数量：" + recruitedPlayers;
        showHome();
    }

    void showTeam() {
        new AlertDialog.Builder(this)
            .setTitle("🏆 球队阵容")
            .setMessage(
                "主力球员：" + playerName +
                "\n等级：" + level +
                "\n综合能力：" + power() +
                "\n球队球员数量：" + recruitedPlayers
            )
            .setPositiveButton("返回", (d, w) -> showHome())
            .show();
    }

    void train() {
        for (int i = 0; i < 6; i++) {
            stats[i] += 2;
        }

        message = "训练完成！六项属性全部提升 2 点。";
        showHome();
    }
}
