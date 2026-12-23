package com.hoshi.modules;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_332;

public class ArrayListHud extends Module {
   public ArrayListHud() {
      super("ArrayList");
   }

   @Override
   public void onHud(class_332 ctx) {
      List<Module> on = new ArrayList<>();

      for (Module m : com.hoshi.HoshiClient.MODULES) {
         if (m.isEnabled() && !(m instanceof ArrayListHud)) {
            on.add(m);
         }
      }

      on.sort(Comparator.comparingInt(mx -> -this.mc.field_1772.method_1727(mx.getName())));
      int y = 6;
      int sw = this.mc.method_22683().method_4486();

      for (Module m : on) {
         String n = m.getName();
         int w = this.mc.field_1772.method_1727(n);
         ctx.method_25294(sw - w - 10, y - 1, sw - 2, y + 10, -1441658340);
         ctx.method_25294(sw - 3, y - 1, sw - 2, y + 10, -6653697);
         ctx.method_51433(this.mc.field_1772, n, sw - w - 6, y, -1515777, true);
         y += 12;
      }
   }
}
