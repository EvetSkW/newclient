package ru.newclient.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import ru.newclient.NewClient;
import ru.newclient.module.Module;

import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Path path = FabricLoader.getInstance().getConfigDir().resolve("newclient.json");
    private boolean loading;

    public void load() {
        if (!Files.exists(path)) {
            return;
        }
        try {
            loading = true;
            JsonObject root = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
            JsonElement modulesElement = root.get("modules");
            if (modulesElement != null && modulesElement.isJsonObject()) {
                JsonObject modules = modulesElement.getAsJsonObject();
                for (Module module : NewClient.getInstance().getModuleManager().getModules()) {
                    JsonElement element = modules.get(module.getName());
                    if (element != null && element.isJsonObject()) {
                        JsonObject object = element.getAsJsonObject();
                        if (object.has("enabled")) {
                            module.setEnabled(object.get("enabled").getAsBoolean());
                        }
                    }
                }
            }
        } catch (Exception e) {
            NewClient.LOGGER.error("Failed to load config", e);
        } finally {
            loading = false;
        }
    }

    public void save() {
        if (loading) {
            return;
        }
        JsonObject root = new JsonObject();
        JsonObject modules = new JsonObject();
        for (Module module : NewClient.getInstance().getModuleManager().getModules()) {
            JsonObject object = new JsonObject();
            object.addProperty("enabled", module.isEnabled());
            modules.add(module.getName(), object);
        }
        root.add("modules", modules);
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, GSON.toJson(root));
        } catch (Exception e) {
            NewClient.LOGGER.error("Failed to save config", e);
        }
    }
}
