package com.android.systemui.screencapture.ui;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureUi$onAttach$2$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $parametersState$delegate;
    final /* synthetic */ ScreenCaptureUiViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureUi$onAttach$2$1$1$1(ScreenCaptureUiViewModel screenCaptureUiViewModel, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = screenCaptureUiViewModel;
        this.$parametersState$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureUi$onAttach$2$1$1$1(this.$viewModel, this.$parametersState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScreenCaptureUi$onAttach$2$1$1$1 screenCaptureUi$onAttach$2$1$1$1 = (ScreenCaptureUi$onAttach$2$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        screenCaptureUi$onAttach$2$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ScreenCaptureUiState screenCaptureUiState = (ScreenCaptureUiState) this.$viewModel.state$delegate.getValue();
        ScreenCaptureUiState.Visible visible = screenCaptureUiState instanceof ScreenCaptureUiState.Visible ? (ScreenCaptureUiState.Visible) screenCaptureUiState : null;
        if (visible != null) {
            this.$parametersState$delegate.setValue(visible.parameters);
        }
        return Unit.INSTANCE;
    }
}
