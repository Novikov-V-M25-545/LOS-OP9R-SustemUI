package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackedMobileIconViewModelImpl extends ExclusiveActivatable implements StackedMobileIconViewModel {
    public final ChannelFlowTransformLatest _dualSim;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 _isIconVisible;
    public final ParcelableSnapshotMutableState activityContainerVisible$delegate;
    public final ParcelableSnapshotMutableState activityInVisible$delegate;
    public final ParcelableSnapshotMutableState activityOutVisible$delegate;
    public final ParcelableSnapshotMutableState contentDescription$delegate;
    public final Context context;
    public final ParcelableSnapshotMutableState dualSim$delegate;
    public final Hydrator hydrator;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 iconViewModelFlow;
    public final ParcelableSnapshotMutableState isIconVisible$delegate;
    public final ParcelableSnapshotMutableState mobileContext$delegate;
    public final MobileContextProvider mobileContextProvider;
    public final ParcelableSnapshotMutableState networkTypeIcon$delegate;
    public final ParcelableSnapshotMutableState roaming$delegate;
    public final TableLogBuffer tableLogger;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        StackedMobileIconViewModelImpl create();
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            StackedMobileIconViewModelImpl.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public StackedMobileIconViewModelImpl(MobileIconsViewModel mobileIconsViewModel, TableLogBuffer tableLogBuffer, Context context, MobileContextProvider mobileContextProvider) {
        this.tableLogger = tableLogBuffer;
        this.context = context;
        this.mobileContextProvider = mobileContextProvider;
        Hydrator hydrator = new Hydrator("StackedMobileIconViewModel", null);
        this.hydrator = hydrator;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(mobileIconsViewModel.mobileSubViewModels, mobileIconsViewModel.activeMobileDataSubscriptionId, new StackedMobileIconViewModelImpl$iconViewModelFlow$1(3, null));
        this.iconViewModelFlow = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$1(3, null));
        this._dualSim = channelFlowTransformLatestTransformLatest;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2 = FlowKt.flowCombine(channelFlowTransformLatestTransformLatest, mobileIconsViewModel.isStackable, new StackedMobileIconViewModelImpl$_isIconVisible$1(3, null));
        this._isIconVisible = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        this.dualSim$delegate = hydrator.hydratedStateOf("dualSim", null, com.android.systemui.util.kotlin.FlowKt.pairwiseBy(channelFlowTransformLatestTransformLatest, (Object) null, new StackedMobileIconViewModelImpl$dualSim$2(this, null)));
        this.contentDescription$delegate = hydrator.hydratedStateOf("contentDescription", null, flowIfIconIsVisible(FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2(this, null))));
        this.networkTypeIcon$delegate = hydrator.hydratedStateOf("networkTypeIcon", null, flowIfIconIsVisible(FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$3(3, null))));
        ChannelFlowTransformLatest channelFlowTransformLatestFlowIfIconIsVisible = flowIfIconIsVisible(FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$4(3, null)));
        int i = 0;
        StackedMobileIconViewModelImpl$special$$inlined$map$1 stackedMobileIconViewModelImpl$special$$inlined$map$1 = new StackedMobileIconViewModelImpl$special$$inlined$map$1(i);
        stackedMobileIconViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestFlowIfIconIsVisible;
        VarHandle.storeStoreFence();
        Boolean bool = Boolean.FALSE;
        this.activityInVisible$delegate = hydrator.hydratedStateOf("activityInVisible", bool, stackedMobileIconViewModelImpl$special$$inlined$map$1);
        ChannelFlowTransformLatest channelFlowTransformLatestFlowIfIconIsVisible2 = flowIfIconIsVisible(FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$5(3, null)));
        StackedMobileIconViewModelImpl$special$$inlined$map$1 stackedMobileIconViewModelImpl$special$$inlined$map$12 = new StackedMobileIconViewModelImpl$special$$inlined$map$1(1);
        stackedMobileIconViewModelImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = channelFlowTransformLatestFlowIfIconIsVisible2;
        VarHandle.storeStoreFence();
        this.activityOutVisible$delegate = hydrator.hydratedStateOf("activityOutVisible", bool, stackedMobileIconViewModelImpl$special$$inlined$map$12);
        ChannelFlowTransformLatest channelFlowTransformLatestFlowIfIconIsVisible3 = flowIfIconIsVisible(FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$6(3, null)));
        StackedMobileIconViewModelImpl$special$$inlined$map$1 stackedMobileIconViewModelImpl$special$$inlined$map$13 = new StackedMobileIconViewModelImpl$special$$inlined$map$1(2);
        stackedMobileIconViewModelImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = channelFlowTransformLatestFlowIfIconIsVisible3;
        VarHandle.storeStoreFence();
        this.activityContainerVisible$delegate = hydrator.hydratedStateOf("activityContainerVisible", bool, stackedMobileIconViewModelImpl$special$$inlined$map$13);
        StackedMobileIconViewModelImpl$special$$inlined$map$4 stackedMobileIconViewModelImpl$special$$inlined$map$4 = new StackedMobileIconViewModelImpl$special$$inlined$map$4(i);
        stackedMobileIconViewModelImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        stackedMobileIconViewModelImpl$special$$inlined$map$4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mobileContext$delegate = hydrator.hydratedStateOf("mobileContext", null, flowIfIconIsVisible(stackedMobileIconViewModelImpl$special$$inlined$map$4));
        this.roaming$delegate = hydrator.hydratedStateOf("isRoaming", bool, FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$7(this, null)));
        this.isIconVisible$delegate = hydrator.hydratedStateOf("isIconVisible", bool, DiffableExtensionsKt.logDiffsForTable((Flow) flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2, tableLogBuffer, "", "isIconVisible", false));
    }

    public final ChannelFlowTransformLatest flowIfIconIsVisible(Flow flow) {
        return FlowKt.transformLatest(this._isIconVisible, new StackedMobileIconViewModelImpl$flowIfIconIsVisible$$inlined$flatMapLatest$1(null, flow));
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final boolean getActivityContainerVisible() {
        return ((Boolean) this.activityContainerVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final boolean getActivityInVisible() {
        return ((Boolean) this.activityInVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final boolean getActivityOutVisible() {
        return ((Boolean) this.activityOutVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final String getContentDescription() {
        return (String) this.contentDescription$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final DualSim getDualSim() {
        return (DualSim) this.dualSim$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final Context getMobileContext() {
        return (Context) this.mobileContext$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final Icon.Resource getNetworkTypeIcon() {
        return (Icon.Resource) this.networkTypeIcon$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final boolean getRoaming() {
        return ((Boolean) this.roaming$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$onActivated$1 r0 = (com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$onActivated$1 r0 = new com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            com.android.systemui.lifecycle.Hydrator r4 = r4.hydrator
            r4.activate(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
