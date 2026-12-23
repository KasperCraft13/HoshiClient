package com.hoshi.modules;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_4588;
import org.joml.Matrix4f;

public class ChinaHat extends Module {
   public ChinaHat() {
      super("ChinaHat");
   }

   @Override
   public void onRender(WorldRenderContext ctx) {
      if (this.mc.field_1687 != null && ctx.consumers() != null) {
         class_4588 lines = ctx.consumers().getBuffer(class_1921.method_23594());
         Matrix4f matrix = ctx.matrixStack().method_23760().method_23761();
         class_243 cam = ctx.camera().method_19326();

         for (class_1657 p : this.mc.field_1687.method_18456()) {
            if (p.method_5805()) {
               float cx = (float)(p.method_23317() - cam.field_1352);
               float cy = (float)(p.method_23318() - cam.field_1351 + p.method_17682() + 0.25);
               float cz = (float)(p.method_23321() - cam.field_1350);
               int seg = 32;

               for (int i = 0; i < seg; i++) {
                  double a1 = (Math.PI * 2) * i / seg;
                  double a2 = (Math.PI * 2) * (i + 1) / seg;
                  lines.method_22918(matrix, cx + (float)Math.cos(a1) * 0.55F, cy, cz + (float)Math.sin(a1) * 0.55F)
                     .method_1336(180, 120, 255, 200)
                     .method_22914(0.0F, 1.0F, 0.0F);
                  lines.method_22918(matrix, cx + (float)Math.cos(a2) * 0.55F, cy, cz + (float)Math.sin(a2) * 0.55F)
                     .method_1336(180, 120, 255, 200)
                     .method_22914(0.0F, 1.0F, 0.0F);
                  lines.method_22918(matrix, cx, cy + 0.22F, cz).method_1336(255, 255, 255, 180).method_22914(0.0F, 1.0F, 0.0F);
                  lines.method_22918(matrix, cx + (float)Math.cos(a1) * 0.55F, cy, cz + (float)Math.sin(a1) * 0.55F)
                     .method_1336(140, 90, 255, 160)
                     .method_22914(0.0F, 1.0F, 0.0F);
               }
            }
         }
      }
   }
}
