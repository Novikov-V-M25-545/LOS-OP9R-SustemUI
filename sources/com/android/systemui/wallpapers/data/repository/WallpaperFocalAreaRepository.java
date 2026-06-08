package com.android.systemui.wallpapers.data.repository;

import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WallpaperFocalAreaRepository {
    public final StateFlowImpl mediaPlayerBottom;
    public final StateFlowImpl notificationDefaultTop;
    public final StateFlowImpl notificationStackAbsoluteBottom;
    public final StateFlowImpl shortcutAbsoluteTop;
    public final StateFlowImpl smallClockViewBottom;
    public final StateFlowImpl smartspaceCardBottom;

    public WallpaperFocalAreaRepository() {
        Float fValueOf = Float.valueOf(-1.0f);
        this.shortcutAbsoluteTop = StateFlowKt.MutableStateFlow(fValueOf);
        this.notificationStackAbsoluteBottom = StateFlowKt.MutableStateFlow(fValueOf);
        this.notificationDefaultTop = StateFlowKt.MutableStateFlow(fValueOf);
        this.smartspaceCardBottom = StateFlowKt.MutableStateFlow(fValueOf);
        this.smallClockViewBottom = StateFlowKt.MutableStateFlow(fValueOf);
        this.mediaPlayerBottom = StateFlowKt.MutableStateFlow(fValueOf);
    }
}
