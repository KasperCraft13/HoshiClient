package com.hoshi.modules;

import net.minecraft.class_332;

public class Coords extends Module {
   public Coords() {
      super("Coords");
   }

   @Override
   public void onHud(class_332 ctx) {
      if (this.mc.field_1724 != null) {
         int x = (int)this.mc.field_1724.method_23317();
         int y = (int)this.mc.field_1724.method_23318();
         int z = (int)this.mc.field_1724.method_23321();
         double bps = this.mc.field_1724.method_18798().method_37267() * 20.0;
         String line = x + " " + y + " " + z + "   " + String.format("%.1f", bps) + " b/s";
         ctx.method_25294(
            8, this.mc.method_22683().method_4502() - 22, 8 + this.mc.field_1772.method_1727(line) + 10, this.mc.method_22683().method_4502() - 8, -1072689128
         );
         ctx.method_51433(this.mc.field_1772, line, 12, this.mc.method_22683().method_4502() - 18, -1516289, false);
      }
   }
}
