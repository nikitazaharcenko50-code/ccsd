package dev.aether.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;

public final class AetherScreen extends Screen {
    private int panelX, panelY, panelW=330, panelH=236;
    private float open=0f;
    private int tab=0;
    private final String[] tabs={"VISUALS","HUD","EXTRAS"};
    public AetherScreen(){ super(Text.literal("AETHER VISUALS")); }
    @Override protected void init(){ panelX=(width-panelW)/2; panelY=(height-panelH)/2; }
    @Override public void render(DrawContext c,int mx,int my,float delta){
        open=Math.min(1f,open+delta*0.12f);
        c.fill(0,0,width,height,0x99060912);
        int h=(int)(panelH*open), y=panelY+(panelH-h)/2;
        c.fill(panelX,y,panelX+panelW,y+h,0xF00D0B19);
        c.fill(panelX,y,panelX+panelW,y+3,0xFF55E8B0);
        c.fill(panelX,y+3,panelX+panelW,y+4,0xFF7654C8);
        c.drawText(textRenderer,"AETHER",panelX+16,y+14,0xFF55E8B0,false);
        c.drawText(textRenderer,"VISUALS  /  CLIENT",panelX+78,y+14,0xFFB9B2D4,false);
        c.drawText(textRenderer,"v2.0",panelX+panelW-43,y+14,0xFF8C83A9,false);
        for(int i=0;i<3;i++){
            int bx=panelX+14+i*101, by=y+39;
            c.fill(bx,by,bx+94,by+20,tab==i?0xFF24483F:0xFF211C34);
            c.drawCenteredTextWithShadow(textRenderer,tabs[i],bx+47,by+6,tab==i?0xFF8CFFE0:0xFFAAA1C4);
        }
        String[] labels=tab==0?new String[]{"Custom crosshair","Magic particles","Energy rings"}:
            tab==1?new String[]{"Aether HUD","Coordinates"}:new String[]{"Pixel interface","Save settings"};
        boolean[] values=tab==0?new boolean[]{AetherVisualsClient.SETTINGS.crosshair,AetherVisualsClient.SETTINGS.particles,AetherVisualsClient.SETTINGS.rings}:
            tab==1?new boolean[]{AetherVisualsClient.SETTINGS.hud,AetherVisualsClient.SETTINGS.coordinates}:new boolean[]{true,true};
        for(int i=0;i<labels.length;i++){
            int by=y+72+i*38;
            c.fill(panelX+15,by,panelX+panelW-15,by+29,0xFF171426);
            c.drawText(textRenderer,labels[i],panelX+25,by+10,0xFFE6E0F5,false);
            int col=values[i]?0xFF55DDB0:0xFF514A63;
            c.fill(panelX+panelW-55,by+7,panelX+panelW-25,by+22,col);
            c.fill(panelX+panelW-(values[i]?39:53),by+9,panelX+panelW-(values[i]?27:41),by+20,0xFFF5FFF9);
        }
        c.drawText(textRenderer,"RIGHT SHIFT  •  CLOSE MENU",panelX+16,y+panelH-18,0xFF817995,false);
        super.render(c,mx,my,delta);
    }
    @Override public boolean mouseClicked(double mx,double my,int button){
        int y=panelY;
        if(my>=y+39&&my<=y+59){ int n=(int)((mx-(panelX+14))/101); if(n>=0&&n<3)tab=n; return true; }
        if(my>=y+72){
            int i=(int)((my-(y+72))/38);
            VisualSettings s=AetherVisualsClient.SETTINGS;
            if(tab==0&&i>=0&&i<3){ if(i==0)s.crosshair=!s.crosshair; if(i==1)s.particles=!s.particles; if(i==2)s.rings=!s.rings; }
            if(tab==1&&i>=0&&i<2){ if(i==0)s.hud=!s.hud; if(i==1)s.coordinates=!s.coordinates; }
            s.save(); return true;
        }
        return super.mouseClicked(mx,my,button);
    }
    @Override public boolean shouldPause(){return false;}
}
