package com.android.systemui.plugins.keyguard.ui.clocks;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ClockProvider {
    ClockController createClock(Context context, ClockSettings clockSettings);

    ClockPickerConfig getClockPickerConfig(ClockSettings clockSettings);

    List getClocks();

    void initialize(ClockMessageBuffers clockMessageBuffers);
}
