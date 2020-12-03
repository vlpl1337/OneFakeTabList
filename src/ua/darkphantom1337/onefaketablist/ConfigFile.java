/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.onefaketablist;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigFile {

	private FileConfiguration filecfg;
	private Main plugin;
	private File file;

	public ConfigFile(Main plugin) {
		this.plugin = plugin;
		setupCfgFile();
		if (getCfgFile().isSet("OneFakeTabList"))
			saveCfgFile();
		else
			firstFill();
	}

	private void setupCfgFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "config.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private FileConfiguration getCfgFile() {
		return filecfg;
	}

	public void saveCfgFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadCfgFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private void firstFill() {
		getCfgFile().set("OneFakeTabList", " File: config.yml || Author: DarkPhantom1337");
		getCfgFile().set("MOTD", "§aTHIS IS SUPER DARK MOTD");

		getCfgFile().set("EnabledTimeParts",
				Arrays.asList(new String[] { "PartOne", "PartTwo", "PartThree", "PartFour" }));
		getCfgFile().set("TimeSettings.PartOne.Time", "00/10");
		getCfgFile().set("TimeSettings.PartOne.MinMaxPlayers", "3/10");
		getCfgFile().set("TimeSettings.PartTwo.Time", "11/16");
		getCfgFile().set("TimeSettings.PartTwo.MinMaxPlayers", "10/28");
		getCfgFile().set("TimeSettings.PartThree.Time", "17/20");
		getCfgFile().set("TimeSettings.PartThree.MinMaxPlayers", "15/35");
		getCfgFile().set("TimeSettings.PartFour.Time", "21/23");
		getCfgFile().set("TimeSettings.PartFour.MinMaxPlayers", "5/15");
		getCfgFile().set("JoinSettings.Amount", 1);
		getCfgFile().set("JoinSettings.Delay", "7/12");
		getCfgFile().set("JoinSettings.Msg", "§e%fake_player_name% joined to server!");
		getCfgFile().set("JoinSettings.Already", "&cИгрок уже играет на сервере");

		getCfgFile().set("QuitSettings.Amount", 1);
		getCfgFile().set("QuitSettings.MinPlayedTime", "60/240");
		getCfgFile().set("QuitSettings.Delay", "20/32");
		getCfgFile().set("QuitSettings.Msg", "§e%fake_player_name% quit!");
		getCfgFile().set("Commands.msg.Answer", "§aВаше сообщение отправлено..");
		getCfgFile().set("Commands.OTHER.Answer", "§cИзвините, произошла ошибка при отправке сообщения.");
		getCfgFile().set("ChatMessageFormat", "%prefix% %name% %suffix%: %msg%");
		getCfgFile().set("EnabledDialogs", Arrays.asList(new String[] { "d1" }));
		getCfgFile().set("DialogPeriod", 60);
		getCfgFile().set("Dialogs.d1.Period", "4/7");
		getCfgFile().set("Dialogs.d1.Msg", "Всем привет! Я Ваня, с кем можно рядом жить?");
		getCfgFile().set("Dialogs.d1.MemberCount", 3);
		getCfgFile().set("Dialogs.d1.Answers", "d1_ans1,ans2,d1_ans3");

		getCfgFile().set("Dialogs.d1_ans1.Period", 8);
		getCfgFile().set("Dialogs.d1_ans1.Msg", "Хай");
		getCfgFile().set("Dialogs.d1_ans1.MemberCount", 0);
		getCfgFile().set("Dialogs.d1_ans1.Answers", "none");

		getCfgFile().set("Dialogs.ans2.Period", 25);
		getCfgFile().set("Dialogs.ans2.Msg", "Здравствуй!");
		getCfgFile().set("Dialogs.ans2.MemberCount", 0);
		getCfgFile().set("Dialogs.ans2.Answers", "s3");

		getCfgFile().set("Dialogs.d1_ans3.Period", "3/5");
		getCfgFile().set("Dialogs.d1_ans3.Msg", "Приветики :-) Давай со мной!");
		getCfgFile().set("Dialogs.d1_ans3.MemberCount", 0);
		getCfgFile().set("Dialogs.d1_ans3.Answers", "none");

		getCfgFile().set("Dialogs.s3.Period", "3/5");
		getCfgFile().set("Dialogs.s3.Msg", "У меня дом маленький сори :-(");
		getCfgFile().set("Dialogs.s3.MemberCount", 0);
		getCfgFile().set("Dialogs.s3.Answers", "none");

		getCfgFile().set("EnabledFakePlayers", Arrays.asList(new String[] { "Helper1337", "DarkCat" }));
		getCfgFile().set("FakePlayers.Helper1337.Chat", "CHATPREFIX/CHATSUFFIX");
		getCfgFile().set("FakePlayers.Helper1337.Tab", "TABPREFIX/TABSUFFIX");
		getCfgFile().set("FakePlayers.Helper1337.Ping", 100);

		getCfgFile().set("FakePlayers.DarkCat.Chat", "§7[CAT]/none");
		getCfgFile().set("FakePlayers.DarkCat.Tab", "§7[CAT]/none");
		getCfgFile().set("FakePlayers.DarkCat.Ping", "100/500");
		saveCfgFile();
	}

	public List<FakePlayer> getEnabledFakePlayers() {
		List<FakePlayer> fake_players = new ArrayList<FakePlayer>();
		for (String player : getCfgFile().getStringList("EnabledFakePlayers")) {
			try {
				String[] tab = getStringValue("FakePlayers." + player + ".Tab").split("/");
				String[] chat = getStringValue("FakePlayers." + player + ".Chat").split("/");
				String ping = getCfgFile().getString("FakePlayers." + player + ".Ping");
				Integer int_ping = 0;
				if (!getCfgFile().isInt("FakePlayers." + player + ".Ping")) {
					if (getCfgFile().getString("FakePlayers." + player + ".Ping").contains("/")) {
						String[] sping = ping.split("/");
						int_ping = getRandom(Integer.parseInt(sping[0]), Integer.parseInt(sping[1]));
					}
				} else
					int_ping = Integer.parseInt(ping);
				FakePlayer p = new FakePlayer(tab[0], player, tab[2], chat[2], tab[1], int_ping);
				p.setChatPrefix(chat[0].equals("none") ? "" : chat[0]);
				p.setChatSuffix(chat[1].equals("none") ? "" : chat[1]);
				fake_players.add(p);
			} catch (Exception e) {
				Bukkit.getConsoleSender().sendMessage("§a[§eOFT§f] -> §cError in creating FakePlayer[" + player
						+ "]! \nError:" + e.getLocalizedMessage());
				continue;
			}
		}
		return fake_players;
	}

	public Integer getPeriod(String dialog_id) {
		if (getCfgFile().isInt("Dialogs." + dialog_id + ".Period"))
			return getIntValue("Dialogs." + dialog_id + ".Period");
		else {
			String[] sp = getStringValue("Dialogs." + dialog_id + ".Period").split("/");
			return getRandom(Integer.parseInt(sp[0]), Integer.parseInt(sp[0]));
		}
	}

	public String getStringValue(String path) {
		return getCfgFile().getString(path);
	}

	public String getTimeSettings(String path) {
		return getStringValue("TimeSettings." + path);
	}

	public Integer getRandomTime(String type) {
		String[] s = getStringValue(type + "Settings.Delay").split("/");
		return getRandom(Integer.parseInt(s[0]), Integer.parseInt(s[1]));
	}

	public Integer getRandom(Integer p1, Integer p2) {
		return p1 + (int) (Math.random() * ((p2 - p1 + 1)));
	}

	public Integer getIntValue(String path) {
		return getCfgFile().getInt(path);
	}

	public Boolean isSet(String path) {
		return getCfgFile().isSet(path);
	}

	public List<String> getEnabledTimeParts() {
		return getListValue("EnabledTimeParts");
	}

	public List<String> getListValue(String path) {
		return getCfgFile().getStringList(path);

	}
}
