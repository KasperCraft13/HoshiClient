package com.hoshi.modules;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_4588;
import org.joml.Matrix4f;

public class JumpCircles extends Module {
   private final float[] ring = new float[6];
   private final double[] rx = new double[6];
   private final double[] rz = new double[6];
   private final double[] ry = new double[6];
   private boolean wasGround = true;
   private int slot;

   public JumpCircles() {
      super("JumpCircles");
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null) {
         boolean ground = this.mc.field_1724.method_24828();
         if (this.wasGround && !ground) {
            this.ring[this.slot] = 0.3F;
            this.rx[this.slot] = this.mc.field_1724.method_23317();
            this.ry[this.slot] = this.mc.field_1724.method_23318();
            this.rz[this.slot] = this.mc.field_1724.method_23321();
            this.slot = (this.slot + 1) % this.ring.length;
         }

         this.wasGround = ground;

         for (int i = 0; i < this.ring.length; i++) {
            if (this.ring[i] > 0.0F) {
               this.ring[i] = this.ring[i] + 0.06F;
            }
         }
      }
   }

   @Override
   public void onRender(WorldRenderContext ctx) {
      if (ctx.consumers() != null) {
         class_4588 lines = ctx.consumers().getBuffer(class_1921.method_23594());
         Matrix4f matrix = ctx.matrixStack().method_23760().method_23761();
         class_243 cam = ctx.camera().method_19326();

         for (int r = 0; r < this.ring.length; r++) {
            if (!(this.ring[r] < 0.3F) && !(this.ring[r] > 2.4F)) {
               float alpha = 1.0F - this.ring[r] / 2.4F;
               int a = (int)(alpha * 230.0F);
               float cx = (float)(this.rx[r] - cam.field_1352);
               float cy = (float)(this.ry[r] - cam.field_1351 + 0.04);
               float cz = (float)(this.rz[r] - cam.field_1350);
               int seg = 72;

               for (int i = 0; i < seg; i++) {
                  double a1 = (Math.PI * 2) * i / seg;
                  double a2 = (Math.PI * 2) * (i + 1) / seg;
                  lines.method_22918(matrix, cx + (float)Math.cos(a1) * this.ring[r], cy, cz + (float)Math.sin(a1) * this.ring[r])
                     .method_1336(150, 100, 255, a)
                     .method_22914(0.0F, 1.0F, 0.0F);
                  lines.method_22918(matrix, cx + (float)Math.cos(a2) * this.ring[r], cy, cz + (float)Math.sin(a2) * this.ring[r])
                     .method_1336(90, 220, 255, a)
                     .method_22914(0.0F, 1.0F, 0.0F);
               }
            }
         }
      }
   }
}
