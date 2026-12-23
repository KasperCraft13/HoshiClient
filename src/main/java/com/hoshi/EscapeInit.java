package com.hoshi;

import com.hoshi.modules.AutoEscape;
import com.hoshi.modules.AutoLog;
import com.hoshi.modules.CombatTag;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.Chat;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.Game;

public class EscapeInit implements ClientModInitializer {
   public void onInitializeClient() {
      com.hoshi.HoshiClient.MODULES.add(new AutoLog());
      com.hoshi.HoshiClient.MODULES.add(new AutoEscape());
      ClientReceiveMessageEvents.GAME.register((Game)(message, overlay) -> {
         if (overlay) {
            CombatTag.onOverlay(message);
         }
      });
      ClientReceiveMessageEvents.CHAT.register((Chat)(message, signedMessage, sender, params, receptionTimestamp) -> CombatTag.onOverlay(message));
   }
}
