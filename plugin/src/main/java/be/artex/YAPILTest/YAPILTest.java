package be.artex.YAPILTest;

import be.artex.YAPIL.YAPInventoryLib;
import org.bukkit.plugin.java.JavaPlugin;

public class YAPILTest extends JavaPlugin {
    @Override
    public void onEnable() {
        YAPInventoryLib.yapil(this).load();
    }
}
