package ua.darkphantom1337.onefaketablist;

import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    private ProtocolManager protocolManager;

    public void onLoad() {
        this.getLogger().info("Plugin loading...");
        protocolManager = ProtocolLibrary.getProtocolManager();
    }

    public void onEnable(){
        ProtocolManager protocolManager = ProtocolLibrary.getProtocolManager();
        TabRepository tabRepository = new YamlTabRepository(this, protocolManager);
        PlayerCreatorTask playerCreatorTask = tabRepository.loadTask();
        Bukkit.getPluginManager().registerEvents(playerCreatorTask, this);
        this.getLogger().info("Plugin succesfully enabled! // by Darkphantom1337, 2020");
    }

    public void onDisable(){
        this.getLogger().info("Plugin succesfully disabled! // by Darkphantom1337, 2020");
    }

    public ProtocolManager getProtocolManager(){
        return this.protocolManager;
    }
}
