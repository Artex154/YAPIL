package be.artex.YAPIL;

import be.artex.YAPIL.listener.YAPILInventoryClickListener;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;

public class YAPInventoryLib {
    private static final Map<JavaPlugin, YAPInventoryLib> plugins = new HashMap<>();

    private final JavaPlugin plugin;

    private YAPInventoryLib(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Retrieves the plugin's YAPInventoryLib instance.
     * @param plugin the plugin to retrieve the instance with
     * @return the plugin's YAPInventoryLib instance
     */
    public static YAPInventoryLib yapil(JavaPlugin plugin) {
        return plugins.computeIfAbsent(plugin, YAPInventoryLib::new);
    }

    /**
     * Loads the library's listener.
     */
    public void load() {
        plugin.getServer().getPluginManager().registerEvents(new YAPILInventoryClickListener(), plugin);
    }
}
