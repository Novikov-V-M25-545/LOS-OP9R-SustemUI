package com.android.systemui.shared.clocks;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.view.LayoutInflater;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.systemui.animation.FontCacheImpl;
import com.android.systemui.customization.clocks.ClockContext;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.customization.clocks.TimeKeeperImpl;
import com.android.systemui.customization.clocks.TypefaceCache;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.keyguard.ui.clocks.AxisPresetConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListeners;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFontAxis;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMessageBuffers;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMetadata;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPickerConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import com.android.systemui.shared.clocks.FlexClockController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultClockProvider implements ClockProvider {
    public static final Lazy FLEX_TYPEFACE$delegate = LazyKt__LazyJVMKt.lazy(new DefaultClockProvider$$ExternalSyntheticLambda0(0));
    public LayoutInflater layoutInflater;
    public ClockMessageBuffers messageBuffers;
    public Resources resources;
    public DefaultClockProvider$$ExternalSyntheticLambda0 timeKeeperFactory;
    public Vibrator vibrator;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public final ClockController createClock(Context context, ClockSettings clockSettings) {
        List clocks = getClocks();
        if (!clocks.isEmpty()) {
            Iterator it = clocks.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((ClockMetadata) it.next()).getClockId(), clockSettings.getClockId())) {
                    ClockMessageBuffers clockMessageBuffers = this.messageBuffers;
                    if (clockMessageBuffers == null) {
                        clockMessageBuffers = new ClockMessageBuffers(ClockLogger.DEFAULT_MESSAGE_BUFFER);
                    }
                    ClockFontAxis.Companion companion = ClockFontAxis.Companion;
                    List list = FlexClockController.FONT_AXES;
                    ClockSettings clockSettingsCopy$default = ClockSettings.copy$default(clockSettings, null, null, new ClockAxisStyle(companion.merge(FlexClockController.Companion.getDefaultAxes(clockSettings), clockSettings.getAxes())), 3, null);
                    MessageBuffer infraMessageBuffer = clockMessageBuffers.getInfraMessageBuffer();
                    DefaultClockProvider$$ExternalSyntheticLambda2 defaultClockProvider$$ExternalSyntheticLambda2 = new DefaultClockProvider$$ExternalSyntheticLambda2();
                    TypefaceCache typefaceCache = new TypefaceCache();
                    typefaceCache.typefaceFactory = defaultClockProvider$$ExternalSyntheticLambda2;
                    String simpleName = Reflection.getOrCreateKotlinClass(TypefaceCache.class).getSimpleName();
                    simpleName.getClass();
                    typefaceCache.logger = new Logger(infraMessageBuffer, simpleName);
                    typefaceCache.cache = new LinkedHashMap();
                    typefaceCache.queue = new ReferenceQueue();
                    typefaceCache.fontCache = new FontCacheImpl();
                    VarHandle.storeStoreFence();
                    ClockContext clockContext = new ClockContext(context, this.resources, clockSettingsCopy$default, typefaceCache, clockMessageBuffers.getInfraMessageBuffer(), this.vibrator, (TimeKeeperImpl) this.timeKeeperFactory.invoke());
                    FlexClockController flexClockController = new FlexClockController();
                    flexClockController.clockCtx = clockContext;
                    flexClockController.smallClock = new FlexClockFaceController(ClockContext.copy$default(clockContext, clockMessageBuffers.getSmallClockMessageBuffer()), false);
                    flexClockController.largeClock = new FlexClockFaceController(ClockContext.copy$default(clockContext, clockMessageBuffers.getLargeClockMessageBuffer()), true);
                    FlexClockController$$ExternalSyntheticLambda0 flexClockController$$ExternalSyntheticLambda0 = new FlexClockController$$ExternalSyntheticLambda0();
                    flexClockController$$ExternalSyntheticLambda0.f$0 = flexClockController;
                    VarHandle.storeStoreFence();
                    flexClockController.config$delegate = LazyKt__LazyJVMKt.lazy(flexClockController$$ExternalSyntheticLambda0);
                    FlexClockController$events$1 flexClockController$events$1 = new FlexClockController$events$1();
                    flexClockController$events$1.this$0 = flexClockController;
                    VarHandle.storeStoreFence();
                    flexClockController.events = flexClockController$events$1;
                    flexClockController.eventListeners = new ClockEventListeners();
                    VarHandle.storeStoreFence();
                    return flexClockController;
                }
            }
        }
        throw new IllegalArgumentException(AbstractResolvableFuture$$ExternalSyntheticOutline0.m(clockSettings.getClockId(), " is unsupported by ", DefaultClockProviderKt.TAG));
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public final ClockPickerConfig getClockPickerConfig(ClockSettings clockSettings) {
        List clocks = getClocks();
        if (!clocks.isEmpty()) {
            Iterator it = clocks.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((ClockMetadata) it.next()).getClockId(), clockSettings.getClockId())) {
                    ClockFontAxis.Companion companion = ClockFontAxis.Companion;
                    List list = FlexClockController.FONT_AXES;
                    List listMerge = companion.merge(FlexClockController.Companion.getDefaultAxes(clockSettings), clockSettings.getAxes());
                    String clockId = clockSettings.getClockId();
                    if (clockId == null) {
                        clockId = "DEFAULT";
                    }
                    String str = clockId;
                    String string = this.resources.getString(R.string.clock_default_name);
                    String string2 = this.resources.getString(R.string.clock_default_description);
                    Drawable drawable = this.resources.getDrawable(R.drawable.clock_default_thumbnail, null);
                    AxisPresetConfig axisPresetConfig = new AxisPresetConfig(Arrays.asList(FlexClockController.Companion.buildPresetGroup(this.resources, true), FlexClockController.Companion.buildPresetGroup(this.resources, false)), null, 2, null);
                    return new ClockPickerConfig(str, string, string2, drawable, true, listMerge, AxisPresetConfig.copy$default(axisPresetConfig, null, axisPresetConfig.findStyle(new ClockAxisStyle(listMerge)), 1, null));
                }
            }
        }
        throw new IllegalArgumentException(AbstractResolvableFuture$$ExternalSyntheticOutline0.m(clockSettings.getClockId(), " is unsupported by ", DefaultClockProviderKt.TAG));
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public final List getClocks() {
        return CollectionsKt.plus(Collections.singletonList(new ClockMetadata("DEFAULT", false, null, 6, null)), new ClockMetadata("DIGITAL_CLOCK_FLEX", true, "DEFAULT"));
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public final void initialize(ClockMessageBuffers clockMessageBuffers) {
        this.messageBuffers = clockMessageBuffers;
    }
}
