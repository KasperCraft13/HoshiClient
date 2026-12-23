package com.hoshi.modules;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1296;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1569;
import net.minecraft.class_1588;
import net.minecraft.class_1657;
import net.minecraft.class_1921;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_9974;
import org.lwjgl.opengl.GL11;

public class Esp extends Module {
   public Esp() {
      super("ESP");
   }

   @Override
   public void onRender(WorldRenderContext ctx) {
      if (this.mc.field_1687 != null && this.mc.field_1724 != null && ctx.consumers() != null) {
         RenderSystem.disableDepthTest();
         RenderSystem.depthMask(false);

         try {
            GL11.glDisable(2929);
         } catch (Throwable var14) {
         }

         class_4587 matrices = ctx.matrixStack();
         class_4588 lines = ctx.consumers().getBuffer(class_1921.method_23594());
         class_243 cam = ctx.camera().method_19326();

         for (class_1297 e : this.mc.field_1687.method_18112()) {
            if (e instanceof class_1309 live && e != this.mc.field_1724 && live.method_5805()) {
               int color = colorOf(live);
               if (color >= 0) {
                  class_238 box = live.method_5829().method_989(-cam.field_1352, -cam.field_1351, -cam.field_1350);
                  float rf = (color >> 16 & 0xFF) / 255.0F;
                  float gf = (color >> 8 & 0xFF) / 255.0F;
                  float bf = (color & 0xFF) / 255.0F;
                  class_9974.method_62295(matrices, lines, box, rf, gf, bf, 1.0F);
               }
            }
         }

         try {
            GL11.glEnable(2929);
         } catch (Throwable var13) {
         }

         RenderSystem.depthMask(true);
         RenderSystem.enableDepthTest();
      }
   }

   static int colorOf(class_1309 e) {
      if (e instanceof class_1657 p) {
         if (Friends.is(p)) {
            return RenderCfg.showFriends ? RenderCfg.friendColor : -1;
         } else {
            return RenderCfg.showPlayers ? RenderCfg.playerColor : -1;
         }
      } else if (isNeutral(e)) {
         return RenderCfg.showNeutral ? RenderCfg.neutralColor : -1;
      } else {
         return RenderCfg.showMobs ? RenderCfg.mobColor : -1;
      }
   }

   static boolean isNeutral(class_1309 e) {
      if (e instanceof class_1588 || e instanceof class_1569) {
         return false;
      } else if (!(e instanceof class_1429) && !(e instanceof class_1296)) {
         String n = e.method_5864().method_5882().toLowerCase();
         return n.contains("cow")
            || n.contains("pig")
            || n.contains("sheep")
            || n.contains("chicken")
            || n.contains("horse")
            || n.contains("villager")
            || n.contains("cat")
            || n.contains("wolf")
            || n.contains("fox")
            || n.contains("rabbit")
            || n.contains("goat")
            || n.contains("camel")
            || n.contains("axolotl")
            || n.contains("sniffer")
            || n.contains("allay")
            || n.contains("bat")
            || n.contains("squid")
            || n.contains("dolphin")
            || n.contains("turtle")
            || n.contains("parrot");
      } else {
         return true;
      }
   }
}
