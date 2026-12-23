package com.hoshi.modules;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1921;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_9974;

public class LogoutSpots extends Module {
   public static final Map<UUID, LogoutSpots.Spot> SPOTS = new ConcurrentHashMap<>();
   private final Map<UUID, class_243> positions = new ConcurrentHashMap<>();
   private final Map<UUID, String> names = new ConcurrentHashMap<>();

   public LogoutSpots() {
      super("LogoutSpots");
   }

   @Override
   public void onRender(WorldRenderContext ctx) {
      if (this.mc.field_1687 != null && this.mc.field_1724 != null && ctx.consumers() != null) {
         Set<UUID> seen = new HashSet<>();

         for (class_742 p : this.mc.field_1687.method_18456()) {
            if (p != this.mc.field_1724) {
               UUID id = p.method_5667();
               seen.add(id);
               this.positions.put(id, p.method_19538());
               this.names.put(id, p.method_5477().getString());
               SPOTS.remove(id);
            }
         }

         if (this.mc.method_1562() != null) {
            Set<UUID> tab = new HashSet<>();

            for (class_640 e : this.mc.method_1562().method_2880()) {
               tab.add(e.method_2966().getId());
            }

            for (UUID id : new ArrayList<>(this.positions.keySet())) {
               if (!seen.contains(id) && !tab.contains(id) && !SPOTS.containsKey(id)) {
                  class_243 pos = this.positions.remove(id);
                  String name = this.names.getOrDefault(id, "?");
                  if (pos != null) {
                     SPOTS.put(id, new LogoutSpots.Spot(name, pos));
                  }
               }
            }
         }

         long now = System.currentTimeMillis();
         SPOTS.entrySet().removeIf(e -> now - e.getValue().time > 300000L);
         class_4587 matrices = ctx.matrixStack();
         class_4588 lines = ctx.consumers().getBuffer(class_1921.method_23594());
         class_243 cam = ctx.camera().method_19326();

         for (LogoutSpots.Spot s : SPOTS.values()) {
            class_238 box = new class_238(
                  s.pos.field_1352 - 0.3, s.pos.field_1351, s.pos.field_1350 - 0.3, s.pos.field_1352 + 0.3, s.pos.field_1351 + 1.8, s.pos.field_1350 + 0.3
               )
               .method_989(-cam.field_1352, -cam.field_1351, -cam.field_1350);
            class_9974.method_62295(matrices, lines, box, 1.0F, 0.25F, 0.25F, 1.0F);
         }
      }
   }

   public static class Spot {
      public final String name;
      public final class_243 pos;
      public final long time;

      public Spot(String n, class_243 p) {
         this.name = n;
         this.pos = p;
         this.time = System.currentTimeMillis();
      }
   }
}
