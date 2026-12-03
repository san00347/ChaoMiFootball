
package com.example.chaomifootball;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {

    int dark = Color.rgb(8, 20, 34);
    int gold = Color.rgb(255, 205, 90);
    int coins = 999999999;
    int diamonds = 999999999;
    int protectCards = 9999;
    int level = 1;

    String[] positions = {
        "门将", "左后卫", "中后卫", "中后卫",
        "右后卫", "左中场", "中场", "右中场",
        "左边锋", "中锋", "右边锋"
    };

    float[][] places = {
        {0.50f,0.91f},
        {0.18f,0.73f},{0.39f,0.76f},
        {0.61f,0.76f},{0.82f,0.73f},
        {0.22f,0.51f},{0.50f,0.55f},
        {0.78f,0.51f},
        {0.20f,0.27f},{0.50f,0.23f},
        {0.80f,0.27f}
    };

    String[] pool = {
        "梅西","C罗","姆巴佩","哈兰德",
        "贝林厄姆","维尼修斯","萨拉赫","凯恩",
        "齐达内","罗纳尔多","贝克汉姆",
        "罗纳尔迪尼奥","马拉多纳","亨利",
        "卡卡","罗伯特·巴乔","内马尔",
        "莫德里奇","德布劳内","范戴克",
        "诺伊尔","阿利松","佩德里"
    };

    String[] lineup = {
        "诺伊尔","阿什拉夫","范戴克","鲁本·迪亚斯",
        "阿方索·戴维斯","贝林厄姆","德布劳内",
        "莫德里奇","姆巴佩","哈兰德","梅西"
    };

    int[] stats = {95,94,96,98,40,85};
    String[] statNames = {"速度","射门","传球","盘带","防守","体力"};

    LinearLayout root, content;
    TextView balance;
    String selected = "梅西";

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().setStatusBarColor(dark);
        getWindow().setNavigationBarColor(dark);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(dark);

        TextView header = new TextView(this);
        header.setText("⚽  超迷足球 4.0");
        header.setTextColor(Color.WHITE);
        header.setTextSize(27);
        header.setTypeface(null, 1);
        header.setGravity(Gravity.CENTER);
        header.setPadding(8,20,8,20);
        root.addView(header);

        balance = new TextView(this);
        balance.setText("💰 金币 999999999     💎 钻石 999999999");
        balance.setTextColor(gold);
        balance.setTextSize(15);
        balance.setGravity(Gravity.CENTER);
        balance.setPadding(5,5,5,12);
        root.addView(balance);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(14,10,14,20);
        scroll.addView(content);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));

        LinearLayout nav = new LinearLayout(this);
        nav.setBackgroundColor(Color.rgb(18,35,57));

        addNav(nav,"主页","🏠");
        addNav(nav,"阵容","⚽");
        addNav(nav,"训练","⚡");
        addNav(nav,"卡包","🎁");

        root.addView(nav,new LinearLayout.LayoutParams(-1,76));

        setContentView(root);
        showPage("主页");
    }

    GradientDrawable shape(int c1,int c2,int radius) {
        GradientDrawable d = new GradientDrawable(
            GradientDrawable.Orientation.TOP_BOTTOM,
            new int[]{c1,c2});
        d.setCornerRadius(radius);
        return d;
    }

    TextView makeText(String s,int size,int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    void addNav(LinearLayout nav,String name,String emoji) {
        TextView t = makeText(emoji+"\n"+name,17,Color.WHITE);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(null,1);
        nav.addView(t,new LinearLayout.LayoutParams(0,-1,1));
        t.setOnClickListener(v -> showPage(name));
    }

    void showPage(String name) {
        content.removeAllViews();

        if(name.equals("主页")) home();
        if(name.equals("阵容")) squad();
        if(name.equals("训练")) training();
        if(name.equals("卡包")) packs();
    }

    void heading(String s) {
        TextView t = makeText(s,25,Color.WHITE);
        t.setTypeface(null,1);
        t.setPadding(4,15,4,12);
        content.addView(t);
    }

    void panel(String s) {
        TextView t = makeText(s,18,Color.WHITE);
        t.setPadding(17,17,17,17);
        t.setBackground(shape(
            Color.rgb(36,62,94),
            Color.rgb(17,34,58),18));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,7,0,10);
        content.addView(t,p);
    }

    void bigButton(String s,Runnable action) {
        TextView t = makeText(s,20,Color.WHITE);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(null,1);
        t.setBackground(shape(
            Color.rgb(35,125,210),
            Color.rgb(17,69,137),18));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,68);
        p.setMargins(0,7,0,7);
        content.addView(t,p);
        t.setOnClickListener(v -> action.run());
    }

    void home() {
        heading("🏆 我的足球俱乐部");

        TextView banner = makeText(
            "SUPER FOOTBALL CLUB\n\n冠军之路，从这里开始！\n\n"
            +"俱乐部等级  LV."+level,
            23,Color.WHITE);
        banner.setGravity(Gravity.CENTER);
        banner.setTypeface(null,1);
        banner.setPadding(15,35,15,35);
        banner.setBackground(shape(
            Color.rgb(18,116,92),
            Color.rgb(7,47,56),24));
        content.addView(banner);

        heading("🌟 我的梦幻球队");
        panel("首发阵容：4-3-3\n球队人数："+lineup.length);
        bigButton("⚽ 进入球场 · 调整阵容",() -> showPage("阵容"));
        bigButton("⚡ 球员强化训练",() -> showPage("训练"));
        bigButton("🎁 免费开启球员卡包",() -> showPage("卡包"));
    }

    void squad() {
        heading("⚽ 我的梦幻阵容");
        panel("阵型：4-3-3    点击球员位置即可换人");

        PitchView pitch = new PitchView();
        LinearLayout.LayoutParams pp =
            new LinearLayout.LayoutParams(-1,570);
        pp.setMargins(0,5,0,12);
        content.addView(pitch,pp);

        heading("👥 首发球员名单");

        for(int i=0;i<lineup.length;i++) {
            final int index=i;
            TextView item = makeText(
                positions[i]+"    "+lineup[i]+"     ✏️",
                18,Color.WHITE);
            item.setPadding(14,15,14,15);
            item.setBackground(shape(
                Color.rgb(30,55,83),
                Color.rgb(16,34,56),14));
            LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1,-2);
            p.setMargins(0,4,0,4);
            content.addView(item,p);
            item.setOnClickListener(v -> choosePlayer(index));
        }

        bigButton("🔄 重置为初始阵容",() -> {
            lineup = new String[]{
                "诺伊尔","阿什拉夫","范戴克","鲁本·迪亚斯",
                "阿方索·戴维斯","贝林厄姆","德布劳内",
                "莫德里奇","姆巴佩","哈兰德","梅西"
            };
            showPage("阵容");
            toast("阵容已重置");
        });
    }

    class PitchView extends View {
        Paint p = new Paint(3);
        RectF field = new RectF();

        PitchView() {
            super(MainActivity.this);
            setLayerType(View.LAYER_TYPE_SOFTWARE,null);
        }

        void line(Canvas c,float x1,float y1,float x2,float y2) {
            p.setColor(Color.argb(210,255,255,255));
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(2);
            c.drawLine(x1,y1,x2,y2,p);
            p.setStyle(Paint.Style.FILL);
        }

        @Override
        protected void onDraw(Canvas c) {
            super.onDraw(c);
            float w=getWidth(), h=getHeight();

            p.setShader(new LinearGradient(
                0,0,w,h,
                Color.rgb(30,145,75),
                Color.rgb(5,77,42),
                Shader.TileMode.CLAMP));
            c.drawRoundRect(0,0,w,h,22,22,p);
            p.setShader(null);

            for(int i=0;i<8;i++) {
                p.setColor(i%2==0
                    ? Color.argb(35,255,255,255)
                    : Color.argb(15,0,0,0));
                c.drawRect(0,i*h/8,w,(i+1)*h/8,p);
            }

            p.setColor(Color.argb(220,255,255,255));
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(2.5f);
            c.drawRoundRect(12,12,w-12,h-12,5,5,p);
            c.drawLine(12,h/2,w-12,h/2,p);
            c.drawCircle(w/2,h/2,48,p);
            c.drawRect(w*.25f,12,w*.75f,h*.18f,p);
            c.drawRect(w*.25f,h*.82f,w*.75f,h-12,p);
            c.drawRect(w*.39f,12,w*.61f,h*.08f,p);
            c.drawRect(w*.39f,h*.92f,w*.61f,h-12,p);
            p.setStyle(Paint.Style.FILL);

            for(int i=0;i<11;i++) {
                float x=places[i][0]*w;
                float y=places[i][1]*h;
                float r=22;

                p.setShadowLayer(8,0,4,Color.BLACK);
                p.setColor(i==0
                    ? Color.rgb(245,190,55)
                    : Color.rgb(29,113,220));
                c.drawCircle(x,y,r,p);
                p.clearShadowLayer();

                p.setColor(Color.WHITE);
                p.setTextAlign(Paint.Align.CENTER);
                p.setTypeface(Typeface.DEFAULT_BOLD);
                p.setTextSize(15);
                c.drawText(""+(i+1),x,y+5,p);

                p.setColor(Color.WHITE);
                p.setTextSize(12);
                String n=lineup[i];
                if(n.length()>5) n=n.substring(0,5);
                c.drawText(n,x,y+37,p);
            }
        }

        @Override
        public boolean onTouchEvent(android.view.MotionEvent e) {
            if(e.getAction()==MotionEvent.ACTION_UP) {
                float w=getWidth(),h=getHeight();
                int best=-1;
                float distance=Float.MAX_VALUE;

                for(int i=0;i<11;i++) {
                    float dx=e.getX()-places[i][0]*w;
                    float dy=e.getY()-places[i][1]*h;
                    float d=dx*dx+dy*dy;
                    if(d<distance) {
                        distance=d;
                        best=i;
                    }
                }

                if(best>=0 && distance<95*95) {
                    choosePlayer(best);
                }
                return true;
            }
            return true;
        }
    }

    void choosePlayer(int index) {
        String[] options = pool.clone();

        new AlertDialog.Builder(this)
            .setTitle("选择球员 · "+positions[index])
            .setItems(options,(dialog,which) -> {
                lineup[index]=options[which];
                showPage("阵容");
                toast("已换上："+options[which]);
            })
            .setNegativeButton("取消",null)
            .show();
    }

    void training() {
        heading("⚡ 球员强化中心");
        panel("当前球员："+selected+"\n等级：LV."+level
            +"\n综合能力："+power()
            +"\n保护卡："+protectCards);

        heading("六项球员能力");

        for(int i=0;i<6;i++) {
            panel(statNames[i]+"     "+stats[i]);
            ProgressBar bar=new ProgressBar(
                this,null,android.R.attr.progressBarStyleHorizontal);
            bar.setMax(150);
            bar.setProgress(stats[i]);
            content.addView(bar,new LinearLayout.LayoutParams(-1,18));
        }

        bigButton("⚡ 开始强化",() -> strengthen());
        bigButton("🛡 增加保护卡",() -> {
            protectCards++;
            showPage("训练");
            toast("保护卡 +1");
        });
    }

    int power() {
        int sum=0;
        for(int s:stats) sum+=s;
        return sum/6;
    }

    void strengthen() {
        Random r=new Random();
        if(r.nextInt(100)<80) {
            int i=r.nextInt(6);
            int add=r.nextInt(5)+1;
            stats[i]+=add;
            level++;
            showPage("训练");
            toast("强化成功！"+statNames[i]+" +"+add);
        } else if(protectCards>0) {
            protectCards--;
            showPage("训练");
            toast("强化失败，保护卡生效！");
        } else {
            int i=r.nextInt(6);
            if(stats[i]>1) stats[i]--;
            showPage("训练");
            toast("强化失败！"+statNames[i]+" -1");
        }
    }

    void packs() {
        heading("🎁 豪华球员卡包");
        panel("免费开包次数不限\n金币："+coins
            +"\n钻石："+diamonds);

        bigButton("🌟 开启现役球星卡包",() -> openPack(false));
        bigButton("👑 开启经典传奇卡包",() -> openPack(true));
        bigButton("🎲 免费随机招募",() ->
            openPack(new Random().nextBoolean()));
    }

    void openPack(boolean legend) {
        String[] current = legend
            ? new String[]{"齐达内","罗纳尔多","贝克汉姆",
                "罗纳尔迪尼奥","马拉多纳","亨利","卡卡"}
            : new String[]{"梅西","C罗","姆巴佩","哈兰德",
                "贝林厄姆","维尼修斯","萨拉赫","凯恩"};

        String name=current[new Random().nextInt(current.length)];

        new AlertDialog.Builder(this)
            .setTitle("🎉 恭喜获得球员！")
            .setMessage(name+"\n\n新球星加入你的俱乐部！")
            .setPositiveButton("太棒了！",(d,w) -> {
                boolean exists=false;
                for(String s:pool) {
                    if(s.equals(name)) exists=true;
                }
                if(!exists) {
                    pool=Arrays.copyOf(pool,pool.length+1);
                    pool[pool.length-1]=name;
                }
                showPage("阵容");
            })
            .show();
    }

    void toast(String s) {
        Toast.makeText(this,s,Toast.LENGTH_SHORT).show();
    }
}
