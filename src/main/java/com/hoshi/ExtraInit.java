package com.hoshi;

import com.hoshi.modules.AutoTotem;
import com.hoshi.modules.AutoTrap;
import com.hoshi.modules.BlockEsp;
import com.hoshi.modules.LogoutSpots;
import net.fabricmc.api.ClientModInitializer;

public class ExtraInit implements ClientModInitializer {
   public void onInitializeClient() {
      com.hoshi.HoshiClient.MODULES.add(new BlockEsp());
      com.hoshi.HoshiClient.MODULES.add(new LogoutSpots());
      com.hoshi.HoshiClient.MODULES.add(new AutoTotem());
      com.hoshi.HoshiClient.MODULES.add(new AutoTrap());
   }
}
