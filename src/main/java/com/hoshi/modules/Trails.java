package com.hoshi.modules;

import java.util.ArrayDeque;
import java.util.Deque;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_4588;
import org.joml.Matrix4f;

public class Trails extends Module {
   private final Deque<class_243> points = new ArrayDeque<>();

   public Trails() {
      super("Trails");
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null) {
         class_243 p = this.mc.field_1724.method_19538();
         if (this.points.isEmpty() || this.points.peekLast().method_1025(p) > 0.04) {
            this.points.addLast(p);
         }

         while (this.points.size() > 40) {
            this.points.removeFirst();
         }
      }
   }

   @Override
   public void onRender(WorldRenderContext ctx) {
      if (this.points.size() >= 2 && ctx.consumers() != null) {
         class_4588 lines = ctx.consumers().getBuffer(class_1921.method_23594());
         Matrix4f matrix = ctx.matrixStack().method_23760().method_23761();
         class_243 cam = ctx.camera().method_19326();
         class_243 prev = null;
         int i = 0;

         for (class_243 p : this.points) {
            if (prev != null) {
               int a = 40 + i * 180 / this.points.size();
               lines.method_22918(
                     matrix,
                     (float)(prev.field_1352 - cam.field_1352),
                     (float)(prev.field_1351 - cam.field_1351 + 0.05),
                     (float)(prev.field_1350 - cam.field_1350)
                  )
                  .method_1336(140, 90, 255, a)
                  .method_22914(0.0F, 1.0F, 0.0F);
               lines.method_22918(
                     matrix, (float)(p.field_1352 - cam.field_1352), (float)(p.field_1351 - cam.field_1351 + 0.05), (float)(p.field_1350 - cam.field_1350)
                  )
                  .method_1336(80, 210, 255, a)
                  .method_22914(0.0F, 1.0F, 0.0F);
            }

            prev = p;
            i++;
         }
      }
   }
}
