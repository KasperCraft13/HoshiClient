package com.hoshi.modules;

import net.minecraft.class_1309;
import net.minecraft.class_332;

public class TargetHud extends Module {
   public TargetHud() {
      super("TargetHUD");
   }

   @Override
   public void onHud(class_332 ctx) {
      if (this.mc.field_1692 instanceof class_1309 live) {
         int var7 = (int)live.method_6032();
         int max = Math.max(1, (int)live.method_6063());
         String name = live.method_5477().getString();
         ctx.method_25294(8, 28, 160, 58, -1072689128);
         ctx.method_25294(8, 28, 11, 58, -7639809);
         ctx.method_51433(this.mc.field_1772, name, 16, 34, -1, false);
         ctx.method_51433(this.mc.field_1772, var7 + " / " + max, 16, 46, -4610305, false);
         int bar = 140 * Math.min(var7, max) / max;
         ctx.method_25294(16, 54, 16 + bar, 56, -7639809);
      }
   }
}
