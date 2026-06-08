package com.android.systemui.volume.domain.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumePanelRoute {
    public static final /* synthetic */ VolumePanelRoute[] $VALUES;
    public static final VolumePanelRoute COMPOSE_VOLUME_PANEL = null;

    static {
        VolumePanelRoute[] volumePanelRouteArr = {new VolumePanelRoute("COMPOSE_VOLUME_PANEL", 0), new VolumePanelRoute("SETTINGS_VOLUME_PANEL", 1), new VolumePanelRoute("SYSTEM_UI_VOLUME_PANEL", 2)};
        $VALUES = volumePanelRouteArr;
        EnumEntriesKt.enumEntries(volumePanelRouteArr);
    }

    public static VolumePanelRoute valueOf(String str) {
        return (VolumePanelRoute) Enum.valueOf(VolumePanelRoute.class, str);
    }

    public static VolumePanelRoute[] values() {
        return (VolumePanelRoute[]) $VALUES.clone();
    }
}
