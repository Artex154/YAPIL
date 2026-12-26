package be.artex.YAPIL.listener;

import be.artex.YAPIL.api.GUI;
import be.artex.YAPIL.api.ItemButton;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class YAPILInventoryClickListener implements Listener {
    @EventHandler(priority = EventPriority.HIGH)
    public void onInventoryClick(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();

        if (event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR)
            return;

        GUI gui = GUI.getOpenGUI(player);

        if (gui == null || !gui.getInventory().equals(event.getClickedInventory()))
            return;

        int slot = event.getSlot();

        ItemButton button = gui.getButtons().get(slot);

        if (button == null)
            return;

        event.setCancelled(true);
        button.clicked(event);
    }
}
