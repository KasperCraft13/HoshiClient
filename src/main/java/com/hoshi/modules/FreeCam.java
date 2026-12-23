package com.hoshi.modules;

import net.minecraft.class_243;
import net.minecraft.class_2561;

public class FreeCam extends Module {
   public static final double MAX_RANGE = 200.0;
   public static boolean active;
   public static double camX;
   public static double camY;
   public static double camZ;
   public static float yaw;
   public static float pitch;
   private class_243 origin;

   public FreeCam() {
      super("FreeCam");
   }

   @Override
   public void onEnable() {
      if (this.mc.field_1724 == null) {
         this.setEnabled(false);
      } else {
         active = true;
         this.origin = this.mc.field_1724.method_19538();
         camX = this.origin.field_1352;
         camY = this.mc.field_1724.method_23320();
         camZ = this.origin.field_1350;
         yaw = this.mc.field_1724.method_36454();
         pitch = this.mc.field_1724.method_36455();
         this.mc.field_1724.method_7353(class_2561.method_43470("FreeCam ON (max 200)"), false);
      }
   }

   @Override
   public void onDisable() {
      active = false;
      if (this.mc.field_1724 != null) {
         this.mc.field_1724.method_7353(class_2561.method_43470("FreeCam OFF"), false);
      }
   }

   @Override
   public void onTick() {
      if (active && this.mc.field_1724 != null) {
         this.mc.field_1724.method_18800(0.0, 0.0, 0.0);
         float speed = this.mc.field_1690.field_1867.method_1434() ? 1.6F : 0.65F;
         yaw = this.mc.field_1724.method_36454();
         pitch = this.mc.field_1724.method_36455();
         double yawRad = Math.toRadians(yaw);
         double pitchRad = Math.toRadians(pitch);
         double forward = 0.0;
         double strafe = 0.0;
         double up = 0.0;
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

         if (this.mc.field_1690.field_1903.method_1434()) {
            up++;
         }

         if (this.mc.field_1690.field_1832.method_1434()) {
            up--;
         }

         double cosPitch = Math.cos(pitchRad);
         double sinPitch = Math.sin(pitchRad);
         double dx = (-Math.sin(yawRad) * forward - Math.cos(yawRad) * strafe) * cosPitch;
         double dy = -sinPitch * forward + up;
         double dz = (Math.cos(yawRad) * forward - Math.sin(yawRad) * strafe) * cosPitch;
         if (forward == 0.0 && strafe == 0.0) {
            dy = up;
         }

         camX += dx * speed;
         camY += dy * speed;
         camZ += dz * speed;
         if (this.origin != null) {
            double ox = this.origin.field_1352;
            double oy = this.origin.field_1351;
            double oz = this.origin.field_1350;
            double dist = Math.sqrt((camX - ox) * (camX - ox) + (camY - oy) * (camY - oy) + (camZ - oz) * (camZ - oz));
            if (dist > 200.0) {
               double s = 200.0 / dist;
               camX = ox + (camX - ox) * s;
               camY = oy + (camY - oy) * s;
               camZ = oz + (camZ - oz) * s;
            }
         }
      }
   }
}
