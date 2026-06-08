package com.android.systemui.keyguard.data.repository;

import android.app.WallpaperColors;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.IBinder;
import android.view.ContextThemeWrapper;
import android.view.Display;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import com.android.systemui.shared.clocks.ClockRegistry;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPreviewRepository {
    public final ClockRegistry clockRegistry;
    public final Display display;
    public final int displayId;
    public final IBinder hostToken;
    public final Flow previewClock;
    public final Context previewContext;
    public final Bundle request;
    public final StateFlowImpl requestedClockSize;
    public final boolean shouldHideClock;
    public final boolean shouldHighlightSelectedAffordance;
    public final int targetHeight;
    public final int targetWidth;
    public final WallpaperColors wallpaperColors;

    public KeyguardPreviewRepository(Context context, KeyguardClockRepositoryImpl keyguardClockRepositoryImpl, ClockRegistry clockRegistry, DisplayManager displayManager, Bundle bundle) {
        ClockSettings clockSettings;
        Flow flow;
        this.clockRegistry = clockRegistry;
        this.request = bundle;
        this.hostToken = bundle.getBinder("host_token");
        this.targetWidth = bundle.getInt("width");
        this.targetHeight = bundle.getInt("height");
        this.shouldHighlightSelectedAffordance = bundle.getBoolean("highlight_quick_affordances", false);
        int i = bundle.getInt("display_id", 0);
        this.displayId = i;
        Display display = displayManager.getDisplay(i);
        this.display = display;
        this.previewContext = display != null ? new ContextThemeWrapper(context.createDisplayContext(display), context.getTheme()) : context;
        this.shouldHideClock = bundle.getBoolean("hide_clock", false);
        this.wallpaperColors = (WallpaperColors) bundle.getParcelable("wallpaper_colors");
        this.requestedClockSize = StateFlowKt.MutableStateFlow(null);
        String string = bundle.getString("clock_id");
        if (string == null) {
            clockSettings = null;
        } else {
            KeyguardPreviewRepository$$ExternalSyntheticLambda0 keyguardPreviewRepository$$ExternalSyntheticLambda0 = new KeyguardPreviewRepository$$ExternalSyntheticLambda0();
            keyguardPreviewRepository$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            clockSettings = new ClockSettings(string, null, new ClockAxisStyle(keyguardPreviewRepository$$ExternalSyntheticLambda0), 2, null);
        }
        if (clockSettings != null) {
            flow = FlowKt.flow(new KeyguardPreviewRepository$previewClock$1$1(this, clockSettings, null));
        } else {
            KeyguardClockRepositoryImpl$special$$inlined$mapNotNull$1 keyguardClockRepositoryImpl$special$$inlined$mapNotNull$1 = keyguardClockRepositoryImpl.currentClockId;
            KeyguardPreviewRepository$special$$inlined$map$1 keyguardPreviewRepository$special$$inlined$map$1 = new KeyguardPreviewRepository$special$$inlined$map$1();
            keyguardPreviewRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = keyguardClockRepositoryImpl$special$$inlined$mapNotNull$1;
            keyguardPreviewRepository$special$$inlined$map$1.this$0 = this;
            VarHandle.storeStoreFence();
            flow = keyguardPreviewRepository$special$$inlined$map$1;
        }
        this.previewClock = flow;
    }
}
