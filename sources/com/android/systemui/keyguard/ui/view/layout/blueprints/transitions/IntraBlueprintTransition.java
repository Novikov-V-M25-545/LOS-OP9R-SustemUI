package com.android.systemui.keyguard.ui.view.layout.blueprints.transitions;

import android.transition.TransitionSet;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition;
import com.android.systemui.keyguard.ui.view.layout.sections.transitions.DefaultClockSteppingTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IntraBlueprintTransition extends TransitionSet {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Type {
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ClockSize;
        public static final Type DefaultClockStepping;
        public static final Type DefaultTransition;
        public static final Type Init;
        public static final Type NoTransition;
        public static final Type SmartspaceVisibility;
        private final boolean animateNotifChanges;
        private final int priority;

        static {
            Type type = new Type(0, 100, "ClockSize", true);
            ClockSize = type;
            Type type2 = new Type(1, 99, "ClockCenter", false);
            Type type3 = new Type(2, 98, "DefaultClockStepping", false);
            DefaultClockStepping = type3;
            Type type4 = new Type(3, 3, "SmartspaceVisibility", true);
            SmartspaceVisibility = type4;
            Type type5 = new Type(4, 2, "DefaultTransition", false);
            DefaultTransition = type5;
            Type type6 = new Type(5, 1, "NoTransition", false);
            NoTransition = type6;
            Type type7 = new Type(6, 0, "Init", false);
            Init = type7;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7};
            $VALUES = typeArr;
            EnumEntriesKt.enumEntries(typeArr);
        }

        public Type(int i, int i2, String str, boolean z) {
            this.priority = i2;
            this.animateNotifChanges = z;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final boolean getAnimateNotifChanges() {
            return this.animateNotifChanges;
        }

        public final int getPriority() {
            return this.priority;
        }
    }

    public IntraBlueprintTransition(Config config, KeyguardClockViewModel keyguardClockViewModel, LogBuffer logBuffer) {
        DefaultClockSteppingTransition defaultClockSteppingTransition;
        setOrdering(0);
        int iOrdinal = config.type.ordinal();
        if (iOrdinal == 2) {
            ClockController clockController = (ClockController) keyguardClockViewModel.currentClock.$$delegate_0.getValue();
            if (clockController != null) {
                defaultClockSteppingTransition = new DefaultClockSteppingTransition();
                defaultClockSteppingTransition.clock = clockController;
                defaultClockSteppingTransition.setInterpolator(Interpolators.LINEAR);
                defaultClockSteppingTransition.setDuration(1000L);
                defaultClockSteppingTransition.addTarget(clockController.getLargeClock().getView());
                defaultClockSteppingTransition.addTarget(R.id.date_smartspace_view_large);
                VarHandle.storeStoreFence();
            } else {
                defaultClockSteppingTransition = null;
            }
            addTransition(defaultClockSteppingTransition);
            return;
        }
        if (iOrdinal == 5 || iOrdinal == 6) {
            return;
        }
        ClockSizeTransition clockSizeTransition = new ClockSizeTransition();
        clockSizeTransition.setOrdering(0);
        if (config.type != Type.SmartspaceVisibility) {
            ClockSizeTransition.ClockFaceOutTransition clockFaceOutTransition = new ClockSizeTransition.ClockFaceOutTransition(keyguardClockViewModel, logBuffer);
            clockFaceOutTransition.isLargeClock = !((Boolean) keyguardClockViewModel.isLargeClockVisible.$$delegate_0.getValue()).booleanValue();
            clockFaceOutTransition.smallClockMoveScale = 0.13753878f;
            clockFaceOutTransition.setDuration(133L);
            clockFaceOutTransition.setInterpolator(ClockSizeTransition.ClockFaceOutTransition.CLOCK_OUT_INTERPOLATOR);
            clockFaceOutTransition.addTargets();
            VarHandle.storeStoreFence();
            clockSizeTransition.addTransition(clockFaceOutTransition);
            ClockSizeTransition.ClockFaceInTransition clockFaceInTransition = new ClockSizeTransition.ClockFaceInTransition(keyguardClockViewModel, logBuffer);
            clockFaceInTransition.isLargeClock = ((Boolean) keyguardClockViewModel.isLargeClockVisible.$$delegate_0.getValue()).booleanValue();
            clockFaceInTransition.smallClockMoveScale = 0.3576017f;
            clockFaceInTransition.setDuration(167L);
            clockFaceInTransition.setStartDelay(133L);
            clockFaceInTransition.setInterpolator(ClockSizeTransition.ClockFaceInTransition.CLOCK_IN_INTERPOLATOR);
            clockFaceInTransition.addTargets();
            VarHandle.storeStoreFence();
            clockSizeTransition.addTransition(clockFaceInTransition);
        }
        ClockSizeTransition.SmartspaceMoveTransition smartspaceMoveTransition = new ClockSizeTransition.SmartspaceMoveTransition(logBuffer);
        smartspaceMoveTransition.viewModel = keyguardClockViewModel;
        boolean zBooleanValue = ((Boolean) keyguardClockViewModel.isLargeClockVisible.$$delegate_0.getValue()).booleanValue();
        smartspaceMoveTransition.isLargeClock = zBooleanValue;
        smartspaceMoveTransition.setDuration(zBooleanValue ? 967L : 467L);
        smartspaceMoveTransition.setInterpolator(Interpolators.EMPHASIZED);
        if (((Boolean) keyguardClockViewModel.shouldDateWeatherBeBelowSmallClock.$$delegate_0.getValue()).booleanValue() || !((Boolean) keyguardClockViewModel.shouldDateWeatherBeBelowLargeClock.$$delegate_0.getValue()).booleanValue()) {
            smartspaceMoveTransition.addTarget(R.id.date_smartspace_view);
        }
        smartspaceMoveTransition.addTarget(R.id.bc_smartspace_view);
        smartspaceMoveTransition.addTarget(R.id.aod_notification_icon_container);
        smartspaceMoveTransition.addTarget(R.id.status_view_media_container);
        VarHandle.storeStoreFence();
        clockSizeTransition.addTransition(smartspaceMoveTransition);
        addTransition(clockSizeTransition);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Config {
        public static final Config DEFAULT = new Config(Type.NoTransition, null, 14);
        public final boolean checkPriority;
        public final List rebuildSections;
        public final boolean terminatePrevious;
        public final Type type;

        public Config(Type type, boolean z, boolean z2, List list) {
            this.type = type;
            this.checkPriority = z;
            this.terminatePrevious = z2;
            this.rebuildSections = list;
        }

        public static Config copy$default(Config config) {
            Type type = Type.Init;
            boolean z = config.checkPriority;
            boolean z2 = config.terminatePrevious;
            List list = config.rebuildSections;
            config.getClass();
            return new Config(type, z, z2, list);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.type == config.type && this.checkPriority == config.checkPriority && this.terminatePrevious == config.terminatePrevious && Intrinsics.areEqual(this.rebuildSections, config.rebuildSections);
        }

        public final int hashCode() {
            return this.rebuildSections.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.checkPriority), 31, this.terminatePrevious);
        }

        public final String toString() {
            return "Config(type=" + this.type + ", checkPriority=" + this.checkPriority + ", terminatePrevious=" + this.terminatePrevious + ", rebuildSections=" + this.rebuildSections + ")";
        }

        public Config(Type type, List list, int i) {
            this(type, (i & 2) != 0, (i & 4) != 0, (i & 8) != 0 ? EmptyList.INSTANCE : list);
        }
    }
}
