package com.example.chaomifootball;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.animation.*;
import android.widget.*;
import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends Activity {
    private final ArrayList<Player> players = new ArrayList<>();
    private final ArrayList<Player> lineup = new ArrayList<>();
    private final Random random = new Random();
    private LinearLayout root, content;
    private TextView wallet;
    private String currentPage = "主页";
    private Player enhanceTarget, fusionMain, fusionMaterial;
    private boolean protectionCard = true;
    private int coins = 999999, gems = 999999, protectCards = 99;

    private static class Player {
        String name;
        int level, enhance;
        int[] stats;
        Player(String n, int l, int e, int[] s) {
            name=n; level=l; enhance=e; stats=s.clone();
        }
        int overall() {
            int sum=0; for (int v:stats) sum+=v;
            return sum/6;
        }
    }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(8,18,36));
        getWindow().setNavigationBarColor(Color.rgb(8,18,36));
        seed();
        showPage("主页");
    }

    private void seed() {
        addPlayer("梅西",92,0,new int[]{88,91,94,97,38,72});
        addPlayer("C罗",91,0,new int[]{89,95,82,88,42,85});
        addPlayer("姆巴佩",90,0,new int[]{98,92,82,94,36,85});
        addPlayer("哈兰德",90,0,new int[]{88,96,70,82,45,91});
        addPlayer("贝林厄姆",88,0,new int[]{82,85,88,89,82,90});
        addPlayer("齐达内",93,0,new int[]{78,91,96,94,62,80});
        addPlayer("罗纳尔迪尼奥",92,0,new int[]{86,90,94,99,42,78});
        addPlayer("贝克汉姆",89,0,new int[]{78,86,97,85,65,82});
        for (int i=0;i<11;i++) lineup.add(players.get(i%players.size()));
    }

    private void addPlayer(String n,int l,int e,int[] s) {
        players.add(new Player(n,l,e,s));
    }

    private int dp(float v) { return (int)(v*getResources().getDisplayMetrics().density+0.5f); }
    private GradientDrawable bg(int color,int stroke) {
        GradientDrawable d=new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(14));
        if(stroke!=0) d.setStroke(dp(1),stroke);
        return d;
    }
    private TextView label(String s,int size,int color,boolean bold) {
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size);
        t.setTextColor(color); t.setGravity(Gravity.CENTER_VERTICAL);
        if(bold)t.setTypeface(null,Typeface.BOLD);
        return t;
    }
    private LinearLayout vertical() {
        LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l;
    }
    private LinearLayout horizontal() {
        LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL); return l;
    }
    private void pad(View v,int n) { v.setPadding(dp(n),dp(n),dp(n),dp(n)); }
    private void gap(LinearLayout l,int h) {
        View v=new View(this); l.addView(v,new LinearLayout.LayoutParams(1,dp(h)));
    }
    private TextView action(String s,int color,Runnable r) {
        TextView t=label(s,16,Color.WHITE,true); t.setGravity(Gravity.CENTER);
        t.setPadding(dp(10),dp(13),dp(10),dp(13)); t.setBackground(bg(color,0));
        t.setOnClickListener(v->r.run()); return t;
    }
    private void showPage(String page) {
        currentPage=page;
        root=vertical(); root.setBackgroundColor(Color.rgb(8,18,36));
        setContentView(root);
        LinearLayout head=vertical(); pad(head,14);
        head.setBackgroundColor(Color.rgb(13,31,58));
        TextView logo=label("⚽ 超迷足球  ·  经典联赛",22,Color.WHITE,true);
        head.addView(logo);
        wallet=label("金币 "+coins+"     钻石 "+gems+"     保护卡 "+protectCards,13,0xFFFFD66B,true);
        head.addView(wallet); root.addView(head);
        ScrollView scroll=new ScrollView(this);
        content=vertical(); pad(content,12); scroll.addView(content);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout nav=horizontal(); nav.setBackgroundColor(Color.rgb(13,31,58));
        String[] tabs={"主页","阵容","球员","强化","合卡"};
        for(String tab:tabs) {
            TextView n=label(tab,14,tab.equals(page)?0xFFFFD66B:Color.WHITE,true);
            n.setGravity(Gravity.CENTER); n.setPadding(dp(5),dp(15),dp(5),dp(15));
            nav.addView(n,new LinearLayout.LayoutParams(0,dp(54),1));
            n.setOnClickListener(v->showPage(tab));
        }
        root.addView(nav);
        if(page.equals("主页")) homePage();
        else if(page.equals("阵容")) formationPage();
        else if(page.equals("球员")) collectionPage();
        else if(page.equals("强化")) enhancementPage();
        else if(page.equals("合卡")) fusionPage();
    }

    private void heading(String s) {
        TextView t=label(s,21,Color.WHITE,true);
        t.setPadding(0,dp(8),0,dp(12)); content.addView(t);
    }
    private void homePage() {
        heading("我的足球俱乐部");
        TextView hero=label("CHAO MI FOOTBALL\n组建你的传奇阵容",25,Color.WHITE,true);
        hero.setGravity(Gravity.CENTER); hero.setBackground(bg(0xFF174B79,0xFF4E9BD1));
        hero.setPadding(dp(12),dp(30),dp(12),dp(30)); content.addView(hero);
        gap(content,12);
        TextView info=label("球员收藏："+players.size()+" 张    阵容：4-3-3",16,0xFFFFD66B,true);
        content.addView(info);
        gap(content,12);
        content.addView(action("免费招募球员",0xFFB77A19,()->recruit()));
        gap(content,10);
        content.addView(action("进入球员收藏",0xFF176B9C,()->showPage("球员")));
        gap(content,10);
        content.addView(action("管理首发阵容",0xFF237B58,()->showPage("阵容")));
        gap(content,12);
        TextView note=label("版本 5.0 测试版\n强化上限 +15｜球员等级与强化等级独立\n当前为本地演示数据，关闭应用后不会保存。",13,0xFFB9C8D8,false);
        content.addView(note);
    }

    private LinearLayout playerCard(Player p) {
        LinearLayout card=vertical(); pad(card,12);
        card.setBackground(bg(0xFF17395E,0xFFB88A3B));
        TextView top=label("★ "+p.name+"     "+p.overall()+" OVR",20,0xFFFFD66B,true);
        card.addView(top);
        TextView sub=label("球员等级 Lv."+p.level+"     强化 +"+p.enhance,14,Color.WHITE,true);
        card.addView(sub);
        TextView stats=label("速度 "+p.stats[0]+"   射门 "+p.stats[1]+"   传球 "+p.stats[2]+"\n盘带 "+p.stats[3]+"   防守 "+p.stats[4]+"   体力 "+p.stats[5],14,0xFFE5EDF7,false);
        stats.setPadding(0,dp(8),0,0); card.addView(stats);
        card.setOnClickListener(v->playerActions(p));
        return card;
    }

    private void collectionPage() {
        heading("球员收藏  ·  "+players.size()+" 张");
        TextView hint=label("点击球员卡，可查看、强化或用于合卡。",13,0xFFB9C8D8,false);
        content.addView(hint); gap(content,8);
        for(Player p:new ArrayList<>(players)) {
            content.addView(playerCard(p)); gap(content,9);
        }
        content.addView(action("免费招募一名球员",0xFFB77A19,()->recruit()));
    }

    private void playerActions(Player p) {
        String[] opts={"查看球员卡","选择此球员进行强化","设为合卡主卡","设为合卡材料卡"};
        new AlertDialog.Builder(this).setTitle(p.name+"  +"+p.enhance)
            .setItems(opts,(d,w)->{
                if(w==0) showCardDialog(p);
                if(w==1){enhanceTarget=p;showPage("强化");}
                if(w==2){fusionMain=p;showPage("合卡");}
                if(w==3){fusionMaterial=p;showPage("合卡");}
            }).show();
    }
    private void showCardDialog(Player p) {
        new AlertDialog.Builder(this).setTitle(p.name+"  ·  "+p.overall()+" OVR")
            .setMessage("球员等级：Lv."+p.level+"\n强化等级：+"+p.enhance+
                "\n速度："+p.stats[0]+"  射门："+p.stats[1]+"\n传球："+p.stats[2]+
                "  盘带："+p.stats[3]+"\n防守："+p.stats[4]+"  体力："+p.stats[5])
            .setPositiveButton("确定",null).show();
    }

    private void enhancementPage() {
        heading("球员强化");
        content.addView(label("强化成功：强化等级 +1，六项属性随机成长。\n失败：强化等级可能下降一级；使用保护卡可避免降级。",14,0xFFD8E5F2,false));
        gap(content,12);
        if(enhanceTarget!=null) {
            content.addView(playerCard(enhanceTarget)); gap(content,8);
        }
        content.addView(action("选择强化球员",0xFF176B9C,()->choosePlayer("选择强化球员",p->{enhanceTarget=p;showPage("强化");})));
        gap(content,8);
        TextView protect=action("保护卡："+(protectionCard?"开启":"关闭")+"（持有 "+protectCards+" 张）",0xFF7653A5,()->{
            protectionCard=!protectionCard;showPage("强化");
        });
        content.addView(protect); gap(content,8);
        content.addView(action("开始强化",0xFFB77A19,()->enhance()));
    }

    private void enhance() {
        if(enhanceTarget==null){toast("请先选择一名球员");return;}
        if(enhanceTarget.enhance>=15){toast("已经达到 +15 强化上限");return;}
        boolean success=random.nextInt(100)<65;
        if(success) {
            enhanceTarget.enhance++;
            for(int i=0;i<6;i++) enhanceTarget.stats[i]+=1+random.nextInt(3);
            resultAnimation("强化成功！","强化等级提升至 +"+enhanceTarget.enhance,0xFFFFC34D);
        } else {
            if(protectionCard && protectCards>0) {
                protectCards--;
                resultAnimation("强化失败","保护卡生效，强化等级没有下降。",0xFF65B6E8);
            } else {
                enhanceTarget.enhance=Math.max(0,enhanceTarget.enhance-1);
                resultAnimation("强化失败","强化等级下降一级。",0xFFE05A5A);
            }
        }
        wallet.setText("金币 "+coins+"     钻石 "+gems+"     保护卡 "+protectCards);
        showPage("强化");
    }

    private void fusionPage() {
        heading("球员合卡");
        content.addView(label("选择两张同名球员卡进行融合。成功提升主卡球员等级，并随机成长属性；失败保留主卡，只消耗材料卡。",14,0xFFD8E5F2,false));
        gap(content,12);
        content.addView(action("主卡："+(fusionMain==null?"尚未选择":fusionMain.name+"  Lv."+fusionMain.level),0xFF176B9C,
            ()->choosePlayer("选择合卡主卡",p->{fusionMain=p;showPage("合卡");})));
        gap(content,8);
        content.addView(action("材料卡："+(fusionMaterial==null?"尚未选择":fusionMaterial.name),0xFF7653A5,
            ()->choosePlayer("选择合卡材料卡",p->{fusionMaterial=p;showPage("合卡");})));
        gap(content,12);
        content.addView(action("开始融合",0xFFB77A19,()->fuse()));
        gap(content,10);
        content.addView(label("合卡成功率：80%   失败不会摧毁主卡。",13,0xFFFFD66B,true));
    }

    private void fuse() {
        if(fusionMain==null||fusionMaterial==null){toast("请先选择主卡和材料卡");return;}
        if(fusionMain==fusionMaterial){toast("不能选择同一张卡");return;}
        if(!fusionMain.name.equals(fusionMaterial.name)){toast("两张卡必须是同名球员");return;}
        if(!players.contains(fusionMain)||!players.contains(fusionMaterial)){toast("球员卡状态已变化，请重新选择");return;}
        players.remove(fusionMaterial);
        if(random.nextInt(100)<80) {
            fusionMain.level++;
            for(int i=0;i<6;i++) fusionMain.stats[i]+=1+random.nextInt(3);
            resultAnimation("合卡成功！",fusionMain.name+" 球员等级提升至 Lv."+fusionMain.level,0xFFFFC34D);
        } else {
            resultAnimation("合卡失败","材料卡已消耗，主卡保留。",0xFFE05A5A);
        }
        fusionMaterial=null;
        wallet.setText("金币 "+coins+"     钻石 "+gems+"     保护卡 "+protectCards);
        showPage("合卡");
    }

    private void formationPage() {
        heading("首发阵容  ·  4-3-3");
        TextView pitch=label("             ⚽\n       "+lineup.get(9).name+"\n\n"+lineup.get(10).name+"       "+lineup.get(8).name+
            "\n\n"+lineup.get(6).name+"   "+lineup.get(7).name+"   "+lineup.get(5).name+
            "\n\n"+lineup.get(2).name+"  "+lineup.get(3).name+"  "+lineup.get(4).name+"  "+lineup.get(1).name+
            "\n\n             "+lineup.get(0).name,15,Color.WHITE,true);
        pitch.setGravity(Gravity.CENTER); pitch.setPadding(dp(10),dp(25),dp(10),dp(25));
        pitch.setBackground(bg(0xFF17613F,0xFF9BD5A9)); content.addView(pitch);
        gap(content,8);
        content.addView(label("点击下面的位置更换球员：",14,0xFFFFD66B,true));
        for(int i=0;i<11;i++) {
            final int pos=i;
            content.addView(action("位置 "+(i+1)+"： "+lineup.get(i).name+"  (点击更换)",0xFF174B79,
                ()->chooseLineup(pos)));
            gap(content,5);
        }
    }

    private void chooseLineup(int index) {
        String[] names=new String[players.size()];
        for(int i=0;i<players.size();i++) names[i]=players.get(i).name+"  Lv."+players.get(i).level+"  +"+players.get(i).enhance;
        new AlertDialog.Builder(this).setTitle("选择首发球员")
            .setItems(names,(d,w)->{lineup.set(index,players.get(w));showPage("阵容");}).show();
    }

    private interface PlayerChoice { void selected(Player p); }
    private void choosePlayer(String title,PlayerChoice callback) {
        if(players.isEmpty()){toast("球员收藏为空");return;}
        String[] names=new String[players.size()];
        for(int i=0;i<players.size();i++) {
            Player p=players.get(i); names[i]=p.name+"  Lv."+p.level+"  +"+p.enhance;
        }
        new AlertDialog.Builder(this).setTitle(title).setItems(names,(d,w)->callback.selected(players.get(w))).show();
    }

    private void recruit() {
        String[] names={"梅西","C罗","姆巴佩","哈兰德","贝林厄姆","齐达内","罗纳尔迪尼奥","贝克汉姆"};
        String n=names[random.nextInt(names.length)];
        int base=78+random.nextInt(16);
        int[] s=new int[6]; for(int i=0;i<6;i++) s[i]=Math.max(55,Math.min(99,base+random.nextInt(15)-7));
        Player p=new Player(n,1,0,s); players.add(p); coins+=1000;
        resultAnimation("招募成功！","获得球员："+n,0xFFFFC34D);
        showPage(currentPage);
    }

    private void resultAnimation(String title,String message,int color) {
        TextView t=label("✦  "+title+"  ✦\n"+message,20,Color.WHITE,true);
        t.setGravity(Gravity.CENTER); t.setPadding(dp(18),dp(24),dp(18),dp(24));
        t.setBackground(bg(color,0xFFFFE5A3));
        content.addView(t,0);
        t.setScaleX(0.7f);t.setScaleY(0.7f);t.setAlpha(0f);
        t.animate().scaleX(1f).scaleY(1f).alpha(1f).rotationY(360).setDuration(650).start();
        Toast.makeText(this,title,Toast.LENGTH_SHORT).show();
    }
    private void toast(String s) { Toast.makeText(this,s,Toast.LENGTH_SHORT).show(); }
}
