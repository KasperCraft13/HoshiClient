package com.hoshi.modules;

import net.minecraft.class_1268;
import net.minecraft.class_1657;

public class KillAura extends Module {
   public double range = 4.0;
   private int delay;

   public KillAura() {
      super("KillAura");
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null && this.mc.field_1687 != null && this.mc.field_1761 != null) {
         if (this.delay++ >= 8) {
            this.delay = 0;
            class_1657 best = null;
            double bestDist = this.range;

            for (class_1657 p : this.mc.field_1687.method_18456()) {
               if (p != this.mc.field_1724 && p.method_5805() && !Friends.is(p)) {
                  double d = this.mc.field_1724.method_5739(p);
                  if (d < bestDist) {
                     bestDist = d;
                     best = p;
                  }
               }
            }

            if (best != null) {
               this.mc.field_1761.method_2918(this.mc.field_1724, best);
               this.mc.field_1724.method_6104(class_1268.field_5808);
            }
         }
      }
   }
}
