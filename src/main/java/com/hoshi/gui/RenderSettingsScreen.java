package com.hoshi.gui;

import com.hoshi.modules.RenderCfg;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class RenderSettingsScreen extends class_437 {
   private final class_437 back;
   private static final int X = 40;
   private static final int Y = 28;
   private static final int W = 300;
   private static final int ROW = 26;

   public RenderSettingsScreen(class_437 back) {
      super(class_2561.method_43470("ESP / Tracers"));
      this.back = back;
   }

   public void method_25394(class_332 ctx, int mx, int my, float delta) {
      ctx.method_25294(32, 4, 348, 282, -267382764);
      ctx.method_25294(32, 4, 348, 24, -523995104);
      ctx.method_51433(this.field_22793, "ESP / Tracers", 40, 12, -1, false);
      this.row(ctx, mx, my, 0, "Gracze   " + this.on(RenderCfg.showPlayers), RenderCfg.playerColor);
      this.row(ctx, mx, my, 1, "Moby     " + this.on(RenderCfg.showMobs), RenderCfg.mobColor);
      this.row(ctx, mx, my, 2, "Znajomi  " + this.on(RenderCfg.showFriends), RenderCfg.friendColor);
      this.row(ctx, mx, my, 3, "Neutralne " + this.on(RenderCfg.showNeutral), RenderCfg.neutralColor);
      this.row(ctx, mx, my, 4, "Grubosc linii  " + RenderCfg.tracerWidth, -1);
      ctx.method_51433(this.field_22793, "LPM widok/grubosc   PPM kolor", 40, 164, -6645084, false);
      int y = 210;
      boolean hover = mx >= 40 && mx <= 340 && my >= y && my <= y + 22;
      ctx.method_25294(40, y, 340, y + 22, hover ? -533054908 : -1071504856);
      ctx.method_51433(this.field_22793, "Wroc", 48, y + 7, -1, false);
   }

   private String on(boolean v) {
      return v ? "ON" : "OFF";
   }

   private void row(class_332 ctx, int mx, int my, int i, String label, int color) {
      int y = 28 + i * 26;
      boolean hover = mx >= 40 && mx <= 340 && my >= y && my <= y + 22;
      ctx.method_25294(40, y, 340, y + 22, hover ? -533054908 : -1071504856);
      if (color >= 0) {
         ctx.method_25294(312, y + 4, 334, y + 18, 0xFF000000 | color);
      }

      ctx.method_51433(this.field_22793, label, 48, y + 7, -1, false);
   }

   public boolean method_25402(double mx, double my, int button) {
      if (this.hit(mx, my, 0)) {
         if (button == 1) {
            RenderCfg.playerColor = RenderCfg.next(RenderCfg.playerColor);
         } else {
            RenderCfg.showPlayers = !RenderCfg.showPlayers;
         }

         return true;
      } else if (this.hit(mx, my, 1)) {
         if (button == 1) {
            RenderCfg.mobColor = RenderCfg.next(RenderCfg.mobColor);
         } else {
            RenderCfg.showMobs = !RenderCfg.showMobs;
         }

         return true;
      } else if (this.hit(mx, my, 2)) {
         if (button == 1) {
            RenderCfg.friendColor = RenderCfg.next(RenderCfg.friendColor);
         } else {
            RenderCfg.showFriends = !RenderCfg.showFriends;
         }

         return true;
      } else if (this.hit(mx, my, 3)) {
         if (button == 1) {
            RenderCfg.neutralColor = RenderCfg.next(RenderCfg.neutralColor);
         } else {
            RenderCfg.showNeutral = !RenderCfg.showNeutral;
         }

         return true;
      } else if (this.hit(mx, my, 4)) {
         RenderCfg.nextWidth();
         return true;
      } else {
         int y = 210;
         if (mx >= 40.0 && mx <= 340.0 && my >= y && my <= y + 22) {
            this.method_25419();
            return true;
         } else {
            return super.method_25402(mx, my, button);
         }
      }
   }

   private boolean hit(double mx, double my, int i) {
      int y = 28 + i * 26;
      return mx >= 40.0 && mx <= 340.0 && my >= y && my <= y + 22;
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.back);
      }
   }

   public boolean method_25421() {
      return false;
   }
}
