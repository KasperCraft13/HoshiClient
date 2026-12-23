package com.hoshi.modules;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Set;
import org.lwjgl.opengl.GL11;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1921;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2818;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_9974;
import net.minecraft.class_2338.class_2339;

public class BlockEsp extends Module {
   public static final Set<class_2248> TARGETS = Set.of(
      class_2246.field_10260,
      class_2246.field_10398,
      class_2246.field_10027,
      class_2246.field_10316,
      class_2246.field_9987,
      class_2246.field_23152,
      class_2246.field_22109,
      class_2246.field_10442,
      class_2246.field_29029,
      class_2246.field_10013,
      class_2246.field_29220,
      class_2246.field_10034,
      class_2246.field_10443,
      class_2246.field_16328,
      class_2246.field_10312
   );

   public BlockEsp() {
      super("BlockESP");
   }

   @Override
   public void onRender(WorldRenderContext ctx) {
      if (this.mc.field_1687 != null && this.mc.field_1724 != null && ctx.consumers() != null) {
         RenderSystem.disableDepthTest(); RenderSystem.depthMask(false); try { GL11.glDisable(2929); } catch (Throwable ignored) { }
         try {
         class_4587 matrices = ctx.matrixStack();
         class_4588 lines = ctx.consumers().getBuffer(class_1921.method_23594());
         class_243 cam = ctx.camera().method_19326();
         class_2338 pp = this.mc.field_1724.method_24515();
         int r = 16;

         for (int cx = pp.method_10263() - r >> 4; cx <= pp.method_10263() + r >> 4; cx++) {
            for (int cz = pp.method_10260() - r >> 4; cz <= pp.method_10260() + r >> 4; cz++) {
               class_2818 chunk = this.mc.field_1687.method_2935().method_21730(cx, cz);
               if (chunk != null) {
                  int minY = Math.max(this.mc.field_1687.method_31607(), pp.method_10264() - r);
                  int maxY = Math.min(this.mc.field_1687.method_31600(), pp.method_10264() + r);
                  class_2339 m = new class_2339();

                  for (int x = chunk.method_12004().method_8326(); x <= chunk.method_12004().method_8327(); x++) {
                     for (int z = chunk.method_12004().method_8328(); z <= chunk.method_12004().method_8329(); z++) {
                        for (int y = minY; y <= maxY; y++) {
                           m.method_10103(x, y, z);
                           if (pp.method_19771(m, r)) {
                              class_2248 b = chunk.method_8320(m).method_26204();
                              if (TARGETS.contains(b)) {
                                 int c = colorOf(b);
                                 class_238 box = new class_238(m).method_989(-cam.field_1352, -cam.field_1351, -cam.field_1350);
                                 class_9974.method_62295(matrices, lines, box, (c >> 16 & 0xFF) / 255.0F, (c >> 8 & 0xFF) / 255.0F, (c & 0xFF) / 255.0F, 1.0F);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
         } finally { RenderSystem.depthMask(true); RenderSystem.enableDepthTest(); try { GL11.glEnable(2929); } catch (Throwable ignored) { } }
      }
   }

   static int colorOf(class_2248 b) {
      if (b == class_2246.field_10260) {
         return 16733695;
      } else if (b == class_2246.field_22109) {
         return 11162880;
      } else if (b == class_2246.field_10442 || b == class_2246.field_29029) {
         return 5636095;
      } else if (b == class_2246.field_10013 || b == class_2246.field_29220) {
         return 5635925;
      } else if (b == class_2246.field_10034 || b == class_2246.field_16328) {
         return 16755200;
      } else if (b == class_2246.field_10443) {
         return 11141290;
      } else if (b == class_2246.field_10316 || b == class_2246.field_10027 || b == class_2246.field_10398) {
         return 11141375;
      } else {
         return b == class_2246.field_23152 ? 16733525 : 16777215;
      }
   }
}
