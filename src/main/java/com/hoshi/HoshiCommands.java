package com.hoshi;

import com.hoshi.modules.ItemEsp;
import com.hoshi.modules.NameProtect;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2561;

public class HoshiCommands implements ClientModInitializer {
   public void onInitializeClient() {
      ClientCommandRegistrationCallback.EVENT
         .register(
            (ClientCommandRegistrationCallback)(dispatcher, registryAccess) -> {
               dispatcher.register(
                  (LiteralArgumentBuilder)ClientCommandManager.literal("hitemesp").then(ClientCommandManager.literal("tracers").executes(ctx -> {
                     ItemEsp.tracers = !ItemEsp.tracers;
                     ((FabricClientCommandSource)ctx.getSource())
                        .sendFeedback(class_2561.method_43470("[ItemESP] tracers: " + (ItemEsp.tracers ? "ON" : "OFF")));
                     return 1;
                  }))
               );
               dispatcher.register(
                  (LiteralArgumentBuilder)ClientCommandManager.literal("hname")
                     .then(ClientCommandManager.argument("nick", StringArgumentType.greedyString()).executes(ctx -> {
                        String nick = StringArgumentType.getString(ctx, "nick").trim();
                        if (nick.isEmpty()) {
                           nick = "Player";
                        }

                        NameProtect.fakeName = nick;

                        try {
                           Path f = FabricLoader.getInstance().getConfigDir().resolve("hoshiclient").resolve("nameprotect.txt");
                           Files.createDirectories(f.getParent());
                           Files.writeString(f, nick);
                        } catch (Exception var3) {
                        }

                        ((FabricClientCommandSource)ctx.getSource()).sendFeedback(class_2561.method_43470("[NameProtect] fake name = " + nick));
                        return 1;
                     }))
               );
            }
         );
   }
}
