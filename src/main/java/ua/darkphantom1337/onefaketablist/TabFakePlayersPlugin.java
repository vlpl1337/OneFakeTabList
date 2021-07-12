package ua.darkphantom1337.onefaketablist;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class TabFakePlayersPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        ProtocolManager protocolManager = ProtocolLibrary.getProtocolManager();
        TabRepository tabRepository = new YamlTabRepository(this, protocolManager);
        PlayerCreatorTask playerCreatorTask = tabRepository.loadTask();
        Bukkit.getPluginManager().registerEvents(playerCreatorTask, this);
    }


}
