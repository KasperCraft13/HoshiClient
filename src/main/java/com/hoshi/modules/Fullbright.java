package com.hoshi.modules;

public class Fullbright extends Module {
   private Double old;

   public Fullbright() {
      super("Fullbright");
   }

   @Override
   public void onEnable() {
      if (this.mc.field_1690 != null) {
         this.old = (Double)this.mc.field_1690.method_42473().method_41753();
         this.mc.field_1690.method_42473().method_41748(16.0);
      }
   }

   @Override
   public void onDisable() {
      if (this.old != null && this.mc.field_1690 != null) {
         this.mc.field_1690.method_42473().method_41748(this.old);
      }
   }

   @Override
   public void onTick() {
      if (this.mc.field_1690 != null && (Double)this.mc.field_1690.method_42473().method_41753() < 8.0) {
         this.mc.field_1690.method_42473().method_41748(16.0);
      }
   }
}
