package com.hoshi.modules;

import net.minecraft.class_332;

public class LowHP extends Module {
   public LowHP() {
      super("LowHP");
   }

   @Override
   public void onHud(class_332 ctx) {
      if (this.mc.field_1724 != null && !(this.mc.field_1724.method_6032() > 8.0F)) {
         int w = this.mc.method_22683().method_4486();
         int h = this.mc.method_22683().method_4502();
         int a = 90 + (int)(Math.sin(System.currentTimeMillis() / 120.0) * 40.0);
         ctx.method_25294(0, 0, w, h, a << 24 | 16719904);
         String t = "LOW HP";
         ctx.method_51433(this.mc.field_1772, t, w / 2 - this.mc.field_1772.method_1727(t) / 2, 28, -32640, true);
      }
   }
}
