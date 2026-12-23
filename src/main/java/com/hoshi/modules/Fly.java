package com.hoshi.modules;

import net.minecraft.class_243;

public class Fly extends Module {
   public Fly.Mode mode = Fly.Mode.MEDIUM;

   public Fly() {
      super("Fly");
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null) {
         this.mc.field_1724.method_31549().field_7478 = true;
         this.mc.field_1724.method_31549().field_7479 = true;

         double speed = switch (this.mode) {
            case SLOW -> 0.4;
            case MEDIUM -> 0.8;
            case FAST -> 1.4;
            case TURBO -> 2.2;
         };
         double y = 0.0;
         if (this.mc.field_1690.field_1903.method_1434()) {
            y = speed;
         } else if (this.mc.field_1690.field_1832.method_1434()) {
            y = -speed;
         }

         float yaw = this.mc.field_1724.method_36454();
         double forward = 0.0;
         double strafe = 0.0;
         if (this.mc.field_1690.field_1894.method_1434()) {
            forward++;
         }

         if (this.mc.field_1690.field_1881.method_1434()) {
            forward--;
         }

         if (this.mc.field_1690.field_1913.method_1434()) {
            strafe++;
         }

         if (this.mc.field_1690.field_1849.method_1434()) {
            strafe--;
         }

         double x = 0.0;
         double z = 0.0;
         if (forward != 0.0 || strafe != 0.0) {
            double rad = Math.toRadians(yaw);
            x = -Math.sin(rad) * forward + Math.cos(rad) * strafe;
            z = Math.cos(rad) * forward + Math.sin(rad) * strafe;
            double len = Math.sqrt(x * x + z * z);
            x = x / len * speed;
            z = z / len * speed;
         }

         this.mc.field_1724.method_18799(new class_243(x, y, z));
      }
   }

   @Override
   public void onDisable() {
      if (this.mc.field_1724 != null) {
         this.mc.field_1724.method_31549().field_7479 = false;
         this.mc.field_1724.method_31549().field_7478 = false;
      }
   }

   public void cycle() {
      this.mode = Fly.Mode.values()[(this.mode.ordinal() + 1) % Fly.Mode.values().length];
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
