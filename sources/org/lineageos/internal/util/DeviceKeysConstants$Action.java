package org.lineageos.internal.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceKeysConstants$Action {
    public static final /* synthetic */ DeviceKeysConstants$Action[] $VALUES;
    public static final DeviceKeysConstants$Action NOTHING;

    static {
        DeviceKeysConstants$Action deviceKeysConstants$Action = new DeviceKeysConstants$Action("NOTHING", 0);
        NOTHING = deviceKeysConstants$Action;
        $VALUES = new DeviceKeysConstants$Action[]{deviceKeysConstants$Action, new DeviceKeysConstants$Action("MENU", 1), new DeviceKeysConstants$Action("APP_SWITCH", 2), new DeviceKeysConstants$Action("SEARCH", 3), new DeviceKeysConstants$Action("VOICE_SEARCH", 4), new DeviceKeysConstants$Action("IN_APP_SEARCH", 5), new DeviceKeysConstants$Action("LAUNCH_CAMERA", 6), new DeviceKeysConstants$Action("SLEEP", 7), new DeviceKeysConstants$Action("LAST_APP", 8), new DeviceKeysConstants$Action("SPLIT_SCREEN", 9), new DeviceKeysConstants$Action("KILL_APP", 10), new DeviceKeysConstants$Action("PLAY_PAUSE_MUSIC", 11), new DeviceKeysConstants$Action("SCREENSHOT", 12), new DeviceKeysConstants$Action("PARTIAL_SCREENSHOT", 13)};
    }

    public static DeviceKeysConstants$Action valueOf(String str) {
        return (DeviceKeysConstants$Action) Enum.valueOf(DeviceKeysConstants$Action.class, str);
    }

    public static DeviceKeysConstants$Action[] values() {
        return (DeviceKeysConstants$Action[]) $VALUES.clone();
    }
}
