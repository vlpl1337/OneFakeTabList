package ua.darkphantom1337.onefaketablist;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.henrya.pingapi.PingAPI;
import org.henrya.pingapi.PingEvent;
import org.henrya.pingapi.PingListener;

public class Events implements Listener, PingListener {

	public Main plugin;

	public Events(Main plugin) {
		this.plugin = plugin;
		PingAPI.registerListener(this);
	}

	public void onPing(PingEvent event) {
		event.getReply().setMOTD(plugin.cfg.getStringValue("MOTD").replaceAll("&", "§"));
		event.getReply().setOnlinePlayers(Bukkit.getOnlinePlayers().size() + plugin.getOnlineFakePlayers().size());
	}

	@EventHandler
	public void onJoin(PlayerJoinEvent e) {
		String pname = e.getPlayer().getName();
		if (plugin.getFakePlayerNames().contains(pname) || plugin.getFakePlayerNames().contains(pname.toLowerCase())) {
			e.getPlayer().kickPlayer(plugin.cfg.getStringValue("JoinSettings.Already").replaceAll("&", "§"));
			return;
		}
		List<Player> pl = new ArrayList<Player>();
		pl.add(e.getPlayer());
		for (FakePlayer fp : plugin.getOnlineFakePlayers())
			plugin.faketab.showPlayer(fp, pl);
	}

	@EventHandler
	public void onCmd(PlayerCommandPreprocessEvent e) {
		String msg = e.getMessage();
		for (FakePlayer p : plugin.getOnlineFakePlayers()) {
			if (msg.contains(p.getRealName()) || msg.contains(p.getRealName().toLowerCase())) {
				e.setCancelled(true);
				if (plugin.cfg.isSet("Commands." + msg.split(" ")[0].replaceAll("/", "") + ".Answer")) {
					e.getPlayer()
							.sendMessage(plugin.cfg
									.getStringValue("Commands." + msg.split(" ")[0].replaceAll("/", "") + ".Answer")
									.replaceAll("&", "§"));
				} else {
					e.getPlayer().sendMessage(plugin.cfg.getStringValue("Commands.OTHER.Answer").replaceAll("&", "§"));
				}
			}
		}
	}

}
