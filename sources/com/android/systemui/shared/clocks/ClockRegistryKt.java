package com.android.systemui.shared.clocks;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockMetadata;
import java.util.Collections;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ClockRegistryKt {
    public static final Map KNOWN_PLUGINS = MapsKt.mapOf(new Pair("com.android.systemui.clocks.bignum", Collections.singletonList(new ClockMetadata("ANALOG_CLOCK_BIGNUM", false, null, 6, null))), new Pair("com.android.systemui.clocks.calligraphy", Collections.singletonList(new ClockMetadata("DIGITAL_CLOCK_CALLIGRAPHY", false, null, 6, null))), new Pair("com.android.systemui.clocks.flex", Collections.singletonList(new ClockMetadata("DIGITAL_CLOCK_FLEX", false, null, 6, null))), new Pair("com.android.systemui.clocks.growth", Collections.singletonList(new ClockMetadata("DIGITAL_CLOCK_GROWTH", false, null, 6, null))), new Pair("com.android.systemui.clocks.handwritten", Collections.singletonList(new ClockMetadata("DIGITAL_CLOCK_HANDWRITTEN", false, null, 6, null))), new Pair("com.android.systemui.clocks.inflate", Collections.singletonList(new ClockMetadata("DIGITAL_CLOCK_INFLATE", false, null, 6, null))), new Pair("com.android.systemui.clocks.metro", Collections.singletonList(new ClockMetadata("DIGITAL_CLOCK_METRO", false, null, 6, null))), new Pair("com.android.systemui.clocks.numoverlap", Collections.singletonList(new ClockMetadata("DIGITAL_CLOCK_NUMBEROVERLAP", false, null, 6, null))), new Pair("com.android.systemui.clocks.weather", Collections.singletonList(new ClockMetadata("DIGITAL_CLOCK_WEATHER", false, null, 6, null))));
    public static final String TRACE_CLOCK_CHANGE = "LOCKSCREEN_CLOCK_CHANGE";
    public static final String TRACE_STYLE_CHANGE = "LOCKSCREEN_CLOCK_STYLE_CHANGE";
}
