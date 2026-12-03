
package com.example.chaomifootball;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends Activity {

    int coins = 999999999;
    int diamonds = 999999999;
    int protectCards = 9999;
    int level = 1;

    int[] stats = {90, 90, 90, 90, 70, 85};
    String[] statNames = {"速度", "射门", "传球", "盘带", "防守", "体力"};

    String[] currentPlayers = {
        "梅西", "C罗", "姆巴佩", "哈兰德",
        "贝林厄姆", "维尼修斯"
    };

    String[] legendPlayers = {
        "齐达内", "罗纳尔多", "贝克汉姆",
        "罗纳尔迪尼奥", "马拉多纳", "亨利"
    };

    ArrayList<String> myPlayers = new ArrayList<>();
    Random random = new Random();

    LinearLayout main;
    LinearLayout content;
    TextView message;
    String currentPage = "主页";

    int selectedPlayer = 0;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(12, 22, 42));
        getWindow().setNavigationBarColor(Color.rgb(12, 22, 42));

        myPlayers.add("梅西");
        myPlayers.add("C罗");
        myPlayers.add("齐达内");

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setBackgroundColor(Color.rgb(12, 22, 42));

        TextView header = new TextView(this);
        header.setText("⚽ 超迷足球 2.0");
        header.setTextSize(25);
        header.setTextColor(Color.WHITE);
        header.setGravity(Gravity.CENTER);
        header.setTypeface(null, Typeface.BOLD);
        header.setPadding(10, 20, 10, 20);
        main.addView(header);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(16, 12, 16, 18);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(content);

        main.addView(scroll, new LinearLayout.LayoutParams(
            -1, 0, 1
        ));

        LinearLayout nav = new LinearLayout(this);
        nav.setOrientation(LinearLayout.HORIZONTAL);
        nav.setBackgroundColor(Color.rgb(22, 38, 65));

        addNav(nav, "主页", "🏠");
        addNav(nav, "阵容", "👥");
        addNav(nav, "训练", "⚡");
        addNav(nav, "卡包", "🎁");

        main.addView(nav, new LinearLayout.LayoutParams(-1, 65));

        setContentView(main);
        showPage("主页");
    }

    void addNav(LinearLayout nav, String page, String icon) {
        TextView button = new TextView(this);
        button.setText(icon + "\n" + page);
        button.setTextColor(Color.WHITE);
        button.setTextSize(14);
        button.setGravity(Gravity.CENTER);
        nav.addView(button, new LinearLayout.LayoutParams(
            0, -1, 1
        ));
        button.setOnClickListener(v -> showPage(page));
    }

    void showPage(String page) {
        currentPage = page;
        content.removeAllViews();

        if (page.equals("主页")) showHome();
        if (page.equals("阵容")) showSquad();
        if (page.equals("训练")) showTraining();
        if (page.equals("卡包")) showPacks();
    }

    void showHome() {
        addTitle("🏆 我的足球俱乐部");

        addPanel("俱乐部等级：LV." + level
            + "\n金币：" + coins
            + "\n钻石：" + diamonds
            + "\n保护卡：" + protectCards);

        addTitle("⭐ 我的球星");

        addPlayerCard("梅西", "现役球星", 95);
        addPlayerCard("C罗", "现役球星", 94);
        addPlayerCard("齐达内", "经典传奇", 96);

        addButton("进入球员阵容", () -> showPage("阵容"));
        addButton("进入训练中心", () -> showPage("训练"));
        addButton("打开球员卡包", () -> showPage("卡包"));
    }

    void showSquad() {
        addTitle("👥 球员阵容");
        addPanel("球队球员数量：" + myPlayers.size());

        for (int i = 0; i < myPlayers.size(); i++) {
            final int index = i;
            String name = myPlayers.get(i);
            addPlayerCard(name, "我的球队球员", 90 + random.nextInt(8));

            addButton("选择 " + name, () -> {
                selectedPlayer = index;
                if (name.equals("梅西")) {
                    stats = new int[]{95, 94, 96, 98, 40, 85};
                } else if (name.equals("C罗")) {
                    stats = new int[]{92, 98, 82, 90, 45, 92};
                } else {
                    stats = new int[]{85, 88, 98, 95, 70, 85};
                }
                showPage("训练");
            });
        }
    }

    void showTraining() {
        String name = myPlayers.get(
            Math.min(selectedPlayer, myPlayers.size() - 1)
        );

        addTitle("⚡ 球员训练中心");
        addPlayerCard(name, "当前训练球员", getPower());

        addPanel("球员等级：" + level
            + "\n综合能力：" + getPower()
            + "\n保护卡：" + protectCards);

        addTitle("六项球员属性");

        for (int i = 0; i < 6; i++) {
            addPanel(statNames[i] + "：" + stats[i]);
        }

        addButton("⚡ 开始球员强化", () -> strengthen());
        addButton("🛡 增加保护卡", () -> {
            protectCards++;
            showTraining();
            showMessage("保护卡增加一张！");
        });
    }

    void showPacks() {
        addTitle("🎁 球员卡包中心");
        addPanel("金币：" + coins + "\n钻石：" + diamonds);

        addPlayerCard("现役球星卡包", "包含梅西、C罗、姆巴佩等", 90);
        addButton("免费开启现役球星卡包", () -> openPack(false));

        addPlayerCard("经典传奇卡包", "包含齐达内、大罗、贝克汉姆等", 95);
        addButton("免费开启经典传奇卡包", () -> openPack(true));

        addButton("免费球员招募", () -> {
            String name = currentPlayers[
                random.nextInt(currentPlayers.length)
            ];
            recruit(name);
        });
    }

    void openPack(boolean legend) {
        String[] pool = legend ? legendPlayers : currentPlayers;
        String name = pool[random.nextInt(pool.length)];
        recruit(name);
    }

    void recruit(String name) {
        myPlayers.add(name);
        showPage("卡包");
        showMessage("🎉 招募成功！获得球员：" + name);
    }

    void strengthen() {
        if (random.nextInt(100) < 80) {
            int index = random.nextInt(6);
            int increase = 1 + random.nextInt(5);
            stats[index] += increase;
            level++;
            showTraining();
            showMessage("强化成功！" + statNames[index]
                + " 增加 " + increase + " 点！");
        } else {
            if (protectCards > 0) {
                protectCards--;
                showTraining();
                showMessage("强化失败，保护卡已生效！");
            } else {
                int index = random.nextInt(6);
                if (stats[index] > 1) stats[index]--;
                showTraining();
                showMessage("强化失败！" + statNames[index]
                    + " 降低 1 点。");
            }
        }
    }

    int getPower() {
        int total = 0;
        for (int value : stats) total += value;
        return total / 6;
    }

    void addTitle(String text) {
        TextView title = new TextView(this);
        title.setText(text);
        title.setTextSize(21);
        title.setTextColor(Color.WHITE);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(4, 14, 4, 12);
        content.addView(title);
    }

    void addPanel(String text) {
        TextView panel = new TextView(this);
        panel.setText(text);
        panel.setTextSize(16);
        panel.setTextColor(Color.WHITE);
        panel.setPadding(16, 15, 16, 15);
        panel.setBackground(background(
            Color.rgb(29, 49, 78), 14
        ));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 5, 0, 7);
        content.addView(panel, p);
    }

    void addPlayerCard(String name, String type, int power) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(15, 18, 15, 18);
        card.setBackground(background(
            Color.rgb(36, 68, 105), 18
        ));

        TextView star = new TextView(this);
        star.setText("⭐");
        star.setTextSize(25);
        star.setGravity(Gravity.CENTER);
        card.addView(star);

        TextView player = new TextView(this);
        player.setText(name);
        player.setTextSize(25);
        player.setTextColor(Color.WHITE);
        player.setTypeface(null, Typeface.BOLD);
        player.setGravity(Gravity.CENTER);
        card.addView(player);

        TextView info = new TextView(this);
        info.setText(type + "\n综合能力 " + power);
        info.setTextSize(15);
        info.setTextColor(Color.rgb(230, 220, 170));
        info.setGravity(Gravity.CENTER);
        card.addView(info);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 7, 0, 10);
        content.addView(card, p);
    }

    void addButton(String text, Runnable action) {
        TextView button = new TextView(this);
        button.setText(text);
        button.setTextSize(17);
        button.setTextColor(Color.WHITE);
        button.setTypeface(null, Typeface.BOLD);
        button.setGravity(Gravity.CENTER);
        button.setPadding(10, 12, 10, 12);
        button.setBackground(background(
            Color.rgb(25, 105, 165), 16
        ));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, 58);
        p.setMargins(0, 7, 0, 7);
        content.addView(button, p);

        button.setOnClickListener(v -> action.run());
    }

    GradientDrawable background(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(radius);
        return bg;
    }

    void showMessage(String text) {
        Toast.makeText(this, text, Toast.LENGTH_LONG).show();
    }
}
