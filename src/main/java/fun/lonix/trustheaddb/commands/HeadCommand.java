package fun.lonix.trustheaddb.commands;

import fun.lonix.trustheaddb.TrustHeaddb;
import fun.lonix.trustheaddb.utils.SkullUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

import java.util.UUID;

public class HeadCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) return true;
        Player player = (Player) sender;
        TrustHeaddb plugin = TrustHeaddb.getInstance();

        if (args.length == 0) {
            player.sendMessage(ChatColor.AQUA + "Инструкция по использованию:");
            player.sendMessage(ChatColor.YELLOW + "/hdb add <Base64> — Добавить голову (с mcheads.ru)");
            player.sendMessage(ChatColor.YELLOW + "/hdb my — Посмотреть свои головы");
            player.sendMessage(ChatColor.YELLOW + "/hdb <категория|поиск> — База данных");
            return true;
        }

        if (args[0].equalsIgnoreCase("add")) {
            if (args.length < 2) {
                player.sendMessage(ChatColor.RED + "Ошибка: Введите Base64 текстуру с mcheads.ru");
                return true;
            }
            String texture = args[1];
            String path = "player_heads." + player.getUniqueId() + "." + UUID.randomUUID().toString().substring(0, 8);

            plugin.getConfig().set(path + ".texture", texture);
            plugin.getConfig().set(path + ".name", "&bГолова игрока " + player.getName());
            plugin.saveConfig();

            player.sendMessage(ChatColor.GREEN + "Голова успешно сохранена в категорию /hdb my!");
            return true;
        }

        if (args[0].equalsIgnoreCase("my")) {
            openMyHeads(player);
            return true;
        }

        openHeadsMenu(player, args[0].toLowerCase());
        return true;
    }

    private void openMyHeads(Player player) {
        TrustHeaddb plugin = TrustHeaddb.getInstance();
        Inventory gui = Bukkit.createInventory(null, 54, "Мои головы");
        ConfigurationSection section = plugin.getConfig().getConfigurationSection("player_heads." + player.getUniqueId());

        if (section == null || section.getKeys(false).isEmpty()) {
            player.sendMessage(ChatColor.RED + "Ваш список пуст! Добавьте голову через /hdb add");
            return;
        }

        for (String key : section.getKeys(false)) {
            String tex = section.getString(key + ".texture");
            String name = section.getString(key + ".name");
            gui.addItem(SkullUtils.getCustomHead(tex, ChatColor.translateAlternateColorCodes('&', name)));
        }
        player.openInventory(gui);
    }

    public void openHeadsMenu(Player player, String query) {
        TrustHeaddb plugin = TrustHeaddb.getInstance();
        ConfigurationSection categories = plugin.getConfig().getConfigurationSection("categories");
        Inventory gui = Bukkit.createInventory(null, 54, "Поиск: " + query);
        boolean found = false;

        if (categories != null && categories.contains(query)) {
            ConfigurationSection catHeads = categories.getConfigurationSection(query + ".heads");
            for (String key : catHeads.getKeys(false)) {
                gui.addItem(SkullUtils.getCustomHead(catHeads.getString(key + ".texture"),
                        ChatColor.translateAlternateColorCodes('&', catHeads.getString(key + ".name"))));
            }
            found = true;
        }

        if (found) player.openInventory(gui);
        else player.sendMessage(ChatColor.RED + "Ничего не найдено.");
    }
}