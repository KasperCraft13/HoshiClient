package com.hoshi.modules;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import org.lwjgl.glfw.GLFW;

public class Spotify extends Module {
   public static String track = "brak";
   public static String artist = "";
   public static boolean playing;
   public static int progress;
   public static int duration;
   private String token = "";
   private int timer;
   private final HttpClient http = HttpClient.newHttpClient();
   private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("hoshiclient").resolve("spotify.token");
   private boolean wasJ;
   private boolean wasK;
   private boolean wasL;

   public Spotify() {
      super("Spotify");
   }

   @Override
   public void onEnable() {
      try {
         if (!Files.exists(FILE)) {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, "WKLEJ_TOKEN");
         }
      } catch (Exception var2) {
      }

      this.load();
      if (this.mc.field_1724 != null) {
         this.mc.field_1724.method_7353(class_2561.method_43470("Spotify plik: " + FILE.toAbsolutePath()), false);
         if (this.token.isBlank() || this.token.equals("WKLEJ_TOKEN")) {
            this.mc.field_1724.method_7353(class_2561.method_43470("Wklej access_token do tego pliku i wlacz modul jeszcze raz"), false);
         }
      }
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null && this.mc.field_1755 == null) {
         long handle = this.mc.method_22683().method_4490();
         boolean j = this.down(handle, 74);
         boolean k = this.down(handle, 75);
         boolean l = this.down(handle, 76);
         if (j && !this.wasJ) {
            this.control("previous");
         }

         if (k && !this.wasK) {
            this.control(playing ? "pause" : "play");
         }

         if (l && !this.wasL) {
            this.control("next");
         }

         this.wasJ = j;
         this.wasK = k;
         this.wasL = l;
         if (this.timer++ >= 40) {
            this.timer = 0;
            this.poll();
         }
      }
   }

   @Override
   public void onHud(class_332 ctx) {
      String title = artist.isBlank() ? track : track;
      String sub = artist.isBlank() ? (playing ? "gra" : "pauza") : artist;
      int w = Math.max(160, this.mc.field_1772.method_1727(title) + 28);
      ctx.method_25294(6, 6, 10 + w, 42, 1720413439);
      ctx.method_25294(8, 8, 8 + w, 40, -535819240);
      ctx.method_25294(8, 8, 11, 40, playing ? -14756000 : -7639809);
      ctx.method_51433(this.mc.field_1772, (playing ? "> " : "|| ") + title, 16, 12, -1, false);
      ctx.method_51433(this.mc.field_1772, sub + "   J K L", 16, 24, -4610305, false);
      if (duration > 0) {
         int bar = (int)((w - 16) * Math.min(1.0F, (float)progress / duration));
         ctx.method_25294(16, 34, 16 + (w - 16), 36, -14015432);
         ctx.method_25294(16, 34, 16 + bar, 36, -14756000);
      }
   }

   private boolean down(long handle, int key) {
      return GLFW.glfwGetKey(handle, key) == 1;
   }

   private void load() {
      try {
         if (Files.exists(FILE)) {
            this.token = Files.readString(FILE).trim();
         }
      } catch (Exception var2) {
      }
   }

   private void poll() {
      if (this.token.isBlank()) {
         this.load();
      } else {
         try {
            HttpRequest req = HttpRequest.newBuilder(URI.create("https://api.spotify.com/v1/me/player"))
               .header("Authorization", "Bearer " + this.token)
               .GET()
               .build();
            HttpResponse<String> res = this.http.send(req, BodyHandlers.ofString());
            if (res.statusCode() == 204 || res.body() == null || res.body().isBlank()) {
               track = "nic nie gra";
               playing = false;
               return;
            }

            JsonObject o = JsonParser.parseString(res.body()).getAsJsonObject();
            playing = o.has("is_playing") && o.get("is_playing").getAsBoolean();
            progress = o.has("progress_ms") ? o.get("progress_ms").getAsInt() : 0;
            JsonObject item = o.getAsJsonObject("item");
            if (item != null) {
               track = item.get("name").getAsString();
               duration = item.get("duration_ms").getAsInt();
               artist = item.getAsJsonArray("artists").get(0).getAsJsonObject().get("name").getAsString();
            }
         } catch (Exception e) {
            track = "token?";
         }
      }
   }

   private void control(String action) {
      if (!this.token.isBlank()) {
         try {
            HttpRequest req = HttpRequest.newBuilder(URI.create("https://api.spotify.com/v1/me/player/" + action))
               .header("Authorization", "Bearer " + this.token)
               .method("PUT", BodyPublishers.noBody())
               .build();
            this.http.sendAsync(req, BodyHandlers.discarding());
            this.timer = 30;
         } catch (Exception var3) {
         }
      }
   }
}
