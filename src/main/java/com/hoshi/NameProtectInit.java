package com.hoshi;

import com.hoshi.modules.NameProtect;
import net.fabricmc.api.ClientModInitializer;

public class NameProtectInit implements ClientModInitializer {
   public void onInitializeClient() {
      com.hoshi.HoshiClient.MODULES.add(new NameProtect());
   }
}
