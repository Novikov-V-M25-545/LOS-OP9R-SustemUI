package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCardGutsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaKt$CardGuts$1$1 implements PointerInputEventHandler {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $viewModel;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                MediaCardGutsViewModel mediaCardGutsViewModel = (MediaCardGutsViewModel) this.$viewModel;
                MediaKt$$ExternalSyntheticLambda56 mediaKt$$ExternalSyntheticLambda56 = new MediaKt$$ExternalSyntheticLambda56(2);
                mediaKt$$ExternalSyntheticLambda56.f$0 = mediaCardGutsViewModel;
                VarHandle.storeStoreFence();
                Object objDetectLongPressGesture$default = PointerInputScopeExtKt.detectLongPressGesture$default(pointerInputScope, mediaKt$$ExternalSyntheticLambda56, continuation);
                return objDetectLongPressGesture$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectLongPressGesture$default : unit;
            default:
                Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(continuation, new MediaKt$Navigation$1$1$2$1$1((MediaKt$Navigation$1$1$sliderDragDelta$1$1) this.$viewModel, null));
                return objAwaitPointerEventScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitPointerEventScope : unit;
        }
    }
}
