package com.hoshi.modules;

import net.minecraft.class_1657;
import net.minecraft.class_2561;

public class AutoLog extends Module {
   public static double range = 20.0;
   private int cooldown;

   public AutoLog() {
      super("AutoLog");
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null && this.mc.field_1687 != null && this.mc.method_1562() != null) {
         if (this.cooldown > 0) {
            this.cooldown--;
         } else if (!CombatTag.active()) {
            for (class_1657 p : this.mc.field_1687.method_18456()) {
               if (p != this.mc.field_1724 && p.method_5805() && !Friends.is(p) && this.mc.field_1724.method_5739(p) <= range) {
                  this.disconnect("AutoLog: " + p.method_5477().getString() + " w zasiÄgu");
                  this.cooldown = 40;
                  return;
               }
            }
         }
      }
   }

   private void disconnect(String reason) {
      if (this.mc.method_1562() != null) {
         this.mc.method_1562().method_48296().method_10747(class_2561.method_43470(reason));
      }
   }
}
