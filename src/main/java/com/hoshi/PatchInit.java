package com.hoshi;

import com.hoshi.modules.FreeCam;
import com.hoshi.modules.Module;
import java.util.Iterator;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.class_304;
import net.minecraft.class_3675.class_307;

public class PatchInit implements ClientModInitializer {
   private static class_304 freeCamKey;

   public void onInitializeClient() {
      boolean has = false;

      for (Module m : com.hoshi.HoshiClient.MODULES) {
         if ("FreeCam".equals(m.getName())) {
            has = true;
         }
      }

      if (!has) {
         com.hoshi.HoshiClient.MODULES.add(new FreeCam());
      }

      freeCamKey = KeyBindingHelper.registerKeyBinding(new class_304("key.hoshi.freecam", class_307.field_1668, 295, "category.hoshi"));
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)c -> {
         label19:
         while (freeCamKey.method_1436()) {
            Iterator var1x = com.hoshi.HoshiClient.MODULES.iterator();

            Module m;
            do {
               if (!var1x.hasNext()) {
                  continue label19;
               }

               mx = (Module)var1x.next();
            } while (!(mx instanceof FreeCam));

            mx.toggle();
         }
      });
   }
}
