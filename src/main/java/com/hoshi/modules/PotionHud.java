package com.hoshi.modules;

import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_332;

public class PotionHud extends Module {
   public PotionHud() {
      super("PotionHUD");
   }

   @Override
   public void onHud(class_332 ctx) {
      if (this.mc.field_1724 != null) {
         int y = 90;

         for (class_1293 e : this.mc.field_1724.method_6026()) {
            int sec = e.method_5584() / 20;
            String line = ((class_1291)e.method_5579().comp_349()).method_5560().getString() + " " + (e.method_5578() + 1) + "  " + sec + "s";
            ctx.method_51433(this.mc.field_1772, line, this.mc.method_22683().method_4486() - this.mc.field_1772.method_1727(line) - 8, y, -1516289, true);
            y += 10;
         }
      }
   }
}
