/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.onefaketablist;

import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;

import ua.darkphantom1337.onefaketablist.handlers.DialogHandler;
import ua.darkphantom1337.onefaketablist.handlers.FakeJoinHandler;
import ua.darkphantom1337.onefaketablist.handlers.FakeQuitHandler;
import ua.darkphantom1337.onefaketablist.handlers.PlayedTimeHandler;
import ua.darkphantom1337.onefaketablist.handlers.TimePartsHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

	private ProtocolManager protocolManager;

	public FakeTab faketab;
	public ConfigFile cfg;

	private Integer MaxFakePlayer = 3;
	private Integer MinFakePlayer = 0;
	private Integer FakePlayersCount = 0;
	private Integer SecondsToNextAdd = 3;
	private Integer SecondsToNextRemove = 1;
	private Integer JoinAmount = 1, QuitAmount = 1;

	private List<FakePlayer> EnabledFakePlayers = new ArrayList<FakePlayer>();
	private List<FakePlayer> OnlineFakePlayers = new ArrayList<FakePlayer>();
	private List<String> FakePlayerNames = new ArrayList<String>();

	public HashMap<String, Dialog> enabled_dialogs = new HashMap<String, Dialog>();
	public String nextdialogid = "none";
	
	public List<String> last_dialogs_id = new ArrayList<String>();
	
	public void onLoad() {
		try {
			String prefix = "§a[§eOFT§a] §f->";
			try {
				protocolManager = ProtocolLibrary.getProtocolManager();
				Bukkit.getConsoleSender().sendMessage(prefix + "§eLoading ProtocolLibrary...§aSUCCESSFULLY");
			} catch (Exception e) {
				Bukkit.getConsoleSender().sendMessage(prefix + "Loading ProtocolLibrary...§aFAILED");
			}
			try {
				faketab = new FakeTab(this, getProtocolManager());
				Bukkit.getConsoleSender().sendMessage(prefix + "§eLoading FakeTabCore...§aSUCCESSFULLY");
			} catch (Exception e) {
				Bukkit.getConsoleSender().sendMessage(prefix + "§eLoading FakeTabCore...§aFAILED");
			}
			try {
				cfg = new ConfigFile(this);
				Bukkit.getConsoleSender().sendMessage(prefix + "§eLoading config.yml...§aSUCCESSFULLY");
			} catch (Exception e) {
				Bukkit.getConsoleSender().sendMessage(prefix + "§eLoading config.yml... aFAILED");
			}
			try {
				setSecondsToNextAdd(getDefaultDelayToAdd());
				setSecondsToNextRemove(getDefaultDelayToRemove());
				setJoinAmount(cfg.getIntValue("JoinSettings.Amount"));
				setQuitAmount(cfg.getIntValue("QuitSettings.Amount"));
				this.EnabledFakePlayers = cfg.getEnabledFakePlayers();
				for (FakePlayer p : getEnabledFakePlayers())
					FakePlayerNames.add(p.getRealName());
				Bukkit.getConsoleSender().sendMessage(prefix + "§eLoading config values...§aSUCCESSFULLY");
			} catch (Exception e) {
				Bukkit.getConsoleSender().sendMessage(prefix + "§eLoading config values...§aFAILED");
			}
			Bukkit.getConsoleSender().sendMessage(prefix + "§aPlugin succesfully loaded :-) by DarkPhantom1337");
		} catch (Exception e) {
			Bukkit.getConsoleSender().sendMessage(
					"§cError in loading plugin! Error: " + e.getLocalizedMessage() + "\n§ePlugin disabled!");
			this.setEnabled(false);
		}
	}

	public void onEnable() {
		try {
			Bukkit.getConsoleSender().sendMessage("§a[§eOFT§a] §f-> §aEnabling handlers...");
			new TimePartsHandler(this, 5, (20 * 60) * 30);
			new FakeJoinHandler(this, 20, 20);
			new FakeQuitHandler(this, 20, 20);
			new PlayedTimeHandler(this, 20, 20);
			new DialogHandler(this, 20*cfg.getIntValue("DialogPeriod")/2, 20*cfg.getIntValue("DialogPeriod"));
			Bukkit.getConsoleSender().sendMessage("§a[§eOFT§a] §f-> §aRegistering events...");
			Bukkit.getPluginManager().registerEvents(new Events(this), this);
			Bukkit.getConsoleSender().sendMessage("§a[§eOFT§a] §f-> §aRegistering commands...");
			getCommand("fakestats").setExecutor(new FakeStatsCMD(this));
			Bukkit.getConsoleSender()
					.sendMessage("§a[§eOFT§f] -> §aPlugin succesfully enabled! // by Darkphantom1337, 2020");
		} catch (Exception e) {
			Bukkit.getConsoleSender().sendMessage(
					"§cError in enabling plugin! Error: " + e.getLocalizedMessage() + "\n§ePlugin disabled!");
			this.setEnabled(false);
		}
	} 

	public void onDisable() {
		Bukkit.getConsoleSender()
				.sendMessage("§a[§eOFT§a] §f-> §cPlugin succesfully disabled! // by Darkphantom1337, 2020");
	}

	public ProtocolManager getProtocolManager() {
		return this.protocolManager;
	}

	public static String color(String msg) {
		return ChatColor.translateAlternateColorCodes('&', msg);
	}

	/*
	 * EnabledFakePlayers
	 */

	public List<FakePlayer> getEnabledFakePlayers() {
		return this.EnabledFakePlayers;
	}

	public void enableFakePlayer(FakePlayer fp) {
		this.EnabledFakePlayers.add(fp);
	}

	public void disableFakePlayer(FakePlayer fp) {
		this.EnabledFakePlayers.remove(fp);
	}

	/*
	 * OnlineFakePlayers.
	 */

	public List<FakePlayer> getOnlineFakePlayers() {
		return this.OnlineFakePlayers;
	}

	public void addOnlineFakePlayer(FakePlayer fp) {
		this.OnlineFakePlayers.add(fp);
	}

	public void removeOnlineFakePlayer(FakePlayer fp) {
		this.OnlineFakePlayers.remove(fp);
	}
	/*
	 * Global methods
	 */

	public Integer getDefaultDelayToAdd() {
		return cfg.getRandomTime("Join");
	}

	public Integer getDefaultDelayToRemove() {
		return cfg.getRandomTime("Quit");
	}

	public Integer getMaxFakePlayer() {
		return this.MaxFakePlayer;
	}

	public Integer getMinFakePlayer() {
		return this.MinFakePlayer;
	}

	public Integer getFakePlayersCount() {
		return this.FakePlayersCount;
	}

	public Integer getSecondsToNextAdd() {
		return this.SecondsToNextAdd;
	}

	public Integer getSecondsToNextRemove() {
		return this.SecondsToNextRemove;
	}

	public Integer getJoinAmount() {
		return this.JoinAmount;
	}

	public Integer getQuitAmount() {
		return this.QuitAmount;
	}

	public List<String> getFakePlayerNames() {
		return this.FakePlayerNames;
	}

	public void setMaxFakePlayer(Integer value) {
		this.MaxFakePlayer = value;
	}

	public void setMinFakePlayer(Integer value) {
		this.MinFakePlayer = value;
	}

	public void setFakePlayersCount(Integer value) {
		this.FakePlayersCount = value;
	}

	public void setSecondsToNextAdd(Integer value) {
		this.SecondsToNextAdd = value;
	}

	public void setSecondsToNextRemove(Integer value) {
		this.SecondsToNextRemove = value;
	}

	public void setJoinAmount(Integer value) {
		this.JoinAmount = value;
	}

	public void setQuitAmount(Integer value) {
		this.QuitAmount = value;
	}

	public String replaceValues(String toreplace, FakePlayer p) {
		return toreplace.replaceAll("%fake_player_name%", p.getRealName()).replaceAll("&", "§");
	}
}