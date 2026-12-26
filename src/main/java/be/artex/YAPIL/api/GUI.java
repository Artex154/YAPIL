package be.artex.YAPIL.api;

import io.papermc.paper.datacomponent.DataComponentTypes;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class GUI {
    private final Inventory inventory;
    private final Map<Integer, ItemButton> buttons;

    public static ItemStack getBorderStack(Material material) {
        ItemStack stack = new ItemStack(material);
        stack.setData(DataComponentTypes.ITEM_NAME, Component.text(" "));

        return stack;
    }

    public static final Map<Player, GUI> openGuis = new HashMap<>();

    public GUI(Component name, int amountOfRows) {
        this.inventory = Bukkit.createInventory(null, amountOfRows * 9, name);
        this.buttons = new HashMap<>();
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Map<Integer, ItemButton> getButtons() {
        return Collections.unmodifiableMap(buttons);
    }

    public GUI addButton(ItemButton button, int slot) {
        buttons.put(slot, button);
        this.inventory.setItem(slot, button.getStack().clone());
        return this;
    }

    public void openGUI(Player player) {
        openGuis.put(player, this);
        player.openInventory(this.getInventory());
    }

    public void closeGUI(Player player) {
        openGuis.remove(player);
    }

    public static GUI getOpenGUI(Player player) {
        return openGuis.get(player);
    }

    public static ItemButton getButton(Player player, int slot) {
        GUI gui = openGuis.get(player);

        if (gui == null)
            return null;

        return gui.getButtons().get(slot);
    }

    public void borderSlots(int[] slots) {
        for (int slot : slots)
            inventory.setItem(slot, getBorderStack(Material.BLUE_STAINED_GLASS_PANE));
    }

    public void borderSlots(int[] slots, Material material) {
        for (int slot : slots)
            inventory.setItem(slot, getBorderStack(material));
    }
}
