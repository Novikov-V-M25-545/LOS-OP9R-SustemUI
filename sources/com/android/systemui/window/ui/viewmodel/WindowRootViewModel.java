package com.android.systemui.window.ui.viewmodel;

import android.os.Build;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowRootViewModel {
    public static final boolean isLoggable = Build.IS_ENG;
    public final ChannelLimitedFlowMerge _blurRadius;
    public final ChannelLimitedFlowMerge _blurScale;
    public final WindowRootViewBlurInteractor blurInteractor;
    public final ChannelFlowTransformLatest blurRadius;
    public final ChannelFlowTransformLatest blurScale;
    public final List bouncerBlurRadiusFlows;
    public final List glanceableHubBlurRadiusFlows;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 isPersistentEarlyWakeupRequired;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isSurfaceOpaque;
    public final KeyguardInteractor keyguardInteractor;
    public final ShadeInteractor shadeInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        WindowRootViewModel create();
    }

    public WindowRootViewModel(Set set, Set set2, CommunalSceneInteractor communalSceneInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor, KeyguardInteractor keyguardInteractor, ShadeInteractor shadeInteractor) {
        this.blurInteractor = windowRootViewBlurInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.shadeInteractor = shadeInteractor;
        Set<PrimaryBouncerTransition> set3 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
        for (PrimaryBouncerTransition primaryBouncerTransition : set3) {
            arrayList.add(FlowKt.onEach(primaryBouncerTransition.getWindowBlurRadius(), new WindowRootViewModel$Companion$logIfPossible$1(primaryBouncerTransition.getClass().getName(), null)));
        }
        this.bouncerBlurRadiusFlows = arrayList;
        Set<GlanceableHubTransition> set4 = set2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set4, 10));
        for (GlanceableHubTransition glanceableHubTransition : set4) {
            arrayList2.add(FlowKt.onEach(glanceableHubTransition.getWindowBlurRadius(), new WindowRootViewModel$Companion$logIfPossible$1(glanceableHubTransition.getClass().getName(), null)));
        }
        this.glanceableHubBlurRadiusFlows = arrayList2;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set4, 10));
        for (GlanceableHubTransition glanceableHubTransition2 : set4) {
            Flow zoomOut = glanceableHubTransition2.getZoomOut();
            WindowRootViewModel$glanceableHubBlurScaleFlows$lambda$3$$inlined$map$1 windowRootViewModel$glanceableHubBlurScaleFlows$lambda$3$$inlined$map$1 = new WindowRootViewModel$glanceableHubBlurScaleFlows$lambda$3$$inlined$map$1();
            windowRootViewModel$glanceableHubBlurScaleFlows$lambda$3$$inlined$map$1.$this_unsafeTransform$inlined = zoomOut;
            VarHandle.storeStoreFence();
            arrayList3.add(FlowKt.onEach(windowRootViewModel$glanceableHubBlurScaleFlows$lambda$3$$inlined$map$1, new WindowRootViewModel$Companion$logIfPossible$1(glanceableHubTransition2.getClass().getName(), null)));
        }
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flowCombine(communalSceneInteractor.isCommunalVisible, FlowKt.merge(arrayList3), new WindowRootViewModel$glanceableHubBlurScale$1(3, null)));
        SpreadBuilder spreadBuilder = new SpreadBuilder(3);
        spreadBuilder.addSpread(this.bouncerBlurRadiusFlows.toArray(new Flow[0]));
        spreadBuilder.addSpread(this.glanceableHubBlurRadiusFlows.toArray(new Flow[0]));
        spreadBuilder.add(FlowKt.onEach(this.blurInteractor.blurRadiusRequestedByShade, new WindowRootViewModel$Companion$logIfPossible$1("ShadeBlur", null)));
        Object[] array = spreadBuilder.list.toArray(new Flow[spreadBuilder.list.size()]);
        this._blurRadius = FlowKt.merge(array.length > 0 ? Arrays.asList(array) : EmptyList.INSTANCE);
        this._blurScale = FlowKt.merge(this.blurInteractor.blurScaleRequestedByShade, flowDistinctUntilChanged);
        this.blurRadius = FlowKt.transformLatest(this.blurInteractor.isBlurCurrentlySupported, new WindowRootViewModel$special$$inlined$flatMapLatest$1(null, this));
        this.blurScale = FlowKt.transformLatest(this.blurInteractor.isBlurCurrentlySupported, new WindowRootViewModel$special$$inlined$flatMapLatest$2(null, this));
        this.isPersistentEarlyWakeupRequired = FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.blurInteractor.isBlurCurrentlySupported, new WindowRootViewModel$special$$inlined$flatMapLatest$3(null, this))), new WindowRootViewModel$Companion$logIfPossible$1("isPersistentEarlyWakeupRequired", null));
        this.isSurfaceOpaque = FlowKt.flowOf(Boolean.FALSE);
    }
}
