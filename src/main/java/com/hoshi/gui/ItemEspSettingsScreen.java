package com.hoshi.gui;

import com.hoshi.modules.ItemEsp;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class ItemEspSettingsScreen extends class_437 {
   private final class_437 back;
   private static final int X = 40;
   private static final int Y = 40;
   private static final int W = 220;
   private static final int ROW = 26;

   public ItemEspSettingsScreen(class_437 back) {
      super(class_2561.method_43470("ItemESP"));
      this.back = back;
   }

   public void method_25394(class_332 ctx, int mx, int my, float delta) {
      ctx.method_25294(0, 0, this.field_22789, this.field_22790, -872415232);
      ctx.method_25294(32, 32, 268, 138, -300871407);
      ctx.method_51433(this.field_22793, "ItemESP", 40, 38, 16777215, false);
      String tr = ItemEsp.tracers ? "ON" : "OFF";
      int col = ItemEsp.tracers ? 5635925 : 16733525;
      ctx.method_51433(this.field_22793, "Tracers: " + tr + "  (click)", 40, 66, col, false);
      ctx.method_51433(this.field_22793, "Boxes always on when module on", 40, 92, 11184810, false);
      ctx.method_51433(this.field_22793, "ESC / click outside to back", 40, 118, 8947848, false);
      super.method_25394(ctx, mx, my, delta);
   }

   public boolean method_25402(double mx, double my, int button) {
      if (button == 0 && mx >= 40.0 && mx <= 260.0 && my >= 66.0 && my <= 92.0) {
         ItemEsp.tracers = !ItemEsp.tracers;
         return true;
      }

      if (!(mx < 32.0) && !(mx > 268.0) && !(my < 32.0) && !(my > 138.0)) {
         return super.method_25402(mx, my, button);
      }

      this.field_22787.method_1507(this.back);
      return true;
   }

   public void method_25419() {
      this.field_22787.method_1507(this.back);
   }

   public boolean method_25421() {
      return false;
   }
}
