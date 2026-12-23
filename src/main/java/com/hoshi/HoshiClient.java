package com.hoshi;

import com.hoshi.gui.ClickGui;
import com.hoshi.modules.ArmorHud;
import com.hoshi.modules.AutoDripstone;
import com.hoshi.modules.ItemEsp;
import com.hoshi.modules.ChinaHat;
import com.hoshi.modules.Coords;
import com.hoshi.modules.Esp;
import com.hoshi.modules.Fly;
import com.hoshi.modules.FriendsModule;
import com.hoshi.modules.Fullbright;
import com.hoshi.modules.JumpCircles;
import com.hoshi.modules.Keystrokes;
import com.hoshi.modules.KillAura;
import com.hoshi.modules.LookBlock;
import com.hoshi.modules.LowHP;
import com.hoshi.modules.Module;
import com.hoshi.modules.NameTags;
import com.hoshi.modules.NoFall;
import com.hoshi.modules.NoFriendDamage;
import com.hoshi.modules.NoPush;
import com.hoshi.modules.PotionHud;
import com.hoshi.modules.Spotify;
import com.hoshi.modules.TargetHud;
import com.hoshi.modules.Tracers;
import com.hoshi.modules.Trails;
import com.hoshi.modules.XRay;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.AfterEntities;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_404;
import net.minecraft.class_4185;
import net.minecraft.class_3675.class_307;

public class HoshiClient implements ClientModInitializer {
   public static final List<Module> MODULES = new ArrayList<>();
   public static boolean enabled = true;
   public static class_304 openGui;

   public void onInitializeClient() {
      MODULES.add(new Fly());
      MODULES.add(new NoFall());
      MODULES.add(new AutoDripstone());
      MODULES.add(new Esp());
      MODULES.add(new Tracers());
      MODULES.add(new XRay());
      MODULES.add(new NoPush());
      MODULES.add(new FriendsModule());
      MODULES.add(new NoFriendDamage());
      MODULES.add(new JumpCircles());
      MODULES.add(new NameTags());
      MODULES.add(new Fullbright());
      MODULES.add(new Trails());
      MODULES.add(new ChinaHat());
      MODULES.add(new ItemEsp());
      MODULES.add(new TargetHud());
      MODULES.add(new ArmorHud());
      MODULES.add(new Keystrokes());
      MODULES.add(new Coords());
      MODULES.add(new PotionHud());
      MODULES.add(new LowHP());
      MODULES.add(new LookBlock());
      MODULES.add(new KillAura());
      MODULES.add(new Spotify());


      openGui = KeyBindingHelper.registerKeyBinding(new class_304("key.hoshi.open", class_307.field_1668, 344, "category.hoshi"));
      ScreenEvents.AFTER_INIT.register((AfterInit)(client, screen, width, height) -> {
         if (screen instanceof class_404) {
            class_4185 button = class_4185.method_46430(class_2561.method_43470(enabled ? "Hoshi: ON" : "Hoshi: OFF"), b -> {
               setEnabled(!enabled);
               b.method_25355(class_2561.method_43470(enabled ? "Hoshi: ON" : "Hoshi: OFF"));
            }).method_46434(width / 2 - 100, height - 52, 200, 20).method_46431();
            Screens.getButtons(screen).add(button);
         }
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         while (openGui.method_1436()) {
            if (client.field_1755 == null) {
               client.method_1507(new ClickGui());
            } else if (client.field_1755 instanceof ClickGui) {
               client.method_1507(null);
            }
         }

         if (blocked(client)) {
            if (client.field_1724 != null && client.field_1724.field_3944 != null) {
               client.field_1724.field_3944.method_48296().method_10747(class_2561.method_43470("Hoshi jest zablokowany na tym serwerze"));
            }
         } else if (enabled && client.field_1724 != null) {
            for (Module m : MODULES) {
               if (m.isEnabled()) {
                  m.onTick();
               }
            }
         }
      });
      WorldRenderEvents.AFTER_ENTITIES.register((AfterEntities)ctx -> {
         if (!blocked(class_310.method_1551()) && enabled) {
            for (Module m : MODULES) {
               if (m.isEnabled()) {
                  m.onRender(ctx);
               }
            }
         }
      });
      HudRenderCallback.EVENT.register((HudRenderCallback)(ctx, tick) -> {
         if (!blocked(class_310.method_1551()) && enabled && class_310.method_1551().field_1724 != null) {
            for (Module m : MODULES) {
               if (m.isEnabled()) {
                  m.onHud(ctx);
               }
            }
         }
      });
   }

   public static boolean blocked(class_310 client) {
      if (client != null && client.method_1558() != null) {
         String a = client.method_1558().field_3761.toLowerCase();
         return a.contains("hoshicraft.com.pl") || a.contains("hoshicraft.icsv.pl");
      } else {
         return false;
      }
   }

   public static void setEnabled(boolean value) {
      enabled = value;
      if (!enabled) {
         for (Module m : MODULES) {
            m.setEnabled(false);
         }
      }
   }
}
