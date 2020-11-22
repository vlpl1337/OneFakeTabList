package ua.darkphantom1337.onefaketablist;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class Events implements Listener {

	public Main plugin;

	public Events(Main plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void onJoin(PlayerJoinEvent e) {
		String pname = e.getPlayer().getName();
		if (plugin.getFakePlayerNames().contains(pname))
			e.getPlayer().kickPlayer(plugin.cfg.getStringValue("JoinSettings.Already").replaceAll("&", "§"));
		List<Player> pl = new ArrayList<Player>();
		pl.add(e.getPlayer());
		for (FakePlayer fp : plugin.getOnlineFakePlayers())
			plugin.faketab.showPlayer(fp, pl);
	}

}
