package dev.aether.visuals;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;

public final class VisualSettings {
    public boolean hud = true, crosshair = true, particles = true, rings = true, coordinates = false;
    public int accent = 0x55E8B0;
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private Path path() { return FabricLoader.getInstance().getConfigDir().resolve("aether-visuals.json"); }
    public void load() {
        try { Path p=path(); if(Files.exists(p)) {
            VisualSettings s=GSON.fromJson(Files.readString(p), VisualSettings.class);
            if(s!=null) { hud=s.hud; crosshair=s.crosshair; particles=s.particles; rings=s.rings; coordinates=s.coordinates; accent=s.accent; }
        }} catch(Exception ignored) {}
    }
    public void save() { try { Files.writeString(path(), GSON.toJson(this)); } catch(Exception ignored) {} }
}
