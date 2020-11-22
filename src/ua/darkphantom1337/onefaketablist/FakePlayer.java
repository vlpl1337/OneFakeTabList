/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.onefaketablist;

import java.util.Objects;
import java.util.UUID;

public class FakePlayer {

	private String prefix;
	private String chatprefix;
	private String name;
	private String suffix;
	private String chatsuffix;
	private UUID uuid;
	private Boolean isOnline;
	private Integer playedTime;
	private Integer ping;

	public FakePlayer(String prefix, String name, String suffix, Integer ping) {
		this.prefix = Main.color(prefix);
		this.name = Main.color(name);
		this.suffix = Main.color(suffix);
		this.uuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes());
		this.isOnline = false;
		this.playedTime = 0;
		this.ping = ping;
	}

	public String getPrefix() {
		return prefix;
	}

	public String getChatPrefix() {
		return chatprefix;
	}

	public String getName() {
		return name;
	}

	public UUID getUUID() {
		return uuid;
	}

	public String getSuffix() {
		return suffix;
	}

	public String getChatSuffix() {
		return chatsuffix;
	}

	public Boolean isOnline() {
		return isOnline;
	}

	public FakePlayer setOnline(Boolean value) {
		isOnline = value;
		return this;
	}
	
	public FakePlayer setChatPrefix(String value) {
		chatprefix = value;
		return this;
	}
	
	public FakePlayer setChatSuffix(String value) {
		chatsuffix = value;
		return this;
	}

	public Integer getPlayedTime() {
		return playedTime;
	}

	public FakePlayer setPlayerTime(Integer value) {
		this.playedTime = value;
		return this;
	}

	public Integer getPing() {
		return ping;
	}

	public FakePlayer setPing(Integer value) {
		this.ping = value;
		return this;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		FakePlayer that = (FakePlayer) o;
		return Objects.equals(getName(), that.getName());
	}

	@Override
	public int hashCode() {
		return Objects.hash(getName());
	}

	@Override
	public String toString() {
		return "FakePlayer{" + "prefix='" + prefix + '\'' + ", name='" + name + '\'' + ", suffix='" + suffix + '\''
				+ '}';
	}
}
