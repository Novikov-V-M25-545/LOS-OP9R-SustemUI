package com.android.systemui.keyguard.domain.interactor;

import android.app.ActivityManager;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardOcclusionRepository;
import com.android.systemui.keyguard.data.repository.ShowWhenLockedActivityInfo;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardOcclusionInteractor {
    public final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    public final ReadonlyStateFlow isGoneOrAod;
    public final ReadonlyStateFlow isKeyguardOccluded;
    public final ReadonlyStateFlow isShowWhenLockedActivityOnTop;
    public final ReadonlyStateFlow occludingActivityWillDismissKeyguard;
    public final PowerInteractor powerInteractor;
    public final KeyguardOcclusionRepository repository;
    public final ReadonlyStateFlow showWhenLockedActivityInfo;
    public final ReadonlyStateFlow showWhenLockedActivityLaunchedFromPowerGesture;

    public KeyguardOcclusionInteractor(CoroutineScope coroutineScope, KeyguardOcclusionRepository keyguardOcclusionRepository, PowerInteractor powerInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, DeviceEntryInteractor deviceEntryInteractor, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardInteractor keyguardInteractor) {
        this.repository = keyguardOcclusionRepository;
        this.powerInteractor = powerInteractor;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(keyguardOcclusionRepository.showWhenLockedActivityInfo);
        this.showWhenLockedActivityInfo = readonlyStateFlow;
        boolean z = false;
        z = false;
        KeyguardOcclusionInteractor$special$$inlined$map$1 keyguardOcclusionInteractor$special$$inlined$map$1 = new KeyguardOcclusionInteractor$special$$inlined$map$1(z ? 1 : 0);
        keyguardOcclusionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(keyguardOcclusionInteractor$special$$inlined$map$1, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        this.isShowWhenLockedActivityOnTop = readonlyStateFlowStateIn;
        StateFlow stateFlow = powerInteractor.detailedWakefulness;
        SceneKey sceneKey = Scenes.Communal;
        SafeFlow safeFlowSample = com.android.systemui.util.kotlin.FlowKt.sample(stateFlow, FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.GONE)), KeyguardOcclusionInteractor$showWhenLockedActivityLaunchedFromPowerGesture$3.INSTANCE);
        KeyguardOcclusionInteractor$special$$inlined$map$2 keyguardOcclusionInteractor$special$$inlined$map$2 = new KeyguardOcclusionInteractor$special$$inlined$map$2(z ? 1 : 0);
        keyguardOcclusionInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = safeFlowSample;
        VarHandle.storeStoreFence();
        int i = 1;
        KeyguardOcclusionInteractor$special$$inlined$map$1 keyguardOcclusionInteractor$special$$inlined$map$12 = new KeyguardOcclusionInteractor$special$$inlined$map$1(i);
        keyguardOcclusionInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        KeyguardOcclusionInteractor$special$$inlined$map$2 keyguardOcclusionInteractor$special$$inlined$map$22 = new KeyguardOcclusionInteractor$special$$inlined$map$2(i);
        keyguardOcclusionInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = keyguardOcclusionInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(keyguardOcclusionInteractor$special$$inlined$map$2, keyguardOcclusionInteractor$special$$inlined$map$22);
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.showWhenLockedActivityLaunchedFromPowerGesture = FlowKt.stateIn(channelLimitedFlowMergeMerge, coroutineScope, startedEagerly, bool);
        this.occludingActivityWillDismissKeyguard = FlowKt.stateIn(keyguardInteractor.isKeyguardDismissible, coroutineScope, startedEagerly, bool);
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.AOD), new KeyguardOcclusionInteractor$isGoneOrAod$1(2, null));
        KeyguardOcclusionInteractor$special$$inlined$map$2 keyguardOcclusionInteractor$special$$inlined$map$23 = new KeyguardOcclusionInteractor$special$$inlined$map$2(2);
        keyguardOcclusionInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{keyguardOcclusionInteractor$special$$inlined$map$23, deviceEntryInteractor.isDeviceEntered()})), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.isGoneOrAod = readonlyStateFlowStateIn2;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(readonlyStateFlowStateIn, readonlyStateFlowStateIn2, new KeyguardOcclusionInteractor$isKeyguardOccluded$1(this, null));
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed2 = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        boolean zBooleanValue = ((Boolean) readonlyStateFlowStateIn.$$delegate_0.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) readonlyStateFlowStateIn2.$$delegate_0.getValue()).booleanValue();
        if (zBooleanValue && !zBooleanValue2) {
            z = true;
        }
        this.isKeyguardOccluded = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, coroutineScope, startedWhileSubscribedWhileSubscribed2, Boolean.valueOf(z));
    }

    public final void setWmNotifiedShowWhenLockedActivityOnTop(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        StateFlowImpl stateFlowImpl = this.repository.showWhenLockedActivityInfo;
        ShowWhenLockedActivityInfo showWhenLockedActivityInfo = new ShowWhenLockedActivityInfo(runningTaskInfo, z);
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, showWhenLockedActivityInfo);
    }
}
