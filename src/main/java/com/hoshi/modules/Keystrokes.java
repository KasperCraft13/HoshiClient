package com.hoshi.modules;

import net.minecraft.class_332;
import org.lwjgl.glfw.GLFW;

public class Keystrokes extends Module {
   public Keystrokes() {
      super("Keystrokes");
   }

   @Override
   public void onHud(class_332 ctx) {
      if (this.mc.method_22683() != null) {
         long h = this.mc.method_22683().method_4490();
         int x = 8;
         int y = 150;
         this.key(ctx, h, 87, x + 22, y, "W");
         this.key(ctx, h, 65, x, y + 22, "A");
         this.key(ctx, h, 83, x + 22, y + 22, "S");
         this.key(ctx, h, 68, x + 44, y + 22, "D");
         this.key(ctx, h, 32, x, y + 44, "SPACE");
      }
   }

   private void key(class_332 ctx, long h, int code, int x, int y, String label) {
      boolean on = GLFW.glfwGetKey(h, code) == 1;
      int w = label.equals("SPACE") ? 64 : 20;
      ctx.method_25294(x, y, x + w, y + 20, on ? -527733505 : -1072689128);
      ctx.method_51433(this.mc.field_1772, label, x + 4, y + 6, -1, false);
   }
}
