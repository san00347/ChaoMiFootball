package com.example.chaomifootball;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    int level = 1;
    int power = 80;
    int coins = 999999;
    TextView info, player;
    LinearLayout root;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(24, 35, 24, 24);
        root.setBackgroundColor(Color.rgb(12, 32, 48));

        TextView title = new TextView(this);
        title.setText("⚽ 超迷足球");
        title.setTextSize(30);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        player = new TextView(this);
        player.setText("\n🏆 传奇前锋\n\n球员等级：1\n综合能力：80\n");
        player.setTextSize(23);
        player.setTextColor(Color.WHITE);
        player.setGravity(Gravity.CENTER);
        root.addView(player);

        info = new TextView(this);
        info.setText("金币：" + coins + "\n强化成功后随机提升六项属性");
        info.setTextSize(17);
        info.setTextColor(Color.YELLOW);
        info.setGravity(Gravity.CENTER);
        root.addView(info);

        addButton("球员强化", () -> {
            level++;
            power += 1 + (int)(Math.random() * 6);
            player.setText("\n🏆 传奇前锋\n\n球员等级：" + level + "\n综合能力：" + power + "\n");
            info.setText("强化成功！\n金币：" + coins);
        });
        addButton("球员卡包", () -> info.setText("卡包中心\n球员招募功能正在开发中"));
        addButton("球队阵容", () -> info.setText("球队阵容\n传奇前锋 · 等级 " + level));
        addButton("训练中心", () -> info.setText("训练中心\n综合能力：" + power));
        addButton("返回主界面", () -> info.setText("欢迎回来！\n金币：" + coins));
        setContentView(root);
    }

    void addButton(String name, Runnable action) {
        Button button = new Button(this);
        button.setText(name);
        button.setTextSize(17);
        root.addView(button, new LinearLayout.LayoutParams(-1, 60));
        button.setOnClickListener(v -> action.run());
    }
}
