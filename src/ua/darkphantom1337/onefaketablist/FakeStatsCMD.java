package ua.darkphantom1337.onefaketablist;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FakeStatsCMD implements CommandExecutor {

	private Main plugin;

	public FakeStatsCMD(Main plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command arg1, String arg2, String[] args) {
		if (sender instanceof Player && sender.hasPermission("fakestats.allow")) {
			if (args.length == 0) {
				sender.sendMessage("§a[§eOFT§a]§f -> §aСтатистика:\n§aОнлайн фейк-игроков: §e"
						+ plugin.getOnlineFakePlayers().size() + "\n§aСекунд до следующего входа: §e"
						+ plugin.getSecondsToNextAdd() + "\n§aСекунд до следующего выхода: §e"
						+ plugin.getSecondsToNextRemove() + "\n§aМакс. фейк-игроков: §e" + plugin.getMaxFakePlayer()
						+ "\n§aМин. фейк-игроков: §e" + plugin.getMinFakePlayer()
						+ "\n§aЗа раз выходит фейк-игроков: §e" + plugin.getQuitAmount()
						+ "\n§aЗа раз входит фейк-игроков: §e" + plugin.getJoinAmount());
				return false;
			}
			if (args.length == 1) {
				String s = "";
				int k = 1;
				for (FakePlayer p : plugin.getOnlineFakePlayers()) {
					int minutes = 0, sec = p.getPlayedTime();
					String pltime ="";
					if (sec >=60) {
						minutes = (int) sec/60;
						pltime = minutes + " м. " + (double)sec%60 + "с.";
					} else 
						pltime = (double)sec + "с.";
					s += "§f" + k + ". §e" + p.getRealName() + " §fP: §e" + p.getPing() + " §fT: §e" + pltime+ "\n";
					k++;
				}
				sender.sendMessage("§a[§eOFT§a]§f -> §aСтатистика:\n§aОнлайн фейк-игроков: §e"
						+ plugin.getOnlineFakePlayers().size() + "\n" + s);
			}
		}
		return false;

	}

}
