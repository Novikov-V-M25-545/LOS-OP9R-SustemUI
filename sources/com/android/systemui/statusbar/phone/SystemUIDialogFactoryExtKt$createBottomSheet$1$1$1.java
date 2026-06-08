package com.android.systemui.statusbar.phone;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.runtime.State;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SystemUIDialogFactoryExtKt$createBottomSheet$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SystemUIDialog $dialog;
    final /* synthetic */ AnchoredDraggableState $dragState;
    final /* synthetic */ State $isDragged$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemUIDialogFactoryExtKt$createBottomSheet$1$1$1(AnchoredDraggableState anchoredDraggableState, SystemUIDialog systemUIDialog, State state, Continuation continuation) {
        super(2, continuation);
        this.$dragState = anchoredDraggableState;
        this.$dialog = systemUIDialog;
        this.$isDragged$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SystemUIDialogFactoryExtKt$createBottomSheet$1$1$1(this.$dragState, this.$dialog, this.$isDragged$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SystemUIDialogFactoryExtKt$createBottomSheet$1$1$1 systemUIDialogFactoryExtKt$createBottomSheet$1$1$1 = (SystemUIDialogFactoryExtKt$createBottomSheet$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        systemUIDialogFactoryExtKt$createBottomSheet$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!((Boolean) this.$isDragged$delegate.getValue()).booleanValue() && this.$dragState.currentValue$delegate.getValue() == DragAnchors.End) {
            this.$dialog.dismiss();
        }
        return Unit.INSTANCE;
    }
}
