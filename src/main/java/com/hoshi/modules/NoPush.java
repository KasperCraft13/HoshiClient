package com.hoshi.modules;

import net.minecraft.class_1657;
import net.minecraft.class_243;

public class NoPush extends Module {
   public boolean water;
   public boolean players = true;
   public boolean blocks;

   public NoPush() {
      super("NoPush");
   }

   public void cycle() {
      int mask = (this.water ? 1 : 0) | (this.players ? 2 : 0) | (this.blocks ? 4 : 0);
      mask = mask + 1 & 7;
      this.water = (mask & 1) != 0;
      this.players = (mask & 2) != 0;
      this.blocks = (mask & 4) != 0;
   }

   public String modeName() {
      if (!this.water && !this.players && !this.blocks) {
         return "brak";
      }

      String s = "";
      if (this.water) {
         s = s + "Woda ";
      }

      if (this.players) {
         s = s + "Gracze ";
      }

      if (this.blocks) {
         s = s + "Bloki";
      }

      return s.trim();
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null) {
         if (this.water && this.mc.field_1724.method_5799()) {
            class_243 v = this.mc.field_1724.method_18798();
            this.mc.field_1724.method_18800(v.field_1352 * 0.2, v.field_1351, v.field_1350 * 0.2);
         }

         if (this.players) {
            for (class_1657 other : this.mc.field_1687.method_18456()) {
               if (other != this.mc.field_1724 && this.mc.field_1724.method_5739(other) < 1.2) {
                  class_243 back = this.mc.field_1724.method_19538().method_1020(other.method_19538());
                  if (back.method_1027() > 0.001) {
                     back = back.method_1029().method_1021(0.08);
                     this.mc.field_1724.method_18799(this.mc.field_1724.method_18798().method_1031(back.field_1352, 0.0, back.field_1350));
                  }
               }
            }
         }

         if (this.blocks && this.mc.field_1724.field_5976) {
            class_243 v = this.mc.field_1724.method_18798();
            this.mc.field_1724.method_18800(v.field_1352, v.field_1351, v.field_1350);
         }
      }
   }
}
