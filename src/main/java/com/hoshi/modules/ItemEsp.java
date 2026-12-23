package com.hoshi.modules;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_9974;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class ItemEsp extends Module {
   public static boolean tracers = true;
   public static int color = 16755200;

   public ItemEsp() {
      super("ItemESP");
   }

   @Override
   public void onRender(WorldRenderContext ctx) {
      if (this.mc.field_1687 != null && this.mc.field_1724 != null && ctx.consumers() != null) {
         RenderSystem.disableDepthTest();
         RenderSystem.depthMask(false);

         try {
            GL11.glDisable(2929);
         } catch (Throwable var33) {
         }

         class_4587 matrices = ctx.matrixStack();
         class_4588 lines = ctx.consumers().getBuffer(class_1921.method_23594());
         class_243 cam = ctx.camera().method_19326();
         Matrix4f matrix = matrices.method_23760().method_23761();
         float width = Math.max(0.5F, RenderCfg.tracerWidth);
         if (tracers) {
            try {
               RenderSystem.lineWidth(width);
               GL11.glLineWidth(width);
            } catch (Throwable var32) {
            }
         }

         class_243 look = class_243.method_1030(ctx.camera().method_19329(), ctx.camera().method_19330()).method_1021(0.15);
         float sx = (float)look.field_1352;
         float sy = (float)look.field_1351;
         float sz = (float)look.field_1350;
         int r = color >> 16 & 0xFF;
         int g = color >> 8 & 0xFF;
         int b = color & 0xFF;
         float rf = r / 255.0F;
         float gf = g / 255.0F;
         float bf = b / 255.0F;

         for (class_1297 e : this.mc.field_1687.method_18112()) {
            if (e instanceof class_1542 item) {
               class_1799 stack = item.method_6983();
               if (stack != null && !stack.method_7960()) {
                  class_238 box = item.method_5829().method_989(-cam.field_1352, -cam.field_1351, -cam.field_1350);
                  class_9974.method_62295(matrices, lines, box, rf, gf, bf, 1.0F);
                  if (tracers) {
                     class_243 end = item.method_19538().method_1020(cam);
                     float ex = (float)end.field_1352;
                     float ey = (float)end.field_1351;
                     float ez = (float)end.field_1350;
                     float nx = ex - sx;
                     float ny = ey - sy;
                     float nz = ez - sz;
                     float len = (float)Math.sqrt(nx * nx + ny * ny + nz * nz);
                     if (!(len < 0.001F)) {
                        nx /= len;
                        ny /= len;
                        nz /= len;
                        lines.method_22918(matrix, sx, sy, sz).method_1336(r, g, b, 200).method_22914(nx, ny, nz);
                        lines.method_22918(matrix, ex, ey, ez).method_1336(r, g, b, 200).method_22914(nx, ny, nz);
                     }
                  }
               }
            }
         }

         if (tracers) {
            try {
               RenderSystem.lineWidth(1.0F);
               GL11.glLineWidth(1.0F);
            } catch (Throwable var31) {
            }
         }

         try {
            GL11.glEnable(2929);
         } catch (Throwable var30) {
         }

         RenderSystem.depthMask(true);
         RenderSystem.enableDepthTest();
      }
   }
}
