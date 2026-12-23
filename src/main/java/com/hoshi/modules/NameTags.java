package com.hoshi.modules;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_7833;
import net.minecraft.class_327.class_6415;

public class NameTags extends Module {
   public NameTags() {
      super("NameTags");
   }

   @Override
   public void onRender(WorldRenderContext ctx) {
      if (this.mc.field_1687 != null && this.mc.field_1724 != null && ctx.consumers() != null) {
         class_243 cam = ctx.camera().method_19326();

         for (class_1657 p : this.mc.field_1687.method_18456()) {
            if (p != this.mc.field_1724 && p.method_5805()) {
               int hp = Math.max(0, (int)p.method_6032());
               int max = Math.max(1, (int)p.method_6063());
               int dist = (int)this.mc.field_1724.method_5739(p);
               String line = p.method_5477().getString() + "  " + hp + "/" + max + "  " + dist + "m";
               if (Friends.is(p)) {
                  line = "[F] " + line;
               }

               this.draw(ctx, p.method_19538().method_1031(0.0, p.method_17682() + 0.45, 0.0).method_1020(cam), line);
            }
         }
      }
   }

   private void draw(WorldRenderContext ctx, class_243 pos, String text) {
      class_4587 matrices = ctx.matrixStack();
      matrices.method_22903();
      matrices.method_22904(pos.field_1352, pos.field_1351, pos.field_1350);
      matrices.method_22907(class_7833.field_40716.rotationDegrees(-ctx.camera().method_19330()));
      matrices.method_22907(class_7833.field_40714.rotationDegrees(ctx.camera().method_19329()));
      float scale = 0.025F;
      matrices.method_22905(-scale, -scale, scale);
      class_327 tr = this.mc.field_1772;
      float w = tr.method_1727(text) / 2.0F;
      class_4597 consumers = ctx.consumers();
      tr.method_27522(
         class_2561.method_43470(text), -w, 0.0F, -1, false, matrices.method_23760().method_23761(), consumers, class_6415.field_33994, 1711276032, 15728880
      );
      matrices.method_22909();
   }
}
