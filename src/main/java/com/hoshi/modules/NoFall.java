package com.hoshi.modules;

public class NoFall extends Module {
   public NoFall() {
      super("NoFall");
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null) {
         if (this.mc.field_1724.field_6017 > 2.5F) {
            this.mc.field_1724.field_6017 = 0.0F;
            this.mc.field_1724.method_24830(true);
         }
      }
   }
}
