package com.hoshi;
import com.google.gson.*;
import com.hoshi.modules.Module;
import com.hoshi.modules.RenderCfg;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
public final class Config {
 private static final Gson GSON=new GsonBuilder().setPrettyPrinting().create();
 private static final Set<String> SKIP=Set.of("active","realName","track","artist","playing","progress","duration","camX","camY","camZ","yaw","pitch","token","timer","wasJ","wasK","wasL");
 private static Path file(){return FabricLoader.getInstance().getConfigDir().resolve("hoshiclient").resolve("config.json");}
 public static void save(){try{JsonObject root=new JsonObject(),mods=new JsonObject(),settings=new JsonObject();for(Module m:HoshiClient.MODULES){mods.addProperty(m.getName(),m.isEnabled());JsonObject o=new JsonObject();write(o,m.getClass(),m);settings.add(m.getName(),o);}JsonObject render=new JsonObject();write(render,RenderCfg.class,null);settings.add("RenderCfg",render);root.add("modules",mods);root.add("settings",settings);Path p=file();Files.createDirectories(p.getParent());Files.writeString(p,GSON.toJson(root),StandardCharsets.UTF_8);}catch(Exception e){System.err.println("[Hoshi] config save: "+e);}}
 public static void load(){Path p=file();if(!Files.isRegularFile(p))return;try{JsonObject root=JsonParser.parseString(Files.readString(p,StandardCharsets.UTF_8)).getAsJsonObject();JsonObject settings=root.has("settings")&&root.get("settings").isJsonObject()?root.getAsJsonObject("settings"):new JsonObject(),mods=root.has("modules")&&root.get("modules").isJsonObject()?root.getAsJsonObject("modules"):new JsonObject();for(Module m:HoshiClient.MODULES)if(settings.has(m.getName())&&settings.get(m.getName()).isJsonObject())read(settings.getAsJsonObject(m.getName()),m.getClass(),m);if(settings.has("RenderCfg")&&settings.get("RenderCfg").isJsonObject())read(settings.getAsJsonObject("RenderCfg"),RenderCfg.class,null);for(Module m:HoshiClient.MODULES){JsonElement e=mods.get(m.getName());if(e!=null&&e.isJsonPrimitive()&&e.getAsJsonPrimitive().isBoolean())m.setEnabled(e.getAsBoolean());}System.out.println("[Hoshi] config loaded "+p);}catch(Exception e){System.err.println("[Hoshi] config load: "+e);}}
 private static void write(JsonObject o,Class<?> c,Object instance)throws IllegalAccessException{for(Field f:c.getDeclaredFields()){int m=f.getModifiers();if(Modifier.isFinal(m)||f.isSynthetic()||SKIP.contains(f.getName())||!supported(f.getType()))continue;f.setAccessible(true);Object v=Modifier.isStatic(m)?f.get(null):instance==null?null:f.get(instance);if(v!=null)o.add(f.getName(),GSON.toJsonTree(v));}}
 private static void read(JsonObject o,Class<?> c,Object instance)throws IllegalAccessException{for(Field f:c.getDeclaredFields()){int m=f.getModifiers();if(Modifier.isFinal(m)||f.isSynthetic()||SKIP.contains(f.getName())||!supported(f.getType()))continue;JsonElement e=o.get(f.getName());if(e==null||e.isJsonNull())continue;f.setAccessible(true);Object v=GSON.fromJson(e,f.getGenericType());if(Modifier.isStatic(m))f.set(null,v);else if(instance!=null)f.set(instance,v);}}
 private static boolean supported(Class<?> c){return c.isPrimitive()||c==String.class||c.isEnum()||c==Boolean.class||c==Integer.class||c==Long.class||c==Double.class||c==Float.class;}
 private Config(){}
}
