package fun.lonix.trustheaddb.utils;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class MenuListener implements Listener {

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;

        String title = event.getView().getTitle();

        if (title.contains("Поиск:") ||
                title.contains("TrustHead Database") ||
                title.equals("Мои головы") ||
                title.contains("База голов")) {

            event.setCancelled(true);

            if (event.getClickedInventory() == null ||
                    event.getClickedInventory().equals(event.getWhoClicked().getInventory())) {
                return;
            }

            ItemStack clickedItem = event.getCurrentItem();
            if (clickedItem == null || clickedItem.getType() == Material.AIR) return;

            Player player = (Player) event.getWhoClicked();

            ItemStack headToGive = clickedItem.clone();
            player.getInventory().addItem(headToGive);

            String displayName = headToGive.getItemMeta().hasDisplayName() ?
                    headToGive.getItemMeta().getDisplayName() : "Голова";

            player.sendMessage(ChatColor.GREEN + "Вы получили: " + ChatColor.RESET + displayName);
        }
    }
}