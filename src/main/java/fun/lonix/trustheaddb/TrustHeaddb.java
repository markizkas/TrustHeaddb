package fun.lonix.trustheaddb;

import fun.lonix.trustheaddb.commands.HeadCommand;
import fun.lonix.trustheaddb.commands.HeadTabCompleter;
import fun.lonix.trustheaddb.utils.MenuListener;
import org.bukkit.plugin.java.JavaPlugin;

public class TrustHeaddb extends JavaPlugin {

    private static TrustHeaddb instance;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        getCommand("thdb").setExecutor(new HeadCommand());
        getCommand("thdb").setTabCompleter(new HeadTabCompleter());

        getServer().getPluginManager().registerEvents(new MenuListener(), this);

        getLogger().info("TrustHeaddb активирован!");
    }

    public static TrustHeaddb getInstance() {
        return instance;
    }
}