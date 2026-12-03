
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

    int[] stats = {95, 94, 96, 98, 40, 85};
    String[] statNames = {"速度", "射门", "传球", "盘带", "防守", "体力"};

    String[] active = {
        "梅西", "C罗", "姆巴佩", "哈兰德",
        "贝林厄姆", "维尼修斯", "萨拉赫", "凯恩"
    };

    String[] legends = {
        "齐达内", "罗纳尔多", "贝克汉姆",
        "罗纳尔迪尼奥", "马拉多纳", "亨利",
        "罗伯特·巴乔", "卡卡"
    };

    ArrayList<String> players = new ArrayList<>();
    Random random = new Random();

    LinearLayout root, content;
    TextView message;
    String page = "主页";
    String selected = "梅西";

    int gold = Color.rgb(235, 183, 65);
    int blue = Color.rgb(35, 125, 210);
    int dark = Color.rgb(9, 18, 37);

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().setStatusBarColor(dark);
        getWindow().setNavigationBarColor(dark);

        players.add("梅西");
        players.add("C罗");
        players.add("齐达内");

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(dark);

        TextView header = new TextView(this);
        header.setText("⚽  超迷足球 3.0");
        header.setTextSize(25);
        header.setTextColor(Color.WHITE);
        header.setTypeface(null, Typeface.BOLD);
        header.setGravity(Gravity.CENTER);
        header.setPadding(10, 20, 10, 20);
        root.addView(header);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(16, 12, 16, 25);
        scroll.addView(content);

        root.addView(scroll, new LinearLayout.LayoutParams(
            -1, 0, 1
        ));

        LinearLayout nav = new LinearLayout(this);
        nav.setBackgroundColor(Color.rgb(19, 35, 61));

        addNav(nav, "主页", "🏠");
        addNav(nav, "阵容", "👥");
        addNav(nav, "训练", "⚡");
        addNav(nav, "卡包", "🎁");

        root.addView(nav, new LinearLayout.LayoutParams(-1, 76));

        setContentView(root);
        showPage("主页");
    }

    GradientDrawable bg(int c1, int c2, int radius) {
        GradientDrawable d = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{c1, c2}
        );
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    void addNav(LinearLayout nav, String name, String emoji) {
        TextView t = text(emoji + "\n" + name, 16, Color.WHITE);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(null, Typeface.BOLD);
        nav.addView(t, new LinearLayout.LayoutParams(0, -1, 1));
        t.setOnClickListener(v -> showPage(name));
    }

    void showPage(String name) {
        page = name;
        content.removeAllViews();

        if (name.equals("主页")) home();
        if (name.equals("阵容")) squad();
        if (name.equals("训练")) training();
        if (name.equals("卡包")) packs();

        content.setFocusableInTouchMode(true);
        content.requestFocus();
    }

    void title(String value) {
        TextView t = text(value, 24, Color.WHITE);
        t.setTypeface(null, Typeface.BOLD);
        t.setPadding(4, 16, 4, 14);
        content.addView(t);
    }

    void panel(String value) {
        TextView t = text(value, 17, Color.WHITE);
        t.setPadding(18, 17, 18, 17);
        t.setBackground(bg(
            Color.rgb(30, 53, 87),
            Color.rgb(17, 35, 63), 18
        ));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 6, 0, 9);
        content.addView(t, p);
    }

    void button(String value, Runnable action) {
        TextView t = text(value, 19, Color.WHITE);
        t.setTypeface(null, Typeface.BOLD);
        t.setGravity(Gravity.CENTER);
        t.setPadding(12, 14, 12, 14);
        t.setBackground(bg(
            Color.rgb(28, 113, 195),
            Color.rgb(19, 69, 135), 18
        ));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, 66);
        p.setMargins(0, 7, 0, 7);
        content.addView(t, p);
        t.setOnClickListener(v -> action.run());
    }

    void card(String name, String type, int power) {
        boolean legend = type.contains("传奇");

        int c1 = legend
            ? Color.rgb(178, 113, 24)
            : Color.rgb(48, 91, 174);

        int c2 = legend
            ? Color.rgb(91, 46, 13)
            : Color.rgb(31, 39, 111);

        LinearLayout outer = new LinearLayout(this);
        outer.setOrientation(LinearLayout.VERTICAL);
        outer.setGravity(Gravity.CENTER);
        outer.setPadding(15, 18, 15, 18);
        outer.setBackground(bg(c1, c2, 22));

        TextView rarity = text(
            legend ? "✦  LEGEND  ✦" : "★  SUPER STAR  ★",
            15, Color.WHITE
        );
        rarity.setTypeface(null, Typeface.BOLD);
        outer.addView(rarity);

        TextView portrait = text("⚽", 66, Color.WHITE);
        portrait.setGravity(Gravity.CENTER);
        portrait.setPadding(0, 10, 0, 10);
        outer.addView(portrait);

        TextView nameView = text(name, 29, Color.WHITE);
        nameView.setGravity(Gravity.CENTER);
        nameView.setTypeface(null, Typeface.BOLD);
        outer.addView(nameView);

        TextView score = text(
            "综合能力  " + power,
            22, Color.rgb(255, 225, 125)
        );
        score.setGravity(Gravity.CENTER);
        score.setTypeface(null, Typeface.BOLD);
        outer.addView(score);

        TextView typeView = text(type, 15, Color.WHITE);
        typeView.setGravity(Gravity.CENTER);
        typeView.setPadding(0, 8, 0, 0);
        outer.addView(typeView);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 9, 0, 13);
        content.addView(outer, p);
    }

    void home() {
        title("🏆 我的足球俱乐部");

        LinearLayout banner = new LinearLayout(this);
        banner.setOrientation(LinearLayout.VERTICAL);
        banner.setPadding(20, 22, 20, 22);
        banner.setBackground(bg(
            Color.rgb(20, 106, 94),
            Color.rgb(9, 43, 60), 22
        ));

        TextView welcome = text(
            "SUPER FOOTBALL CLUB", 16, Color.WHITE
        );
        banner.addView(welcome);

        TextView team = text(
            "冠军之路，从这里开始！", 24, Color.WHITE
        );
        team.setTypeface(null, Typeface.BOLD);
        team.setPadding(0, 15, 0, 15);
        banner.addView(team);

        TextView resources = text(
            "金币  " + coins + "\n钻石  " + diamonds,
            17, Color.WHITE
        );
        banner.addView(resources);

        content.addView(banner);

        title("🌟 明星球员");

        card("梅西", "现役球星", 95);
        card("C罗", "现役球星", 94);
        card("齐达内", "经典传奇", 96);

        button("进入我的阵容  ➜", () -> showPage("阵容"));
        button("进入训练中心  ➜", () -> showPage("训练"));
        button("进入球员卡包  ➜", () -> showPage("卡包"));
    }

    void squad() {
        title("👥 我的梦幻阵容");
        panel("球队人数：" + players.size()
            + "\n球队等级：LV." + level);

        TextView pitch = text(
            "             ⚽\n\n"
            + "       前锋   前锋\n\n"
            + "           中场\n\n"
            + "     中场       中场\n\n"
            + "后卫   后卫   后卫   后卫\n\n"
            + "             门将",
            19, Color.WHITE
        );
        pitch.setGravity(Gravity.CENTER);
        pitch.setPadding(10, 25, 10, 25);
        pitch.setBackground(bg(
            Color.rgb(22, 111, 67),
            Color.rgb(9, 69, 43), 18
        ));
        content.addView(pitch);

        title("我的球员");

        for (String name : players) {
            final String chosen = name;
            boolean legend = contains(legends, name);
            card(name, legend ? "经典传奇" : "现役球星", 92);

            button("选择 " + name, () -> {
                selected = chosen;
                loadStats(chosen);
                showPage("训练");
            });
        }
    }

    void training() {
        title("⚡ 球员强化中心");

        card(selected,
            contains(legends, selected) ? "经典传奇" : "现役球星",
            getPower());

        panel("球员等级：LV." + level
            + "\n综合能力：" + getPower()
            + "\n保护卡：" + protectCards);

        title("六项球员能力");

        for (int i = 0; i < 6; i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(12, 10, 12, 10);
            row.setBackground(bg(
                Color.rgb(30, 53, 87),
                Color.rgb(17, 35, 63), 12
            ));

            TextView n = text(statNames[i], 17, Color.WHITE);
            row.addView(n, new LinearLayout.LayoutParams(
                0, -2, 1
            ));

            TextView value = text(
                String.valueOf(stats[i]), 20,
                Color.rgb(255, 211, 100)
            );
            value.setTypeface(null, Typeface.BOLD);
            row.addView(value);

            LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
            p.setMargins(0, 4, 0, 4);
            content.addView(row, p);
        }

        button("⚡ 开始强化", () -> strengthen());

        button("🛡 使用保护卡", () -> {
            protectCards++;
            showPage("训练");
            toast("保护卡增加一张！");
        });

        button("返回球员阵容", () -> showPage("阵容"));
    }

    void packs() {
        title("🎁 豪华球员卡包");

        panel("免费开包次数不限\n金币：" + coins
            + "\n钻石：" + diamonds);

        card("现役巨星卡包", "现役球星", 95);
        button("开启现役球星卡包", () -> openPack(false));

        card("经典传奇卡包", "经典传奇", 99);
        button("开启经典传奇卡包", () -> openPack(true));

        button("免费随机招募", () -> openPack(random.nextBoolean()));
    }

    void openPack(boolean legend) {
        String[] pool = legend ? legends : active;
        String name = pool[random.nextInt(pool.length)];

        players.add(name);
        showPage("卡包");
        toast("🎉 恭喜获得：" + name);
    }

    void strengthen() {
        if (random.nextInt(100) < 80) {
            int i = random.nextInt(6);
            int add = random.nextInt(5) + 1;
            stats[i] += add;
            level++;
            showPage("训练");
            toast("强化成功！" + statNames[i]
                + " +" + add);
        } else if (protectCards > 0) {
            protectCards--;
            showPage("训练");
            toast("强化失败，保护卡生效！");
        } else {
            int i = random.nextInt(6);
            if (stats[i] > 1) stats[i]--;
            showPage("训练");
            toast("强化失败！" + statNames[i] + " -1");
        }
    }

    void loadStats(String name) {
        if (name.equals("梅西")) {
            stats = new int[]{95,94,96,98,40,85};
        } else if (name.equals("C罗")) {
            stats = new int[]{92,98,82,90,45,92};
        } else if (name.equals("姆巴佩")) {
            stats = new int[]{99,94,85,96,38,90};
        } else if (name.equals("哈兰德")) {
            stats = new int[]{90,98,75,85,45,92};
        } else if (name.equals("齐达内")) {
            stats = new int[]{82,91,99,96,75,85};
        } else if (name.equals("罗纳尔多")) {
            stats = new int[]{96,98,85,97,35,88};
        } else {
            stats = new int[]{88,90,90,92,65,88};
        }
    }

    int getPower() {
        int total = 0;
        for (int s : stats) total += s;
        return total / 6;
    }

    boolean contains(String[] array, String value) {
        for (String s : array) {
            if (s.equals(value)) return true;
        }
        return false;
    }

    void toast(String value) {
        Toast.makeText(this, value, Toast.LENGTH_LONG).show();
    }
}
