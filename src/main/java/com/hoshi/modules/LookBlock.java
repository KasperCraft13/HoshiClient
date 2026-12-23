package com.hoshi.modules;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1921;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3965;
import net.minecraft.class_4588;
import net.minecraft.class_9974;

public class LookBlock extends Module {
   public LookBlock() {
      super("LookBlock");
   }

   @Override
   public void onRender(WorldRenderContext ctx) {
      if (this.mc.field_1765 instanceof class_3965 hit && ctx.consumers() != null) {
         class_243 cam = ctx.camera().method_19326();
         class_238 box = new class_238(hit.method_17777()).method_989(-cam.field_1352, -cam.field_1351, -cam.field_1350);
         class_4588 lines = ctx.consumers().getBuffer(class_1921.method_23594());
         class_9974.method_62295(ctx.matrixStack(), lines, box, 0.7F, 0.5F, 1.0F, 1.0F);
      }
   }
}
