package com.hoshi;

import com.hoshi.modules.FreeCam;
import com.hoshi.modules.Module;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.class_304;
import net.minecraft.class_3675.class_307;

public class PatchInit implements ClientModInitializer {
   private static class_304 freeCamKey;

   @Override
   public void onInitializeClient() {
      boolean found = false;
      for (Module module : HoshiClient.MODULES) {
         if (module instanceof FreeCam) {
            found = true;
            break;
         }
      }

      if (!found) {
         HoshiClient.MODULES.add(new FreeCam());
      }

      freeCamKey = KeyBindingHelper.registerKeyBinding(
         new class_304("key.hoshi.freecam", class_307.field_1668, 295, "category.hoshi")
      );

      ClientTickEvents.END_CLIENT_TICK.register(client -> {
         while (freeCamKey.method_1436()) {
            for (Module module : HoshiClient.MODULES) {
               if (module instanceof FreeCam) {
                  module.toggle();
                  break;
               }
            }
         }
      });
   }
}
