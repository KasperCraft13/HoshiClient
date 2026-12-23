package com.hoshi.modules;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_310;
import net.minecraft.class_332;

public abstract class Module {
   protected final class_310 mc = class_310.method_1551();
   private final String name;
   private boolean enabled;

   public Module(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void toggle() {
      this.setEnabled(!this.enabled);
   }

   public void setEnabled(boolean state) {
      if (this.enabled != state) {
         this.enabled = state;
         if (this.enabled) {
            this.onEnable();
         } else {
            this.onDisable();
         }
      }
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public void onTick() {
   }

   public void onRender(WorldRenderContext ctx) {
   }

   public void onHud(class_332 ctx) {
   }
}
