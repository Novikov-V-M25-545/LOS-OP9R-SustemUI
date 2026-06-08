package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import com.android.keyguard.ClockEventController;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.ui.view.layout.sections.AodBurnInLayer;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPreviewConfig;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.ui.SystemBarUtilsProxyImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardClockViewModel {
    public static final List DEFAULT_BREAKING_PAIRS;
    public static final List METRO_CLOCK_BREAKING_PAIRS;
    public static final List NUMBER_OVERLAP_BREAKING_PAIRS;
    public AodBurnInLayer burnInLayer;
    public final ClockEventController clockEventController;
    public final ReadonlyStateFlow clockShouldBeCentered;
    public final ReadonlyStateFlow clockSize;
    public final Context context;
    public final ReadonlyStateFlow currentClock;
    public final ReadonlyStateFlow hasAodIcons;
    public final ReadonlyStateFlow hasCustomWeatherDataDisplay;
    public final ReadonlyStateFlow isLargeClockVisible;
    public final LogBuffer largeClockLogBuffer;
    public final ChannelFlowTransformLatest largeClockTextSize;
    public final Resources resources;
    public final ShadeModeInteractorImpl shadeModeInteractor;
    public final ReadonlyStateFlow shouldDateWeatherBeBelowLargeClock;
    public final ReadonlyStateFlow shouldDateWeatherBeBelowSmallClock;
    public final LogBuffer smallClockLogBuffer;
    public final SystemBarUtilsProxyImpl systemBarUtils;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClockLayout {
        public static final /* synthetic */ ClockLayout[] $VALUES;
        public static final ClockLayout LARGE_CLOCK;
        public static final ClockLayout SMALL_CLOCK;
        public static final ClockLayout SPLIT_SHADE_LARGE_CLOCK;
        public static final ClockLayout SPLIT_SHADE_SMALL_CLOCK;
        public static final ClockLayout SPLIT_SHADE_WEATHER_LARGE_CLOCK;
        public static final ClockLayout WEATHER_LARGE_CLOCK;

        static {
            ClockLayout clockLayout = new ClockLayout("LARGE_CLOCK", 0);
            LARGE_CLOCK = clockLayout;
            ClockLayout clockLayout2 = new ClockLayout("SMALL_CLOCK", 1);
            SMALL_CLOCK = clockLayout2;
            ClockLayout clockLayout3 = new ClockLayout("SPLIT_SHADE_LARGE_CLOCK", 2);
            SPLIT_SHADE_LARGE_CLOCK = clockLayout3;
            ClockLayout clockLayout4 = new ClockLayout("SPLIT_SHADE_SMALL_CLOCK", 3);
            SPLIT_SHADE_SMALL_CLOCK = clockLayout4;
            ClockLayout clockLayout5 = new ClockLayout("WEATHER_LARGE_CLOCK", 4);
            WEATHER_LARGE_CLOCK = clockLayout5;
            ClockLayout clockLayout6 = new ClockLayout("SPLIT_SHADE_WEATHER_LARGE_CLOCK", 5);
            SPLIT_SHADE_WEATHER_LARGE_CLOCK = clockLayout6;
            ClockLayout[] clockLayoutArr = {clockLayout, clockLayout2, clockLayout3, clockLayout4, clockLayout5, clockLayout6};
            $VALUES = clockLayoutArr;
            EnumEntriesKt.enumEntries(clockLayoutArr);
        }

        public static ClockLayout valueOf(String str) {
            return (ClockLayout) Enum.valueOf(ClockLayout.class, str);
        }

        public static ClockLayout[] values() {
            return (ClockLayout[]) $VALUES.clone();
        }
    }

    static {
        Float fValueOf = Float.valueOf(0.85f);
        Pair pair = new Pair(fValueOf, 320);
        Float fValueOf2 = Float.valueOf(1.0f);
        Pair pair2 = new Pair(fValueOf2, 346);
        Float fValueOf3 = Float.valueOf(1.15f);
        Pair pair3 = new Pair(fValueOf3, 346);
        Float fValueOf4 = Float.valueOf(1.5f);
        DEFAULT_BREAKING_PAIRS = Arrays.asList(pair, pair2, pair3, new Pair(fValueOf4, 376), new Pair(Float.valueOf(1.8f), 411));
        Pair pair4 = new Pair(fValueOf, 376);
        Pair pair5 = new Pair(fValueOf2, 376);
        Pair pair6 = new Pair(fValueOf3, 411);
        Float fValueOf5 = Float.valueOf(1.3f);
        NUMBER_OVERLAP_BREAKING_PAIRS = Arrays.asList(pair4, pair5, pair6, new Pair(fValueOf5, 411), new Pair(fValueOf4, 411));
        METRO_CLOCK_BREAKING_PAIRS = Arrays.asList(new Pair(fValueOf, 376), new Pair(fValueOf2, 376), new Pair(fValueOf3, 376), new Pair(fValueOf5, 376));
    }

    public KeyguardClockViewModel(Context context, KeyguardClockInteractor keyguardClockInteractor, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, ShadeModeInteractorImpl shadeModeInteractorImpl, SystemBarUtilsProxyImpl systemBarUtilsProxyImpl, ConfigurationInteractor configurationInteractor, Resources resources, LogBuffer logBuffer, LogBuffer logBuffer2) {
        ClockFaceController largeClock;
        ClockFaceConfig config;
        this.context = context;
        this.shadeModeInteractor = shadeModeInteractorImpl;
        this.systemBarUtils = systemBarUtilsProxyImpl;
        this.resources = resources;
        this.smallClockLogBuffer = logBuffer;
        this.largeClockLogBuffer = logBuffer2;
        ReadonlyStateFlow readonlyStateFlow = keyguardClockInteractor.clockSize;
        this.clockSize = readonlyStateFlow;
        boolean hasCustomWeatherDataDisplay = false;
        hasCustomWeatherDataDisplay = false;
        hasCustomWeatherDataDisplay = false;
        KeyguardClockViewModel$special$$inlined$map$1 keyguardClockViewModel$special$$inlined$map$1 = new KeyguardClockViewModel$special$$inlined$map$1(hasCustomWeatherDataDisplay ? 1 : 0);
        keyguardClockViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        Boolean bool = Boolean.TRUE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(keyguardClockViewModel$special$$inlined$map$1, coroutineScope, startedEagerly, bool);
        this.isLargeClockVisible = readonlyStateFlowStateIn;
        this.clockEventController = keyguardClockInteractor.clockEventController;
        ReadonlyStateFlow readonlyStateFlow2 = keyguardClockInteractor.currentClock;
        this.currentClock = readonlyStateFlow2;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(readonlyStateFlowStateIn, readonlyStateFlow2, new KeyguardClockViewModel$hasCustomWeatherDataDisplay$1(3, null));
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        ClockController clockController = (ClockController) readonlyStateFlow2.$$delegate_0.getValue();
        if (clockController != null && (largeClock = clockController.getLargeClock()) != null && (config = largeClock.getConfig()) != null) {
            hasCustomWeatherDataDisplay = config.getHasCustomWeatherDataDisplay();
        }
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, coroutineScope, startedWhileSubscribedWhileSubscribed, Boolean.valueOf(hasCustomWeatherDataDisplay));
        this.hasCustomWeatherDataDisplay = readonlyStateFlowStateIn2;
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(keyguardClockInteractor.clockShouldBeCentered, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.clockShouldBeCentered = readonlyStateFlowStateIn3;
        Flow flow = notificationIconContainerAlwaysOnDisplayViewModel.icons;
        KeyguardClockViewModel$special$$inlined$map$1 keyguardClockViewModel$special$$inlined$map$12 = new KeyguardClockViewModel$special$$inlined$map$1(1);
        keyguardClockViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed2 = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool2 = Boolean.FALSE;
        this.hasAodIcons = FlowKt.stateIn(keyguardClockViewModel$special$$inlined$map$12, coroutineScope, startedWhileSubscribedWhileSubscribed2, bool2);
        FlowKt.stateIn(FlowKt.combine(readonlyStateFlowStateIn, readonlyStateFlowStateIn3, shadeModeInteractorImpl.isFullWidthShade, readonlyStateFlow2, new KeyguardClockViewModel$currentClockLayout$1(5, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ClockLayout.SMALL_CLOCK);
        FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlow2, readonlyStateFlowStateIn, new KeyguardClockViewModel$hasCustomPositionUpdatedAnimation$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool2);
        ConfigurationInteractorImpl configurationInteractorImpl = (ConfigurationInteractorImpl) configurationInteractor;
        FlowKt.flowCombine(configurationInteractorImpl.onAnyConfigurationChange, shadeModeInteractorImpl.isFullWidthShade, new KeyguardClockViewModel$smallClockTopMargin$1(this, null));
        int i = R$dimen.large_clock_text_size;
        Flow flow2 = configurationInteractorImpl.configurationValues;
        this.largeClockTextSize = configurationInteractorImpl.dimensionPixelSize(i);
        this.shouldDateWeatherBeBelowLargeClock = FlowKt.stateIn(FlowKt.combine(shadeModeInteractorImpl.isFullWidthShade, flow2, readonlyStateFlow2, new KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1(this, null)), coroutineScope2, startedEagerly, bool2);
        this.shouldDateWeatherBeBelowSmallClock = FlowKt.stateIn(FlowKt.combine(readonlyStateFlowStateIn2, shadeModeInteractorImpl.isFullWidthShade, flow2, readonlyStateFlow2, new KeyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1(keyguardClockInteractor, this, null)), coroutineScope2, startedEagerly, bool);
    }

    public static final boolean access$isFontAndDisplaySizeBreaking(KeyguardClockViewModel keyguardClockViewModel, ClockController clockController, int i, float f, boolean z) {
        ClockConfig config;
        keyguardClockViewModel.getClass();
        String id = (clockController == null || (config = clockController.getConfig()) == null) ? null : config.getId();
        List<Pair> list = Intrinsics.areEqual(id, "DIGITAL_CLOCK_NUMBEROVERLAP") ? NUMBER_OVERLAP_BREAKING_PAIRS : Intrinsics.areEqual(id, "DIGITAL_CLOCK_METRO") ? METRO_CLOCK_BREAKING_PAIRS : DEFAULT_BREAKING_PAIRS;
        if (!z) {
            i /= 2;
        }
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (Pair pair : list) {
            float fFloatValue = ((Number) pair.component1()).floatValue();
            int iIntValue = ((Number) pair.component2()).intValue();
            if (f >= fFloatValue && i <= iIntValue) {
                return true;
            }
        }
        return false;
    }

    public final int getSmallClockTopMargin() {
        return ClockPreviewConfig.getSmallClockTopPadding$default(new ClockPreviewConfig(((Boolean) this.shadeModeInteractor.isFullWidthShade.$$delegate_0.getValue()).booleanValue(), false, this.systemBarUtils.getStatusBarHeaderHeightKeyguard(null), this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_split_shade_top_margin), this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_clock_top_margin), this.context.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal), null, null, 192, null), 0, 1, null);
    }
}
