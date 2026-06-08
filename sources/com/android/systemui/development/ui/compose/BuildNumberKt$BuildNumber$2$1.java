package com.android.systemui.development.ui.compose;

import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import com.android.systemui.development.ui.viewmodel.BuildNumberViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BuildNumberKt$BuildNumber$2$1 implements PointerInputEventHandler {
    public /* synthetic */ HapticFeedback $haptics;
    public /* synthetic */ BuildNumberViewModel $viewModel;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        HapticFeedback hapticFeedback = this.$haptics;
        BuildNumberViewModel buildNumberViewModel = this.$viewModel;
        BuildNumberKt$$ExternalSyntheticLambda0 buildNumberKt$$ExternalSyntheticLambda0 = new BuildNumberKt$$ExternalSyntheticLambda0(1);
        buildNumberKt$$ExternalSyntheticLambda0.f$0 = hapticFeedback;
        buildNumberKt$$ExternalSyntheticLambda0.f$1 = buildNumberViewModel;
        VarHandle.storeStoreFence();
        Object objDetectLongPressGesture$default = PointerInputScopeExtKt.detectLongPressGesture$default(pointerInputScope, buildNumberKt$$ExternalSyntheticLambda0, continuation);
        return objDetectLongPressGesture$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectLongPressGesture$default : Unit.INSTANCE;
    }
}
