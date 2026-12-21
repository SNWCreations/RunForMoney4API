package snw.mods.rfm.api.server.game.option;

import snw.mods.rfm.api.server.game.win.WinBehavior;
import snw.mods.rfm.api.util.Position;

import java.util.Optional;

public interface IServerGameOptions {
    double getTickSpeedMultiplier();

    WinBehavior getWinBehavior();

    int getOutAutoApproveInterval();

    Optional<Position> getPositionOfRoomForEliminated();

    double getRadiusOfSkippingTeleportationToEliminatedRoom();
}
