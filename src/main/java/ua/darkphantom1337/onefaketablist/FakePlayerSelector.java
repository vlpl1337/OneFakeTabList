package ua.darkphantom1337.onefaketablist;

import java.util.Collection;
import java.util.Collections;

public interface FakePlayerSelector {

    Collection<FakePlayer> accept();

    void addPlayer(FakePlayer fakePlayer);

    void addAllPlayer(Collection<FakePlayer> fakePlayers);

    boolean hasNext();

}
