package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalHubKt$UmoLegacy$1$1 implements PointerInputEventHandler {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    public /* synthetic */ CommunalHubKt$UmoLegacy$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
                CommunalHubKt$$ExternalSyntheticLambda27 communalHubKt$$ExternalSyntheticLambda27 = new CommunalHubKt$$ExternalSyntheticLambda27(3);
                communalHubKt$$ExternalSyntheticLambda27.f$0 = baseCommunalViewModel;
                VarHandle.storeStoreFence();
                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures(pointerInputScope, new DragGestureDetectorKt$$ExternalSyntheticLambda1(), new DragGestureDetectorKt$$ExternalSyntheticLambda0(1), new DragGestureDetectorKt$$ExternalSyntheticLambda0(1), communalHubKt$$ExternalSyntheticLambda27, continuation);
                return objDetectHorizontalDragGestures == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectHorizontalDragGestures : unit;
            case 1:
                Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(continuation, new CommunalHubKt$CommunalHub$4$1$1(this.$viewModel, null));
                return objAwaitPointerEventScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitPointerEventScope : unit;
            default:
                BaseCommunalViewModel baseCommunalViewModel2 = this.$viewModel;
                CommunalHubKt$WidgetContent$3$1$1 communalHubKt$WidgetContent$3$1$1 = new CommunalHubKt$WidgetContent$3$1$1(0);
                communalHubKt$WidgetContent$3$1$1.$viewModel = baseCommunalViewModel2;
                VarHandle.storeStoreFence();
                Object objObserveTaps$default = PointerInputScopeExtKt.observeTaps$default(pointerInputScope, communalHubKt$WidgetContent$3$1$1, continuation, 1);
                return objObserveTaps$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objObserveTaps$default : unit;
        }
    }
}
