package com.hoshi.modules;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3965;

public class AutoTrap extends Module {
   private int delay;
   public static double range = 5.5;

   public AutoTrap() {
      super("AutoTrap");
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null && this.mc.field_1687 != null && this.mc.field_1761 != null) {
         if (this.delay > 0) {
            this.delay--;
         } else {
            class_1657 target = null;
            double best = range;

            for (class_1657 p : this.mc.field_1687.method_18456()) {
               if (p != this.mc.field_1724 && p.method_5805() && !Friends.is(p)) {
                  double d = this.mc.field_1724.method_5739(p);
                  if (d < best) {
                     best = d;
                     target = p;
                  }
               }
            }

            if (target != null) {
               class_2338 feet = class_2338.method_49637(target.method_23317(), target.method_23318(), target.method_23321());
               int blockSlot = this.findBlock();
               if (blockSlot >= 0) {
                  for (class_2338 pos : this.fullBox(feet)) {
                     if (this.mc.field_1687.method_8320(pos).method_45474() && this.place(pos, blockSlot)) {
                        this.delay = 1;
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private List<class_2338> fullBox(class_2338 f) {
      List<class_2338> l = new ArrayList<>();
      int[][] o = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}, {1, 0, 1}, {1, 0, -1}, {-1, 0, 1}, {-1, 0, -1}};

      for (int[] d : o) {
         l.add(f.method_10069(d[0], 0, d[2]));
         l.add(f.method_10069(d[0], 1, d[2]));
      }

      l.add(f.method_10069(0, 2, 0));
      return l;
   }

   private int findBlock() {
      int i = 0;

      while (i < 9) {
         class_1799 s = this.mc.field_1724.method_31548().method_5438(i);
         if (!s.method_31574(class_1802.field_8281) && !s.method_31574(class_1802.field_22421) && !s.method_31574(class_1802.field_8466)) {
            if (!(s.method_7909() instanceof class_1747 bi && (bi.method_7711() == class_2246.field_10540 || bi.method_7711() == class_2246.field_10443))) {
               i++;
               continue;
            }

            return i;
         }

         return i;
      }

      return -1;
   }

   private boolean place(class_2338 pos, int slot) {
      for (class_2350 dir : class_2350.values()) {
         class_2338 against = pos.method_10093(dir);
         class_2680 st = this.mc.field_1687.method_8320(against);
         if (!st.method_26215() && !st.method_45474()) {
            int prev = this.mc.field_1724.method_31548().field_7545;
            this.mc.field_1724.method_31548().field_7545 = slot;
            class_243 hit = class_243.method_24953(against).method_1019(class_243.method_24954(dir.method_10153().method_62675()).method_1021(0.5));
            this.mc.field_1761.method_2896(this.mc.field_1724, class_1268.field_5808, new class_3965(hit, dir.method_10153(), against, false));
            this.mc.field_1724.method_6104(class_1268.field_5808);
            this.mc.field_1724.method_31548().field_7545 = prev;
            return true;
         }
      }

      return false;
   }
}
