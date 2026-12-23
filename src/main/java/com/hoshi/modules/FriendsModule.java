package com.hoshi.modules;

import net.minecraft.class_1657;
import net.minecraft.class_2561;
import org.lwjgl.glfw.GLFW;

public class FriendsModule extends Module {
   private boolean was;

   public FriendsModule() {
      super("Friends");
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null && this.mc.field_1755 == null) {
         long handle = this.mc.method_22683().method_4490();
         boolean f = GLFW.glfwGetKey(handle, 70) == 1;
         if (f && !this.was && this.mc.field_1692 instanceof class_1657 p && p != this.mc.field_1724) {
            String name = p.method_5477().getString();
            if (Friends.is(name)) {
               Friends.remove(name);
               this.mc.field_1724.method_7353(class_2561.method_43470("Usunieto " + name), true);
            } else {
               Friends.add(name);
               this.mc.field_1724.method_7353(class_2561.method_43470("Dodano " + name), true);
            }
         }

         this.was = f;
      }
   }

   public String modeName() {
      return Friends.all().size() + " nickow  F=dodaj";
   }
}
