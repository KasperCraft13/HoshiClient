package com.hoshi.modules;

import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1802;
import net.minecraft.class_465;

public class AutoTotem extends Module {
   private int cooldown;

   public AutoTotem() {
      super("AutoTotem");
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null && this.mc.field_1761 != null) {
         if (!(this.mc.field_1755 instanceof class_465)) {
            if (this.cooldown > 0) {
               this.cooldown--;
            } else if (!this.mc.field_1724.method_6079().method_31574(class_1802.field_8288)) {
               class_1661 inv = this.mc.field_1724.method_31548();
               int slot = -1;

               for (int i = 0; i < 45; i++) {
                  if (inv.method_5438(i).method_31574(class_1802.field_8288)) {
                     slot = i;
                     break;
                  }
               }

               if (slot >= 0) {
                  int sync = this.mc.field_1724.field_7512.field_7763;
                  int containerSlot = slot < 9 ? 36 + slot : slot;
                  this.mc.field_1761.method_2906(sync, containerSlot, 0, class_1713.field_7790, this.mc.field_1724);
                  this.mc.field_1761.method_2906(sync, 45, 0, class_1713.field_7790, this.mc.field_1724);
                  if (!this.mc.field_1724.field_7512.method_34255().method_7960()) {
                     this.mc.field_1761.method_2906(sync, containerSlot, 0, class_1713.field_7790, this.mc.field_1724);
                  }

                  this.cooldown = 2;
               }
            }
         }
      }
   }
}
