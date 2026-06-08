package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$$ExternalSyntheticLambda0;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$$ExternalSyntheticLambda4;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$special$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalHubKt$CommunalHubLazyGrid$2$4$resizeableItemFrameViewModel$1$1 implements Function0 {
    public static final CommunalHubKt$CommunalHubLazyGrid$2$4$resizeableItemFrameViewModel$1$1 INSTANCE = new CommunalHubKt$CommunalHubLazyGrid$2$4$resizeableItemFrameViewModel$1$1();

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = new ResizeableItemFrameViewModel();
        resizeableItemFrameViewModel.gridLayoutInfo = StateFlowKt.MutableStateFlow(null);
        resizeableItemFrameViewModel.topDragState = new AnchoredDraggableState(AnchoredDraggableKt.DraggableAnchors(new ResizeableItemFrameViewModel$$ExternalSyntheticLambda0(1)));
        resizeableItemFrameViewModel.bottomDragState = new AnchoredDraggableState(AnchoredDraggableKt.DraggableAnchors(new ResizeableItemFrameViewModel$$ExternalSyntheticLambda0(2)));
        ResizeableItemFrameViewModel$$ExternalSyntheticLambda4 resizeableItemFrameViewModel$$ExternalSyntheticLambda4 = new ResizeableItemFrameViewModel$$ExternalSyntheticLambda4(0);
        resizeableItemFrameViewModel$$ExternalSyntheticLambda4.f$0 = resizeableItemFrameViewModel;
        VarHandle.storeStoreFence();
        SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(resizeableItemFrameViewModel$$ExternalSyntheticLambda4);
        ResizeableItemFrameViewModel$special$$inlined$map$1 resizeableItemFrameViewModel$special$$inlined$map$1 = new ResizeableItemFrameViewModel$special$$inlined$map$1(0);
        resizeableItemFrameViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = safeFlowSnapshotFlow;
        VarHandle.storeStoreFence();
        ResizeableItemFrameViewModel$$ExternalSyntheticLambda4 resizeableItemFrameViewModel$$ExternalSyntheticLambda42 = new ResizeableItemFrameViewModel$$ExternalSyntheticLambda4(1);
        resizeableItemFrameViewModel$$ExternalSyntheticLambda42.f$0 = resizeableItemFrameViewModel;
        VarHandle.storeStoreFence();
        SafeFlow safeFlowSnapshotFlow2 = SnapshotStateKt.snapshotFlow(resizeableItemFrameViewModel$$ExternalSyntheticLambda42);
        ResizeableItemFrameViewModel$special$$inlined$map$1 resizeableItemFrameViewModel$special$$inlined$map$12 = new ResizeableItemFrameViewModel$special$$inlined$map$1(1);
        resizeableItemFrameViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = safeFlowSnapshotFlow2;
        VarHandle.storeStoreFence();
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(resizeableItemFrameViewModel$special$$inlined$map$1, resizeableItemFrameViewModel$special$$inlined$map$12);
        ResizeableItemFrameViewModel$special$$inlined$map$1 resizeableItemFrameViewModel$special$$inlined$map$13 = new ResizeableItemFrameViewModel$special$$inlined$map$1(2);
        resizeableItemFrameViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        VarHandle.storeStoreFence();
        resizeableItemFrameViewModel.resizeInfo = FlowKt.distinctUntilChanged(resizeableItemFrameViewModel$special$$inlined$map$13);
        VarHandle.storeStoreFence();
        return resizeableItemFrameViewModel;
    }
}
