package com.hoshi.modules;

import net.minecraft.class_1799;
import net.minecraft.class_332;

public class ArmorHud extends Module {
   public ArmorHud() {
      super("ArmorHUD");
   }

   @Override
   public void onHud(class_332 ctx) {
      if (this.mc.field_1724 != null) {
         int x = 8;
         int y = 70;

         for (class_1799 stack : this.mc.field_1724.method_5661()) {
            if (!stack.method_7960()) {
               int dmg = stack.method_7936() - stack.method_7919();
               ctx.method_51427(stack, x, y);
               ctx.method_51433(this.mc.field_1772, String.valueOf(dmg), x + 20, y + 4, -1516289, false);
               y += 18;
            }
         }
      }
   }
}
