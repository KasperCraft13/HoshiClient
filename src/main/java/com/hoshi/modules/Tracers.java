package com.hoshi.modules;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class Tracers extends Module {
   public Tracers() {
      super("Tracers");
   }

   @Override
   public void onRender(WorldRenderContext ctx) {
      if (this.mc.field_1687 != null && this.mc.field_1724 != null && ctx.consumers() != null) {
         RenderSystem.disableDepthTest(); RenderSystem.depthMask(false); try { GL11.glDisable(2929); } catch (Throwable ignored) { }
         try {
         class_4587 matrices = ctx.matrixStack();
         class_4588 lines = ctx.consumers().getBuffer(class_1921.method_23594());
         Matrix4f matrix = matrices.method_23760().method_23761();
         class_243 cam = ctx.camera().method_19326();
         class_243 look = class_243.method_1030(ctx.camera().method_19329(), ctx.camera().method_19330()).method_1021(0.15);
         float sx = (float)look.field_1352;
         float sy = (float)look.field_1351;
         float sz = (float)look.field_1350;
         float width = Math.max(0.5F, RenderCfg.tracerWidth);

         try {
            RenderSystem.lineWidth(width);
            GL11.glLineWidth(width);
         } catch (Throwable var27) {
         }

         for (class_1297 e : this.mc.field_1687.method_18112()) {
            if (e instanceof class_1309 live && e != this.mc.field_1724 && live.method_5805()) {
               int color = Esp.colorOf(live);
               if (color >= 0) {
                  class_243 end = live.method_19538().method_1031(0.0, live.method_17682() * 0.5, 0.0).method_1020(cam);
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
                     int r = RenderCfg.ri(color);
                     int g = RenderCfg.gi(color);
                     int b = RenderCfg.bi(color);
                     lines.method_22918(matrix, sx, sy, sz).method_1336(r, g, b, 200).method_22914(nx, ny, nz);
                     lines.method_22918(matrix, ex, ey, ez).method_1336(r, g, b, 200).method_22914(nx, ny, nz);
                  }
               }
            }
         }

         try {
            RenderSystem.lineWidth(1.0F);
            GL11.glLineWidth(1.0F);
         } catch (Throwable var26) {
         }
         } finally { RenderSystem.depthMask(true); RenderSystem.enableDepthTest(); try { GL11.glEnable(2929); } catch (Throwable ignored) { } }
      }
   }
}
