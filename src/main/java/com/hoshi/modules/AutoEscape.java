package com.hoshi.modules;

import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public class AutoEscape extends Module {
   public static double safeRange = 20.0;
   private int pearlCd;
   private int healCd;
   private int spawnCd;
   private int logCd;
   private int sprintTicks;
   private boolean fleeing;

   public AutoEscape() {
      super("AutoEscape");
   }

   @Override
   public void onEnable() {
      this.fleeing = true;
      this.sprintTicks = 0;
   }

   @Override
   public void onDisable() {
      this.fleeing = false;
      if (this.mc.field_1724 != null) {
         this.mc.field_1690.field_1894.method_23481(false);
      }
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null && this.mc.field_1687 != null) {
         if (this.pearlCd > 0) {
            this.pearlCd--;
         }

         if (this.healCd > 0) {
            this.healCd--;
         }

         if (this.spawnCd > 0) {
            this.spawnCd--;
         }

         if (this.logCd > 0) {
            this.logCd--;
         }

         class_1657 nearest = this.nearestEnemy();
         double dist = nearest == null ? Double.MAX_VALUE : this.mc.field_1724.method_5739(nearest);
         boolean threat = nearest != null && dist <= safeRange;
         if (!threat) {
            if (!CombatTag.active() && this.spawnCd <= 0) {
               this.mc.field_1724.field_3944.method_45730("spawn");
               this.spawnCd = 40;
            }

            if (this.mc.field_1724 != null) {
               this.mc.field_1690.field_1894.method_23481(false);
            }

            this.fleeing = false;
         } else {
            this.fleeing = true;
            this.mc.field_1690.field_1894.method_23481(true);
            this.mc.field_1724.method_5728(true);
            this.sprintTicks++;
            if (nearest != null) {
               double dx = this.mc.field_1724.method_23317() - nearest.method_23317();
               double dz = this.mc.field_1724.method_23321() - nearest.method_23321();
               float yaw = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
               this.mc.field_1724.method_36456(yaw);
               this.mc.field_1724.method_36457(0.0F);
            }

            if (this.healCd <= 0 && this.mc.field_1724.method_6032() + this.mc.field_1724.method_6067() < 14.0F && this.useHealItem()) {
               this.healCd = 25;
            }

            if (this.pearlCd <= 0 && dist < 12.0 && this.throwPearl()) {
               this.pearlCd = 30;
            }

            if (dist <= 8.0 && !CombatTag.active() && this.logCd <= 0 && this.sprintTicks > 60 && this.mc.method_1562() != null) {
               this.mc.method_1562().method_48296().method_10747(class_2561.method_43470("AutoEscape: threat too close"));
               this.logCd = 40;
            }
         }
      }
   }

   private class_1657 nearestEnemy() {
      class_1657 best = null;
      double bestD = Double.MAX_VALUE;

      for (class_1657 p : this.mc.field_1687.method_18456()) {
         if (p != this.mc.field_1724 && p.method_5805() && !Friends.is(p)) {
            double d = this.mc.field_1724.method_5739(p);
            if (d < bestD) {
               bestD = d;
               best = p;
            }
         }
      }

      return best;
   }

   private boolean throwPearl() {
      int slot = this.findItem(class_1802.field_8634);
      if (slot < 0) {
         return false;
      } else {
         int prev = this.mc.field_1724.method_31548().field_7545;
         if (slot < 9) {
            this.mc.field_1724.method_31548().field_7545 = slot;
            this.mc.field_1761.method_2919(this.mc.field_1724, class_1268.field_5808);
            this.mc.field_1724.method_31548().field_7545 = prev;
            return true;
         } else {
            return false;
         }
      }
   }

   private boolean useHealItem() {
      int slot = this.findItem(class_1802.field_8463);
      if (slot < 0) {
         slot = this.findItem(class_1802.field_8367);
      }

      if (slot < 0) {
         return false;
      }

      if (slot >= 9) {
         return false;
      }

      int prev = this.mc.field_1724.method_31548().field_7545;
      this.mc.field_1724.method_31548().field_7545 = slot;
      this.mc.field_1761.method_2919(this.mc.field_1724, class_1268.field_5808);
      this.mc.field_1724.method_31548().field_7545 = prev;
      return true;
   }

   private int findItem(class_1792 item) {
      for (int i = 0; i < 9; i++) {
         class_1799 s = this.mc.field_1724.method_31548().method_5438(i);
         if (s.method_31574(item)) {
            return i;
         }
      }

      return -1;
   }
}
