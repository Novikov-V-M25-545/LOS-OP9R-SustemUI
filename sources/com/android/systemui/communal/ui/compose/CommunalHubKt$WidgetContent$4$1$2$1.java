package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalHubKt$WidgetContent$4$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalHubKt$WidgetContent$4$1$2$1(ResizeableItemFrameViewModel resizeableItemFrameViewModel, Continuation continuation) {
        super(2, continuation);
        this.$resizeableItemFrameViewModel = resizeableItemFrameViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalHubKt$WidgetContent$4$1$2$1(this.$resizeableItemFrameViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalHubKt$WidgetContent$4$1$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer nextAnchor;
        Integer nextAnchor2;
        Object objSnapTo;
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
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.$resizeableItemFrameViewModel;
        this.label = 1;
        AnchoredDraggableState anchoredDraggableState = resizeableItemFrameViewModel.topDragState;
        AnchoredDraggableState anchoredDraggableState2 = resizeableItemFrameViewModel.bottomDragState;
        if ((ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState2, false) == null && ResizeableItemFrameViewModel.getNextAnchor(resizeableItemFrameViewModel.topDragState, true) == null) || ((nextAnchor = ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState2, false)) == null ? (nextAnchor2 = ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState, true)) == null || (objSnapTo = AnchoredDraggableKt.snapTo(anchoredDraggableState, new Integer(nextAnchor2.intValue()), this)) != coroutineSingletons : (objSnapTo = AnchoredDraggableKt.snapTo(anchoredDraggableState2, nextAnchor, this)) != coroutineSingletons)) {
            objSnapTo = unit;
        }
        return objSnapTo == coroutineSingletons ? coroutineSingletons : unit;
    }
}
