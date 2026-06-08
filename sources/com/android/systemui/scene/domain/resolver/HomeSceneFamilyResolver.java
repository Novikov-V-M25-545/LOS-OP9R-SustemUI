package com.android.systemui.scene.domain.resolver;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeSceneFamilyResolver {
    public static final Set homeScenes = ArraysKt.toSet(new SceneKey[]{Scenes.Occluded, Scenes.Gone, Scenes.Lockscreen, Scenes.Dream});
    public final ReadonlyStateFlow resolvedScene;
    public final SceneKey targetFamily = SceneFamilies.Home;

    public HomeSceneFamilyResolver(CoroutineScope coroutineScope, DeviceEntryInteractor deviceEntryInteractor, KeyguardInteractor keyguardInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor) {
        ReadonlyStateFlow readonlyStateFlow = keyguardOcclusionInteractor.isKeyguardOccluded;
        ReadonlyStateFlow readonlyStateFlow2 = keyguardEnabledInteractor.isKeyguardEnabled;
        StateFlow stateFlow = (StateFlow) deviceEntryInteractor.canSwipeToEnter$delegate.getValue();
        StateFlow stateFlowIsDeviceEntered = deviceEntryInteractor.isDeviceEntered();
        Lazy lazy = deviceEntryInteractor.isUnlocked$delegate;
        Flow[] flowArr = {readonlyStateFlow, readonlyStateFlow2, stateFlow, stateFlowIsDeviceEntered, (StateFlow) lazy.getValue(), keyguardInteractor.isDreamingWithOverlay, keyguardInteractor.isAbleToDream};
        HomeSceneFamilyResolver$special$$inlined$combine$1 homeSceneFamilyResolver$special$$inlined$combine$1 = new HomeSceneFamilyResolver$special$$inlined$combine$1();
        homeSceneFamilyResolver$special$$inlined$combine$1.$flows$inlined = flowArr;
        homeSceneFamilyResolver$special$$inlined$combine$1.receiver$inlined = this;
        VarHandle.storeStoreFence();
        this.resolvedScene = FlowKt.stateIn(homeSceneFamilyResolver$special$$inlined$combine$1, coroutineScope, SharingStarted.Companion.Eagerly, homeScene(((Boolean) keyguardOcclusionInteractor.isKeyguardOccluded.$$delegate_0.getValue()).booleanValue(), ((Boolean) keyguardEnabledInteractor.isKeyguardEnabled.$$delegate_0.getValue()).booleanValue(), (Boolean) ((StateFlow) deviceEntryInteractor.canSwipeToEnter$delegate.getValue()).getValue(), ((Boolean) deviceEntryInteractor.isDeviceEntered().getValue()).booleanValue(), ((Boolean) ((StateFlow) lazy.getValue()).getValue()).booleanValue(), false, false));
    }

    public static SceneKey homeScene(boolean z, boolean z2, Boolean bool, boolean z3, boolean z4, boolean z5, boolean z6) {
        return (z5 && z6) ? Scenes.Dream : z ? Scenes.Occluded : !z2 ? Scenes.Gone : Intrinsics.areEqual(bool, Boolean.TRUE) ? Scenes.Lockscreen : !z3 ? Scenes.Lockscreen : !z4 ? Scenes.Lockscreen : Scenes.Gone;
    }
}
