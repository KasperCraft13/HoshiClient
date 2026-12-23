package com.hoshi.modules;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_2246;
import net.minecraft.class_2248;

public class XRay extends Module {
   public static final Set<class_2248> ORES = new HashSet<>();
   public static boolean active;

   public XRay() {
      super("XRay");
   }

   public void toggle(class_2248 block) {
      if (ORES.contains(block)) {
         ORES.remove(block);
      } else {
         ORES.add(block);
      }

      if (this.mc.field_1769 != null) {
         this.mc.field_1769.method_3279();
      }
   }

   @Override
   public void onEnable() {
      active = true;
      if (this.mc.field_1690 != null) {
         this.mc.field_1690.method_42473().method_41748(16.0);
      }

      this.reload();
   }

   @Override
   public void onDisable() {
      active = false;
      this.reload();
   }

   private void reload() {
      if (this.mc.field_1769 != null) {
         this.mc.field_1769.method_3279();
      }
   }

   static {
      ORES.add(class_2246.field_10442);
      ORES.add(class_2246.field_29029);
      ORES.add(class_2246.field_10212);
      ORES.add(class_2246.field_29027);
      ORES.add(class_2246.field_10571);
      ORES.add(class_2246.field_29026);
      ORES.add(class_2246.field_22109);
      ORES.add(class_2246.field_10013);
      ORES.add(class_2246.field_29220);
      ORES.add(class_2246.field_10090);
      ORES.add(class_2246.field_29028);
      ORES.add(class_2246.field_10080);
      ORES.add(class_2246.field_29030);
      ORES.add(class_2246.field_10418);
      ORES.add(class_2246.field_29219);
      ORES.add(class_2246.field_27120);
      ORES.add(class_2246.field_29221);
   }
}
