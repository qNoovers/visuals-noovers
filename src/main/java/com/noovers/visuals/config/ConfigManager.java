package com.noovers.visuals.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.noovers.visuals.module.Module;
import com.noovers.visuals.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public final class ConfigManager {
    private ConfigManager() {}

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("nooversvisuals.json");

    public static void load() {
        try {
            if (!Files.exists(FILE)) return;
            JsonObject root = GSON.fromJson(Files.readString(FILE), JsonObject.class);
            JsonObject mods = root.getAsJsonObject("modules");
            if (mods == null) return;
            for (Module m : ModuleManager.getModules()) {
                if (mods.has(m.name)) {
                    boolean en = mods.getAsJsonObject(m.name).get("enabled").getAsBoolean();
                    m.setEnabled(en);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void save() {
        try {
            JsonObject root = new JsonObject();
            JsonObject mods = new JsonObject();
            for (Module m : ModuleManager.getModules()) {
                JsonObject o = new JsonObject();
                o.addProperty("enabled", m.isEnabled());
                mods.add(m.name, o);
            }
            root.add("modules", mods);
            Files.writeString(FILE, GSON.toJson(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
