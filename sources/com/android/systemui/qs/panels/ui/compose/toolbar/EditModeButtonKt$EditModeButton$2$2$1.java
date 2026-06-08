package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.material3.TooltipState;
import androidx.compose.material3.TooltipStateImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EditModeButtonKt$EditModeButton$2$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isVisible;
    final /* synthetic */ TooltipState $tooltipState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditModeButtonKt$EditModeButton$2$2$1(boolean z, TooltipState tooltipState, Continuation continuation) {
        super(2, continuation);
        this.$isVisible = z;
        this.$tooltipState = tooltipState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditModeButtonKt$EditModeButton$2$2$1(this.$isVisible, this.$tooltipState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EditModeButtonKt$EditModeButton$2$2$1 editModeButtonKt$EditModeButton$2$2$1 = (EditModeButtonKt$EditModeButton$2$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        editModeButtonKt$EditModeButton$2$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$isVisible && ((TooltipStateImpl) this.$tooltipState).isVisible()) {
            ((TooltipStateImpl) this.$tooltipState).dismiss();
        }
        return Unit.INSTANCE;
    }
}
