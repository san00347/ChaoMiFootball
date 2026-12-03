
package com.example.chaomifootball;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import android.view.View;

public class MainActivity extends Activity {

    int level = 1;
    int[] stats = {80, 80, 80, 80, 80, 80};
    String[] statNames = {"速度", "射门", "传球", "盘带", "防守", "体力"};

    long coins = 999999999L;
    long diamonds = 999999999L;
    int protectCards = 9999;
    int recruitedPlayers = 1;

    String playerName = "传奇前锋";

    LinearLayout root;
    TextView playerInfo;
    TextView resourceInfo;
    TextView statusInfo;
    TextView[] statViews = new TextView[6];

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(10, 28, 43));
        getWindow().setNavigationBarColor(Color.rgb(10, 28, 43));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.rgb(10, 28, 43));

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 28, 22, 30);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(Color.rgb(10, 28, 43));

        scroll.addView(root);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("⚽ 超迷足球");
        title.setTextSize(30);
        title.setTextColor(Color.WHITE);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title, matchWrap());

        TextView subtitle = new TextView(this);
        subtitle.setText("SUPER FOOTBALL");
        subtitle.setTextSize(12);
        subtitle.setTextColor(Color.rgb(120, 190, 220));
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle, matchWrap());

        addSpace(20);

        playerInfo = new TextView(this);
        playerInfo.setTextColor(Color.WHITE);
        playerInfo.setTextSize(23);
        playerInfo.setGravity(Gravity.CENTER);
        playerInfo.setTypeface(null, Typeface.BOLD);
        root.addView(playerInfo, matchWrap());

        addSpace(15);

        resourceInfo = new TextView(this);
        resourceInfo.setTextColor(Color.YELLOW);
        resourceInfo.setTextSize(16);
        resourceInfo.setGravity(Gravity.CENTER);
        root.addView(resourceInfo, matchWrap());

        addSpace(18);

        TextView statTitle = new TextView(this);
        statTitle.setText("🏆 球员六项属性");
        statTitle.setTextSize(19);
        statTitle.setTextColor(Color.WHITE);
        statTitle.setTypeface(null, Typeface.BOLD);
        root.addView(statTitle, matchWrap());

        for (int i = 0; i < 6; i++) {
            statViews[i] = new TextView(this);
            statViews[i].setTextColor(Color.WHITE);
            statViews[i].setTextSize(16);
            statViews[i].setPadding(14, 10, 14, 10);
            statViews[i].setBackground(makeBackground(
                Color.rgb(27, 55, 75), 12
            ));

            LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
            p.setMargins(0, 5, 0, 5);
            root.addView(statViews[i], p);
        }

        addSpace(18);

        addButton("⚡ 球员强化", () -> strengthen());
        addButton("🛡 使用保护卡", () -> {
            protectCards++;
            updateUI("保护卡增加一张！");
        });

        addButton("🎁 免费球员卡包", () -> {
            updateUI("卡包已开启！获得免费球员奖励！");
        });

        addButton("⭐ 免费招募球员", () -> {
            recruitedPlayers++;
            updateUI("招募成功！球队球员数量：" + recruitedPlayers);
        });

        addButton("👥 球队阵容", () -> {
            updateUI("球队阵容：\n" + playerName +
                "  等级 " + level +
                "\n球队球员数量：" + recruitedPlayers);
        });

        addButton("🏋 训练中心", () -> {
            updateUI("训练中心：\n当前综合能力：" + getPower() +
                "\n六项属性均可通过强化提升！");
        });

        addButton("🏠 返回主界面", () -> {
            updateUI("欢迎回到超迷足球！");
        });

        addSpace(15);

        statusInfo = new TextView(this);
        statusInfo.setTextColor(Color.rgb(170, 200, 215));
        statusInfo.setTextSize(14);
        statusInfo.setGravity(Gravity.CENTER);
        statusInfo.setPadding(8, 12, 8, 12);
        root.addView(statusInfo, matchWrap());

        updateUI("欢迎来到超迷足球！");
    }

    void strengthen() {
        if (Math.random() < 0.8) {
            int index = (int)(Math.random() * 6);
            int increase = 1 + (int)(Math.random() * 5);
            stats[index] += increase;
            level++;

            updateUI("强化成功！" + statNames[index] +
                " 增加 " + increase + " 点！");
        } else {
            if (protectCards > 0) {
                protectCards--;
                updateUI("强化失败！保护卡已生效，没有降级。");
            } else {
                int index = (int)(Math.random() * 6);
                if (stats[index] > 1) stats[index]--;
                updateUI("强化失败！" + statNames[index] + " 降低了 1 点。");
            }
        }
    }

    int getPower() {
        int total = 0;
        for (int value : stats) total += value;
        return total / 6;
    }

    void updateUI(String message) {
        playerInfo.setText(
            "🏆 " + playerName +
            "\n球员等级：" + level +
            "\n综合能力：" + getPower()
        );

        resourceInfo.setText(
            "金币：" + coins +
            "\n钻石：" + diamonds +
            "\n保护卡：" + protectCards
        );

        for (int i = 0; i < 6; i++) {
            statViews[i].setText(
                statNames[i] + "： " + stats[i]
            );
        }

        statusInfo.setText(message);
    }

    void addButton(String name, Runnable action) {
        TextView button = new TextView(this);
        button.setText(name);
        button.setTextSize(18);
        button.setTextColor(Color.WHITE);
        button.setGravity(Gravity.CENTER);
        button.setTypeface(null, Typeface.BOLD);
        button.setPadding(12, 12, 12, 12);
        button.setBackground(makeBackground(
            Color.rgb(20, 95, 150), 18
        ));
        button.setClickable(true);
        button.setFocusable(true);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, 58);
        p.setMargins(0, 7, 0, 7);

        root.addView(button, p);
        button.setOnClickListener(v -> action.run());
    }

    GradientDrawable makeBackground(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(radius);
        return bg;
    }

    LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(-1, -2);
    }

    void addSpace(int height) {
        View space = new View(this);
        root.addView(space,
            new LinearLayout.LayoutParams(1, height));
    }
}
