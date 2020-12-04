package ua.darkphantom1337.onefaketablist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.print.attribute.HashAttributeSet;

import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

public class Dialog {

	private Integer period = 0;
	private String msg = "none";
	@SuppressWarnings("unused")
	private Integer mcount = 0;
	private String answers = "none";
	private Integer answercount = 0;
	private String currentanswer = "none";
	private Integer answ_num = 0;
	private String dialog_id = "none";
	private Dialog predicate = null;
	private Main plugin;
	private Boolean isEnd = false;
	private Boolean isMain = false;
	private Boolean isSend = false;
	private Boolean isOtlStart = false;

	private List<FakePlayer> answered = new ArrayList<FakePlayer>();
	private List<Dialog> childrens = new ArrayList<Dialog>();
	private BukkitRunnable task = null;
	private FakePlayer tolko_ne_on = null;

	public Dialog(String dialog_id, Main plugin, Boolean start) {
		init(dialog_id, plugin);
		this.isMain = true;
		if (start)
			this.startDialog();
		else {
			setEnd(true);
		}
	}

	public void init(String dialog_id, Main plugin) {
		this.dialog_id = dialog_id;
		this.plugin = plugin;
		this.period = plugin.cfg.getPeriod(dialog_id);
		String mssg = Main.color(plugin.cfg.getStringValue("Dialogs." + dialog_id + ".Msg"));
		Integer count = mssg.split("/").length, rand = plugin.cfg.getRandom(0, count - 1);
		this.msg = mssg.split("/")[rand];
		this.mcount = plugin.cfg.getIntValue("Dialogs." + dialog_id + ".MemberCount");
		this.answers = plugin.cfg.getStringValue("Dialogs." + dialog_id + ".Answers");
		this.answercount = answers.contains(",") ? answers.split(",").length : answers.equals("none") ? 0 : 1;
		this.currentanswer = answercount != 0 ? answers.split(",")[0] : "none";
	}

	public Dialog(String dialog_id, Main plugin, Dialog predicate, FakePlayer p1) {
		init(dialog_id, plugin);
		this.predicate = predicate;
		this.tolko_ne_on = p1;
		this.startDialog();
	}

	public Dialog(String dialog_id, Main plugin, Boolean start, Boolean isdelaystart) {
		init(dialog_id, plugin);
		this.isMain = true;
		if (start)
			this.startDialog();
		else {
			setEnd(true);
		}
		isOtlStart = isdelaystart;
	}

	private Dialog get() {
		return this;
	}

	public void startDialog() {
		task = new BukkitRunnable() {

			@Override
			public void run() {
				if (predicate != null) {
					predicate.setEnd(false);
				}
				if (isEnd()) {
					this.cancel();
				}
				FakePlayer p = plugin.getOnlineFakePlayers()
						.get(plugin.cfg.getRandom(0, plugin.getOnlineFakePlayers().size() - 1));
				if (isSend == false) {
					if (answered.contains(p))
						p = plugin.getOnlineFakePlayers()
								.get(plugin.cfg.getRandom(0, plugin.getOnlineFakePlayers().size() - 1));
					if (tolko_ne_on != null) {
						try {
							int i = 0;
							while (tolko_ne_on.getRealName().equals(p.getRealName()) == true || i >= 30) {
								if (i >= 30)
									break;
								p = plugin.getOnlineFakePlayers()
										.get(plugin.cfg.getRandom(0, plugin.getOnlineFakePlayers().size() - 1));
								i++;
							}
							if (i >= 15)
								p = tolko_ne_on;
						} catch (Exception e) {
							e.printStackTrace();
							p = tolko_ne_on;
						}
					}
					Bukkit.broadcastMessage(plugin.cfg.getStringValue("ChatMessageFormat")
							.replaceAll("%prefix%", p.getChatPrefix()).replaceAll("%name%", p.getRealName())
							.replaceAll("%suffix%", p.getChatSuffix()).replaceAll("%msg%", msg));
					answered.add(p);
					isSend = true;
					if (answers.equals("none"))
						setEnd(true);
				}
				if (!currentanswer.equals("none")) {
					childrens.add(new Dialog(currentanswer, plugin, get(), p));
					answ_num = answ_num + 1;
					currentanswer = answ_num + 1 < answercount ? answers.split(",")[answ_num] : "none";
				} else {
					if (isMain == false)
						isEnd = true;
					else {
						Boolean is_all_end = false;
						for (Dialog d : childrens) {
							if (d.currentanswer.equals("none"))
								is_all_end = true;
							else {
								is_all_end = false;
								break;
							}
						}
						if (is_all_end) {
							setEnd(true);
							this.cancel();
						}
					}
					if (predicate != null) {
						predicate.handleEnd();
					}
					if (isMain == false)
						this.cancel();
				}
				if (isEnd()) {
					this.cancel();
				}
			}
		};
		task.runTaskTimer(plugin, 20 * period, 20 * period);
	}

	public Boolean isEnd() {
		return this.isEnd;
	}

	public Boolean isOtlStart() {
		return this.isOtlStart;
	}

	public void setEnd(Boolean value) {
		this.isEnd = value;
	}

	public void handleEnd() {
		Boolean is_all_end = false;
		for (Dialog d : childrens) {
			if (d.isEnd())
				is_all_end = true;
			else {
				is_all_end = false;
				break;
			}
		}
		if (is_all_end) {
			this.setEnd(true);
			this.task.cancel();
			childrens.clear();
		}
	}

}
