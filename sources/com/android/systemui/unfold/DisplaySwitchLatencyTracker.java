package com.android.systemui.unfold;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Trace;
import android.util.StatsEvent;
import android.util.StatsLog;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.unfold.data.repository.ScreenTimeoutPolicyRepository;
import com.android.systemui.unfold.domain.interactor.DisplaySwitchState;
import com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor;
import com.android.systemui.util.Utils;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplaySwitchLatencyTracker implements CoreStartable {
    public final ActiveNotificationsInteractor activeNotificationsInteractor;
    public final Context context;
    public final DeviceStateManager deviceStateManager;
    public final FoldableDisplaySwitchTrackingInteractor displaySwitchInteractor;
    public final DisplaySwitchLatencyLogger displaySwitchLatencyLogger;
    public final KeyguardInteractor keyguardInteractor;
    public final LatencyTracker latencyTracker;
    public final PowerInteractor powerInteractor;
    public final CoroutineScope scope;
    public final ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository;
    public final SystemClock systemClock;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisplaySwitchLatencyEvent {
        public final int fromFoldableDeviceState;
        public final int fromState;
        public final Set fromVisibleAppsUid;
        public final int latencyMs;
        public final int notificationCount;
        public final int screenWakelockStatus;
        public final int toFoldableDeviceState;
        public final int toState;
        public final Set toVisibleAppsUid;
        public final int trackingResult;

        public DisplaySwitchLatencyEvent(int i, int i2, int i3, Set set, int i4, int i5, Set set2, int i6, int i7, int i8) {
            this.latencyMs = i;
            this.fromFoldableDeviceState = i2;
            this.fromState = i3;
            this.fromVisibleAppsUid = set;
            this.toFoldableDeviceState = i4;
            this.toState = i5;
            this.toVisibleAppsUid = set2;
            this.notificationCount = i6;
            this.trackingResult = i7;
            this.screenWakelockStatus = i8;
        }

        public static DisplaySwitchLatencyEvent copy$default(DisplaySwitchLatencyEvent displaySwitchLatencyEvent, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            if ((i9 & 1) != 0) {
                i = displaySwitchLatencyEvent.latencyMs;
            }
            int i10 = i;
            if ((i9 & 2) != 0) {
                i2 = displaySwitchLatencyEvent.fromFoldableDeviceState;
            }
            int i11 = i2;
            int i12 = (i9 & 4) != 0 ? displaySwitchLatencyEvent.fromState : i3;
            displaySwitchLatencyEvent.getClass();
            displaySwitchLatencyEvent.getClass();
            Set set = displaySwitchLatencyEvent.fromVisibleAppsUid;
            displaySwitchLatencyEvent.getClass();
            int i13 = (i9 & 128) != 0 ? displaySwitchLatencyEvent.toFoldableDeviceState : i4;
            int i14 = (i9 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? displaySwitchLatencyEvent.toState : i5;
            displaySwitchLatencyEvent.getClass();
            displaySwitchLatencyEvent.getClass();
            Set set2 = displaySwitchLatencyEvent.toVisibleAppsUid;
            displaySwitchLatencyEvent.getClass();
            int i15 = (i9 & LineageHardwareManager.FEATURE_DISPLAY_MODES) != 0 ? displaySwitchLatencyEvent.notificationCount : i6;
            displaySwitchLatencyEvent.getClass();
            displaySwitchLatencyEvent.getClass();
            displaySwitchLatencyEvent.getClass();
            displaySwitchLatencyEvent.getClass();
            displaySwitchLatencyEvent.getClass();
            displaySwitchLatencyEvent.getClass();
            displaySwitchLatencyEvent.getClass();
            int i16 = (2097152 & i9) != 0 ? displaySwitchLatencyEvent.trackingResult : i7;
            int i17 = (4194304 & i9) != 0 ? displaySwitchLatencyEvent.screenWakelockStatus : i8;
            displaySwitchLatencyEvent.getClass();
            return new DisplaySwitchLatencyEvent(i10, i11, i12, set, i13, i14, set2, i15, i16, i17);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplaySwitchLatencyEvent)) {
                return false;
            }
            DisplaySwitchLatencyEvent displaySwitchLatencyEvent = (DisplaySwitchLatencyEvent) obj;
            return this.latencyMs == displaySwitchLatencyEvent.latencyMs && this.fromFoldableDeviceState == displaySwitchLatencyEvent.fromFoldableDeviceState && this.fromState == displaySwitchLatencyEvent.fromState && Intrinsics.areEqual(this.fromVisibleAppsUid, displaySwitchLatencyEvent.fromVisibleAppsUid) && this.toFoldableDeviceState == displaySwitchLatencyEvent.toFoldableDeviceState && this.toState == displaySwitchLatencyEvent.toState && Intrinsics.areEqual(this.toVisibleAppsUid, displaySwitchLatencyEvent.toVisibleAppsUid) && this.notificationCount == displaySwitchLatencyEvent.notificationCount && this.trackingResult == displaySwitchLatencyEvent.trackingResult && this.screenWakelockStatus == displaySwitchLatencyEvent.screenWakelockStatus;
        }

        public final int hashCode() {
            return Integer.hashCode(this.screenWakelockStatus) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.trackingResult, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(0, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.notificationCount, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, (this.toVisibleAppsUid.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.toState, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.toFoldableDeviceState, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, (this.fromVisibleAppsUid.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(-1, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.fromState, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.fromFoldableDeviceState, Integer.hashCode(this.latencyMs) * 31, 31), 31), 31), 31)) * 31, 31), 31), 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            Set set = this.fromVisibleAppsUid;
            Set set2 = this.toVisibleAppsUid;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.latencyMs, this.fromFoldableDeviceState, "DisplaySwitchLatencyEvent(latencyMs=", ", fromFoldableDeviceState=", ", fromState=");
            sbM.append(this.fromState);
            sbM.append(", fromFocusedAppUid=-1, fromPipAppUid=-1, fromVisibleAppsUid=");
            sbM.append(set);
            sbM.append(", fromDensityDpi=-1, toFoldableDeviceState=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, this.toFoldableDeviceState, ", toState=", this.toState, ", toFocusedAppUid=-1, toPipAppUid=-1, toVisibleAppsUid=");
            sbM.append(set2);
            sbM.append(", toDensityDpi=-1, notificationCount=");
            sbM.append(this.notificationCount);
            sbM.append(", externalDisplayCount=-1, throttlingLevel=0, vskinTemperatureC=-1, hallSensorToFirstHingeAngleChangeMs=-1, hallSensorToDeviceStateChangeMs=-1, onScreenTurningOnToOnDrawnMs=-1, onDrawnToOnScreenTurnedOnMs=-1, trackingResult=");
            return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(sbM, this.trackingResult, ", screenWakelockStatus=", this.screenWakelockStatus, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisplaySwitchUpdate {
        public long elapsedTime;
        public DisplaySwitchLatencyEvent event;
        public DisplaySwitchState switchState;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplaySwitchUpdate)) {
                return false;
            }
            DisplaySwitchUpdate displaySwitchUpdate = (DisplaySwitchUpdate) obj;
            return Intrinsics.areEqual(this.switchState, displaySwitchUpdate.switchState) && this.elapsedTime == displaySwitchUpdate.elapsedTime && Intrinsics.areEqual(this.event, displaySwitchUpdate.event);
        }

        public final int hashCode() {
            int iM = Scale$$ExternalSyntheticOutline0.m(this.switchState.hashCode() * 31, 31, this.elapsedTime);
            DisplaySwitchLatencyEvent displaySwitchLatencyEvent = this.event;
            return iM + (displaySwitchLatencyEvent == null ? 0 : displaySwitchLatencyEvent.hashCode());
        }

        public final String toString() {
            return "DisplaySwitchUpdate(switchState=" + this.switchState + ", elapsedTime=" + this.elapsedTime + ", event=" + this.event + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TrackingResult {
        public static final /* synthetic */ TrackingResult[] $VALUES;
        public static final TrackingResult CORRUPTED;
        public static final TrackingResult SUCCESS;
        public static final TrackingResult TIMED_OUT;

        static {
            TrackingResult trackingResult = new TrackingResult("SUCCESS", 0);
            SUCCESS = trackingResult;
            TrackingResult trackingResult2 = new TrackingResult("CORRUPTED", 1);
            CORRUPTED = trackingResult2;
            TrackingResult trackingResult3 = new TrackingResult("TIMED_OUT", 2);
            TIMED_OUT = trackingResult3;
            TrackingResult[] trackingResultArr = {trackingResult, trackingResult2, trackingResult3};
            $VALUES = trackingResultArr;
            EnumEntriesKt.enumEntries(trackingResultArr);
        }

        public static TrackingResult valueOf(String str) {
            return (TrackingResult) Enum.valueOf(TrackingResult.class, str);
        }

        public static TrackingResult[] values() {
            return (TrackingResult[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UpdatesChain {
        public DisplaySwitchUpdate finalUpdate;
        public DisplaySwitchUpdate lastSwitchingUpdate;
        public DisplaySwitchUpdate startIdleState;
        public boolean timedOut;
        public boolean wasCorrupted;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdatesChain)) {
                return false;
            }
            UpdatesChain updatesChain = (UpdatesChain) obj;
            return Intrinsics.areEqual(this.startIdleState, updatesChain.startIdleState) && Intrinsics.areEqual(this.lastSwitchingUpdate, updatesChain.lastSwitchingUpdate) && this.wasCorrupted == updatesChain.wasCorrupted && Intrinsics.areEqual(this.finalUpdate, updatesChain.finalUpdate) && this.timedOut == updatesChain.timedOut;
        }

        public final int hashCode() {
            DisplaySwitchUpdate displaySwitchUpdate = this.startIdleState;
            int iHashCode = (displaySwitchUpdate == null ? 0 : displaySwitchUpdate.hashCode()) * 31;
            DisplaySwitchUpdate displaySwitchUpdate2 = this.lastSwitchingUpdate;
            return Boolean.hashCode(this.timedOut) + ((this.finalUpdate.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((iHashCode + (displaySwitchUpdate2 != null ? displaySwitchUpdate2.hashCode() : 0)) * 31, 31, this.wasCorrupted)) * 31);
        }

        public final String toString() {
            DisplaySwitchUpdate displaySwitchUpdate = this.startIdleState;
            DisplaySwitchUpdate displaySwitchUpdate2 = this.lastSwitchingUpdate;
            boolean z = this.wasCorrupted;
            DisplaySwitchUpdate displaySwitchUpdate3 = this.finalUpdate;
            boolean z2 = this.timedOut;
            StringBuilder sb = new StringBuilder("UpdatesChain(startIdleState=");
            sb.append(displaySwitchUpdate);
            sb.append(", lastSwitchingUpdate=");
            sb.append(displaySwitchUpdate2);
            sb.append(", wasCorrupted=");
            sb.append(z);
            sb.append(", finalUpdate=");
            sb.append(displaySwitchUpdate3);
            sb.append(", timedOut=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, ")");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.unfold.DisplaySwitchLatencyTracker$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.unfold.DisplaySwitchLatencyTracker$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2 {
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DisplaySwitchState displaySwitchState = (DisplaySwitchState) obj;
                DisplaySwitchLatencyTracker displaySwitchLatencyTracker = (DisplaySwitchLatencyTracker) this.receiver;
                displaySwitchLatencyTracker.getClass();
                if (displaySwitchState instanceof DisplaySwitchState.Switching) {
                    if (((DisplaySwitchState.Switching) displaySwitchState).newDeviceState != DeviceStateRepository$DeviceState.FOLDED) {
                        displaySwitchLatencyTracker.latencyTracker.onActionStart(13);
                    } else {
                        displaySwitchLatencyTracker.latencyTracker.onActionStart(34);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.unfold.DisplaySwitchLatencyTracker$start$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass6 implements FlowCollector {
            public /* synthetic */ DisplaySwitchLatencyTracker this$0;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r16v0 */
            /* JADX WARN: Type inference failed for: r16v1, types: [int] */
            /* JADX WARN: Type inference failed for: r16v2 */
            /* JADX WARN: Type inference failed for: r16v3 */
            /* JADX WARN: Type inference failed for: r16v4 */
            /* JADX WARN: Type inference failed for: r16v5 */
            /* JADX WARN: Type inference failed for: r19v0 */
            /* JADX WARN: Type inference failed for: r19v1, types: [int] */
            /* JADX WARN: Type inference failed for: r19v2 */
            /* JADX WARN: Type inference failed for: r19v3 */
            /* JADX WARN: Type inference failed for: r9v1 */
            /* JADX WARN: Type inference failed for: r9v14 */
            /* JADX WARN: Type inference failed for: r9v15 */
            /* JADX WARN: Type inference failed for: r9v16 */
            /* JADX WARN: Type inference failed for: r9v2, types: [boolean, byte] */
            /* JADX WARN: Type inference failed for: r9v3 */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ?? r9;
                int i;
                ?? r19;
                UpdatesChain updatesChain = (UpdatesChain) obj;
                DisplaySwitchLatencyTracker displaySwitchLatencyTracker = this.this$0;
                if (Trace.isEnabled()) {
                    Trace.instantForTrack(4096L, "DisplaySwitchLatency", "new states: " + updatesChain + " ");
                }
                boolean z = updatesChain.wasCorrupted;
                boolean z2 = updatesChain.timedOut;
                if (z || z2) {
                    displaySwitchLatencyTracker.latencyTracker.onActionCancel(13);
                    displaySwitchLatencyTracker.latencyTracker.onActionCancel(34);
                } else {
                    displaySwitchLatencyTracker.latencyTracker.onActionEnd(13);
                    KeyguardInteractor keyguardInteractor = displaySwitchLatencyTracker.keyguardInteractor;
                    PowerInteractor powerInteractor = displaySwitchLatencyTracker.powerInteractor;
                    if ((((WakefulnessModel) powerInteractor.detailedWakefulness.getValue()).isAsleep() && ((Boolean) keyguardInteractor.isAodAvailable.$$delegate_0.getValue()).booleanValue()) || !((WakefulnessModel) powerInteractor.detailedWakefulness.getValue()).isAsleep() || ((Boolean) keyguardInteractor.isAodAvailable.$$delegate_0.getValue()).booleanValue()) {
                        displaySwitchLatencyTracker.latencyTracker.onActionEnd(34);
                    } else {
                        displaySwitchLatencyTracker.latencyTracker.onActionCancel(34);
                    }
                }
                displaySwitchLatencyTracker.getClass();
                PowerInteractor powerInteractor2 = displaySwitchLatencyTracker.powerInteractor;
                KeyguardInteractor keyguardInteractor2 = displaySwitchLatencyTracker.keyguardInteractor;
                DisplaySwitchUpdate displaySwitchUpdate = updatesChain.lastSwitchingUpdate;
                DisplaySwitchUpdate displaySwitchUpdate2 = updatesChain.finalUpdate;
                DisplaySwitchState displaySwitchState = displaySwitchUpdate2.switchState;
                DisplaySwitchUpdate displaySwitchUpdate3 = updatesChain.startIdleState;
                if (displaySwitchUpdate != null && displaySwitchUpdate3 != null) {
                    TrackingResult trackingResult = updatesChain.wasCorrupted ? TrackingResult.CORRUPTED : z2 ? TrackingResult.TIMED_OUT : TrackingResult.SUCCESS;
                    DisplaySwitchLatencyEvent displaySwitchLatencyEvent = displaySwitchUpdate.event;
                    if (displaySwitchLatencyEvent != null) {
                        int i2 = (((WakefulnessModel) powerInteractor2.detailedWakefulness.getValue()).isAsleep() && ((Boolean) keyguardInteractor2.isAodAvailable.$$delegate_0.getValue()).booleanValue()) ? 1 : (!((WakefulnessModel) powerInteractor2.detailedWakefulness.getValue()).isAsleep() || ((Boolean) keyguardInteractor2.isAodAvailable.$$delegate_0.getValue()).booleanValue()) ? 0 : 9;
                        Number numberValueOf = (!((WakefulnessModel) powerInteractor2.detailedWakefulness.getValue()).isAsleep() || ((Boolean) keyguardInteractor2.isAodAvailable.$$delegate_0.getValue()).booleanValue()) ? Long.valueOf(displaySwitchUpdate2.elapsedTime - displaySwitchUpdate.elapsedTime) : -1;
                        if (Trace.isEnabled()) {
                            Trace.instantForTrack(4096L, "DisplaySwitchLatency", "toFoldableDeviceState=" + displaySwitchState.getNewDeviceState() + ", toState=" + i2);
                        }
                        DisplaySwitchLatencyLogger displaySwitchLatencyLogger = displaySwitchLatencyTracker.displaySwitchLatencyLogger;
                        int iOrdinal = displaySwitchUpdate3.switchState.getNewDeviceState().ordinal();
                        if (iOrdinal != 0) {
                            r9 = 1;
                            r9 = 1;
                            r9 = 1;
                            r9 = 1;
                            i = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 5 ? 0 : 4 : 3 : 2;
                        } else {
                            r9 = 1;
                            i = 1;
                        }
                        int iOrdinal2 = displaySwitchState.getNewDeviceState().ordinal();
                        ?? r16 = iOrdinal2 != 0 ? iOrdinal2 != r9 ? iOrdinal2 != 2 ? iOrdinal2 != 5 ? 0 : 4 : 3 : 2 : r9;
                        int iIntValue = numberValueOf.intValue();
                        int iOrdinal3 = trackingResult.ordinal();
                        if (iOrdinal3 == 0) {
                            r19 = r9;
                        } else if (iOrdinal3 == r9) {
                            r19 = 2;
                        } else {
                            if (iOrdinal3 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            r19 = 3;
                        }
                        DisplaySwitchLatencyEvent displaySwitchLatencyEventCopy$default = DisplaySwitchLatencyEvent.copy$default(displaySwitchLatencyEvent, iIntValue, i, 0, r16, i2, 0, r19, 0, 6291068);
                        displaySwitchLatencyLogger.getClass();
                        int i3 = displaySwitchLatencyEventCopy$default.latencyMs;
                        int i4 = displaySwitchLatencyEventCopy$default.fromFoldableDeviceState;
                        int i5 = displaySwitchLatencyEventCopy$default.fromState;
                        int[] intArray = CollectionsKt.toIntArray(displaySwitchLatencyEventCopy$default.fromVisibleAppsUid);
                        int i6 = displaySwitchLatencyEventCopy$default.toState;
                        int i7 = displaySwitchLatencyEventCopy$default.toFoldableDeviceState;
                        int[] intArray2 = CollectionsKt.toIntArray(displaySwitchLatencyEventCopy$default.toVisibleAppsUid);
                        int i8 = displaySwitchLatencyEventCopy$default.notificationCount;
                        int i9 = displaySwitchLatencyEventCopy$default.trackingResult;
                        int i10 = displaySwitchLatencyEventCopy$default.screenWakelockStatus;
                        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
                        builderNewBuilder.setAtomId(753);
                        builderNewBuilder.writeInt(i3);
                        builderNewBuilder.writeInt(i4);
                        builderNewBuilder.writeInt(i5);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.addBooleanAnnotation((byte) r9, (boolean) r9);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.addBooleanAnnotation((byte) r9, (boolean) r9);
                        builderNewBuilder.writeIntArray(intArray);
                        builderNewBuilder.addBooleanAnnotation((byte) r9, (boolean) r9);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.writeInt(i6);
                        builderNewBuilder.writeInt(i7);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.addBooleanAnnotation((byte) r9, (boolean) r9);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.addBooleanAnnotation((byte) r9, (boolean) r9);
                        builderNewBuilder.writeIntArray(intArray2);
                        builderNewBuilder.addBooleanAnnotation((byte) r9, (boolean) r9);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.writeInt(i8);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.writeInt(0);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.writeInt(-1);
                        builderNewBuilder.writeInt(i9);
                        builderNewBuilder.writeInt(i10);
                        builderNewBuilder.usePooledBuffer();
                        StatsLog.write(builderNewBuilder.build());
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DisplaySwitchLatencyTracker.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            DisplaySwitchLatencyTracker displaySwitchLatencyTracker = DisplaySwitchLatencyTracker.this;
            StateFlowImpl stateFlowImpl = displaySwitchLatencyTracker.displaySwitchInteractor.displaySwitchState;
            DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$1 displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$1 = new DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$1();
            displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = stateFlowImpl;
            VarHandle.storeStoreFence();
            FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$1, new AnonymousClass2(2, displaySwitchLatencyTracker, DisplaySwitchLatencyTracker.class, "startLatencyTracking", "startLatencyTracking(Lcom/android/systemui/unfold/domain/interactor/DisplaySwitchState;)V", 4));
            DisplaySwitchLatencyTracker displaySwitchLatencyTracker2 = DisplaySwitchLatencyTracker.this;
            DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1 displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1 = new DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1();
            displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
            displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1.receiver$inlined = displaySwitchLatencyTracker2;
            VarHandle.storeStoreFence();
            SafeFlow safeFlowFlow = FlowKt.flow(new DisplaySwitchLatencyTracker$windowed$2(4, displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1, null));
            DisplaySwitchLatencyTracker displaySwitchLatencyTracker3 = DisplaySwitchLatencyTracker.this;
            AnonymousClass6 anonymousClass6 = new AnonymousClass6();
            anonymousClass6.this$0 = displaySwitchLatencyTracker3;
            VarHandle.storeStoreFence();
            this.label = 1;
            DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2 displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2 = new DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2();
            displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2.$this_unsafeFlow = anonymousClass6;
            displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2.receiver$inlined = displaySwitchLatencyTracker3;
            VarHandle.storeStoreFence();
            DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$2$2 displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$2$2 = new DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$2$2();
            displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$2$2.$this_unsafeFlow = displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2;
            VarHandle.storeStoreFence();
            Object objCollect = safeFlowFlow.collect(displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$2$2, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    public DisplaySwitchLatencyTracker(Context context, PowerInteractor powerInteractor, ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository, KeyguardInteractor keyguardInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, CoroutineScope coroutineScope, DisplaySwitchLatencyLogger displaySwitchLatencyLogger, SystemClock systemClock, DeviceStateManager deviceStateManager, FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, LatencyTracker latencyTracker) {
        this.context = context;
        this.powerInteractor = powerInteractor;
        this.screenTimeoutPolicyRepository = screenTimeoutPolicyRepository;
        this.keyguardInteractor = keyguardInteractor;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.scope = coroutineScope;
        this.displaySwitchLatencyLogger = displaySwitchLatencyLogger;
        this.systemClock = systemClock;
        this.deviceStateManager = deviceStateManager;
        this.displaySwitchInteractor = foldableDisplaySwitchTrackingInteractor;
        this.latencyTracker = latencyTracker;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.context.getResources();
        if (Utils.isDeviceFoldable(this.deviceStateManager)) {
            BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
        }
    }
}
