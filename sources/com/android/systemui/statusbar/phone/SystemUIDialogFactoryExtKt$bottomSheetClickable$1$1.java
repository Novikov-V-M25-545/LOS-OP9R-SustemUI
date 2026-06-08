package com.android.systemui.statusbar.phone;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemUIDialogFactoryExtKt$bottomSheetClickable$1$1 implements PointerInputEventHandler {
    public /* synthetic */ Function0 $onClick;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Function0 function0 = this.$onClick;
        SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda3 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda3 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda3(2);
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda3.f$0 = function0;
        VarHandle.storeStoreFence();
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, systemUIDialogFactoryExtKt$$ExternalSyntheticLambda3, continuation, 7);
        return objDetectTapGestures$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
