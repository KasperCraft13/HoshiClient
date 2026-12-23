package com.hoshi.modules;

import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2851;
import net.minecraft.class_2868;
import net.minecraft.class_3532;
import net.minecraft.class_3965;

public class AutoDripstone extends Module {
   public AutoDripstone.Mode mode = AutoDripstone.Mode.MEDIUM;
   private int tick;

   public AutoDripstone() {
      super("AutoDripstone");
   }

   private int delay() {
      return switch (this.mode) {
         case SLOW -> 10;
         case MEDIUM -> 6;
         case FAST -> 3;
         case TURBO -> 2;
      };
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null && this.mc.field_1687 != null && this.mc.field_1761 != null && this.mc.method_1562() != null) {
         if (++this.tick >= this.delay()) {
            this.tick = 0;
            class_2338 trap = this.nearestTrap();
            if (trap != null) {
               int slot = this.findDripstone();
               int prev = this.mc.field_1724.method_31548().field_7545;
               float oldPitch = this.mc.field_1724.method_36455();
               float oldYaw = this.mc.field_1724.method_36454();
               boolean wasSneak = this.mc.field_1724.method_5715();
               boolean placeTurn = this.tick / this.delay() % 2 == 0;
               if (slot >= 0 && this.mc.field_1687.method_8320(trap.method_10084()).method_26215() && placeTurn) {
                  this.lookAt(class_243.method_24953(trap).method_1031(0.0, 0.5, 0.0));
                  this.mc.field_1724.method_31548().field_7545 = slot;
                  this.mc.method_1562().method_52787(new class_2868(slot));
                  this.mc.field_1724.method_5660(true);
                  this.mc.field_1690.field_1832.method_23481(true);
                  this.mc.method_1562().method_52787(new class_2851(new class_10185(false, false, false, false, false, true, false)));
                  class_3965 hit = new class_3965(class_243.method_24953(trap).method_1031(0.0, 0.49, 0.0), class_2350.field_11036, trap, false);
                  this.mc.field_1761.method_2896(this.mc.field_1724, class_1268.field_5808, hit);
               } else {
                  this.mc.field_1724.method_5660(false);
                  this.mc.field_1690.field_1832.method_23481(false);
                  this.mc.method_1562().method_52787(new class_2851(new class_10185(false, false, false, false, false, false, false)));
                  class_3965 hit = new class_3965(class_243.method_24953(trap), class_2350.field_11036, trap, false);
                  this.mc.field_1761.method_2896(this.mc.field_1724, class_1268.field_5808, hit);
               }

               this.mc.field_1724.method_31548().field_7545 = prev;
               this.mc.method_1562().method_52787(new class_2868(prev));
               this.mc.field_1724.method_36457(oldPitch);
               this.mc.field_1724.method_36456(oldYaw);
               this.mc.field_1724.method_5660(wasSneak);
               this.mc.field_1690.field_1832.method_23481(wasSneak);
            }
         }
      }
   }

   private class_2338 nearestTrap() {
      class_2338 origin = this.mc.field_1724.method_24515();
      class_2338 best = null;
      double bestDist = 99.0;

      for (int dx = -4; dx <= 4; dx++) {
         for (int dy = -2; dy <= 2; dy++) {
            for (int dz = -4; dz <= 4; dz++) {
               class_2338 pos = origin.method_10069(dx, dy, dz);
               class_2680 state = this.mc.field_1687.method_8320(pos);
               if (state.method_26204().method_63499().contains("trapdoor")) {
                  double d = this.mc.field_1724.method_5707(class_243.method_24953(pos));
                  if (d < bestDist && d < 20.0) {
                     bestDist = d;
                     best = pos;
                  }
               }
            }
         }
      }

      return best;
   }

   private void lookAt(class_243 target) {
      class_243 eye = this.mc.field_1724.method_33571();
      double dx = target.field_1352 - eye.field_1352;
      double dy = target.field_1351 - eye.field_1351;
      double dz = target.field_1350 - eye.field_1350;
      double flat = Math.sqrt(dx * dx + dz * dz);
      float yaw = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
      float pitch = (float)(-Math.toDegrees(Math.atan2(dy, flat)));
      this.mc.field_1724.method_36456(class_3532.method_15393(yaw));
      this.mc.field_1724.method_36457(class_3532.method_15363(pitch, -90.0F, 90.0F));
   }

   private int findDripstone() {
      for (int i = 0; i < 9; i++) {
         if (this.mc.field_1724.method_31548().method_5438(i).method_31574(class_1802.field_28042)) {
            return i;
         }
      }

      return -1;
   }

   public void cycle() {
      this.mode = AutoDripstone.Mode.values()[(this.mode.ordinal() + 1) % AutoDripstone.Mode.values().length];
   }

   public String modeName() {
      return this.mode.name();
   }

   public enum Mode {
      SLOW,
      MEDIUM,
      FAST,
      TURBO;
   }
}
