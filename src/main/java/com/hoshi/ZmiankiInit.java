package com.hoshi;

import com.hoshi.modules.Module;
import com.hoshi.modules.Zmianki;
import net.fabricmc.api.ClientModInitializer;

public class ZmiankiInit implements ClientModInitializer {
   public void onInitializeClient() {
      try {
         boolean has = false;

         for (Module m : com.hoshi.HoshiClient.MODULES) {
            if ("Zmianki".equals(m.getName())) {
               has = true;
               break;
            }
         }

         if (!has) {
            com.hoshi.HoshiClient.MODULES.add(new Zmianki());
         }
      } catch (Throwable t) {
         System.out.println("[Hoshi] Zmianki fail: " + t);
      }
   }
}
