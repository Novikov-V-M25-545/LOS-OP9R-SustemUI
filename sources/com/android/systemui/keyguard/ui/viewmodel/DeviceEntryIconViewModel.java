package com.android.systemui.keyguard.ui.viewmodel;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntrySourceInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.BurnInInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryIconViewModel {
    public final ChannelFlowTransformLatest accessibilityDelegateHint;
    public final AccessibilityInteractor accessibilityInteractor;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 alphaMultiplierFromShadeExpansion;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 animatedBurnInOffsets;
    public final Flow burnInOffsets;
    public final DeviceEntryIconViewModel$special$$inlined$map$2 deviceDidNotEnterFromDeviceEntryIcon;
    public final DeviceEntrySourceInteractor deviceEntrySourceInteractor;
    public final ReadonlyStateFlow deviceEntryViewAlpha;
    public final MutableSharedFlow dozeAmount;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 iconType;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isInteractive;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isLongPressEnabled;
    public final ReadonlyStateFlow isUdfpsSupported;
    public final ChannelFlowTransformLatest isUnlocked;
    public final Flow isVisible;
    public final KeyguardInteractor keyguardInteractor;
    public final Lazy keyguardViewController;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 nonAnimatedBurnInOffsets;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 qsProgress;
    public final CoroutineScope scope;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 shadeExpansion;
    public final DeviceEntryIconViewModel$special$$inlined$map$1 showingAlternateBouncer;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 transitionAlpha;
    public final DeviceEntryIconViewModel$special$$inlined$map$1 transitioningToDozing;
    public final ReadonlyStateFlow udfpsLocation;
    public final ReadonlyStateFlow useBackgroundProtection;
    public final IntEvaluator intEvaluator = new IntEvaluator();
    public final FloatEvaluator floatEvaluator = new FloatEvaluator();

    public DeviceEntryIconViewModel(Set set, BurnInInteractor burnInInteractor, ShadeInteractor shadeInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, Lazy lazy, DeviceEntryInteractor deviceEntryInteractor, DeviceEntrySourceInteractor deviceEntrySourceInteractor, AccessibilityInteractor accessibilityInteractor, CoroutineScope coroutineScope, Lazy lazy2) {
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardViewController = lazy;
        this.deviceEntrySourceInteractor = deviceEntrySourceInteractor;
        this.accessibilityInteractor = accessibilityInteractor;
        this.scope = coroutineScope;
        this.isUdfpsSupported = deviceEntryUdfpsInteractor.isUdfpsSupported;
        this.udfpsLocation = FlowKt.stateIn(deviceEntryUdfpsInteractor.udfpsLocation, coroutineScope, SharingStarted.Companion.Eagerly, null);
        StateFlow stateFlow = keyguardTransitionInteractor.startedKeyguardTransitionStep;
        int i = 0;
        DeviceEntryIconViewModel$special$$inlined$map$1 deviceEntryIconViewModel$special$$inlined$map$1 = new DeviceEntryIconViewModel$special$$inlined$map$1(i);
        deviceEntryIconViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        this.showingAlternateBouncer = deviceEntryIconViewModel$special$$inlined$map$1;
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) shadeInteractor;
        int i2 = 2;
        this.qsProgress = FlowKt.onStart(shadeInteractorImpl.baseShadeInteractor.getQsExpansion(), new DeviceEntryIconViewModel$qsProgress$1(2, null));
        this.shadeExpansion = FlowKt.onStart(shadeInteractorImpl.baseShadeInteractor.getShadeExpansion(), new DeviceEntryIconViewModel$shadeExpansion$1(2, null));
        Set set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(((DeviceEntryIconTransition) it.next()).getDeviceEntryParentViewAlpha());
        }
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(FlowKt.shareIn(FlowKt.merge(arrayList), this.scope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0), new DeviceEntryIconViewModel$transitionAlpha$2(this, keyguardTransitionInteractor, null));
        this.transitionAlpha = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart2 = FlowKt.onStart(FlowKt.combine(this.showingAlternateBouncer, this.shadeExpansion, this.qsProgress, new DeviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$1(4, null)), new DeviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$2(2, null));
        this.alphaMultiplierFromShadeExpansion = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart2;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(burnInInteractor.deviceEntryIconXOffset, burnInInteractor.deviceEntryIconYOffset, burnInInteractor.udfpsProgress, new DeviceEntryIconViewModel$nonAnimatedBurnInOffsets$1(4, null));
        this.nonAnimatedBurnInOffsets = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.AOD);
        this.dozeAmount = transitionValueFlow;
        this.animatedBurnInOffsets = FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, transitionValueFlow, new DeviceEntryIconViewModel$animatedBurnInOffsets$1(this, null));
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowCombine(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart2, new DeviceEntryIconViewModel$deviceEntryViewAlpha$1(3, null)), this.scope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Float.valueOf(0.0f));
        this.deviceEntryViewAlpha = readonlyStateFlowStateIn;
        this.useBackgroundProtection = this.isUdfpsSupported;
        this.burnInOffsets = FlowKt.distinctUntilChanged(FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled, new DeviceEntryIconViewModel$special$$inlined$flatMapLatest$1(null, keyguardTransitionInteractor, this, shadeInteractor)));
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(this.keyguardInteractor.hasTrust, new DeviceEntryIconViewModel$special$$inlined$flatMapLatest$2(3, null));
        this.isUnlocked = channelFlowTransformLatestTransformLatest;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(deviceEntryUdfpsInteractor.isListeningForUdfps, channelFlowTransformLatestTransformLatest, new DeviceEntryIconViewModel$iconType$1(3, null));
        this.iconType = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        DeviceEntryIconViewModel$special$$inlined$map$2 deviceEntryIconViewModel$special$$inlined$map$2 = new DeviceEntryIconViewModel$special$$inlined$map$2(i);
        deviceEntryIconViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isVisible = FlowKt.distinctUntilChanged(deviceEntryIconViewModel$special$$inlined$map$2);
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2 = FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, this.isUdfpsSupported, new DeviceEntryIconViewModel$isInteractive$1(3, null));
        this.isInteractive = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        this.accessibilityDelegateHint = FlowKt.transformLatest(this.accessibilityInteractor.isEnabled, new DeviceEntryIconViewModel$special$$inlined$flatMapLatest$3(this, null));
        this.isLongPressEnabled = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        StateFlow stateFlow2 = keyguardTransitionInteractor.startedKeyguardTransitionStep;
        DeviceEntryIconViewModel$special$$inlined$map$1 deviceEntryIconViewModel$special$$inlined$map$12 = new DeviceEntryIconViewModel$special$$inlined$map$1(1);
        deviceEntryIconViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlow2;
        VarHandle.storeStoreFence();
        this.transitioningToDozing = deviceEntryIconViewModel$special$$inlined$map$12;
        SharedFlowImpl sharedFlowImpl = this.deviceEntrySourceInteractor.attemptEnterDeviceFromDeviceEntryIcon;
        DeviceEntryIconViewModel$special$$inlined$map$4 deviceEntryIconViewModel$special$$inlined$map$4 = new DeviceEntryIconViewModel$special$$inlined$map$4();
        deviceEntryIconViewModel$special$$inlined$map$4.$this_unsafeTransform$inlined = sharedFlowImpl;
        deviceEntryIconViewModel$special$$inlined$map$4.this$0 = this;
        VarHandle.storeStoreFence();
        DeviceEntryIconViewModel$special$$inlined$map$2 deviceEntryIconViewModel$special$$inlined$map$22 = new DeviceEntryIconViewModel$special$$inlined$map$2(i2);
        deviceEntryIconViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = deviceEntryIconViewModel$special$$inlined$map$4;
        VarHandle.storeStoreFence();
        DeviceEntryIconViewModel$special$$inlined$map$2 deviceEntryIconViewModel$special$$inlined$map$23 = new DeviceEntryIconViewModel$special$$inlined$map$2(3);
        deviceEntryIconViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = deviceEntryIconViewModel$special$$inlined$map$22;
        VarHandle.storeStoreFence();
        this.deviceDidNotEnterFromDeviceEntryIcon = deviceEntryIconViewModel$special$$inlined$map$23;
    }

    public final Object onUserInteraction(SuspendLambda suspendLambda) {
        ((StatusBarKeyguardViewManager) this.keyguardViewController.get()).showPrimaryBouncer("DeviceEntryIconViewModel#onUserInteraction", true);
        SharedFlowImpl sharedFlowImpl = this.deviceEntrySourceInteractor._attemptEnterDeviceFromDeviceEntryIcon;
        Unit unit = Unit.INSTANCE;
        Object objEmit = sharedFlowImpl.emit(unit, suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objEmit != coroutineSingletons) {
            objEmit = unit;
        }
        return objEmit == coroutineSingletons ? objEmit : unit;
    }
}
