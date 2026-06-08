package com.android.systemui.screencapture;

import android.view.Display;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.display.data.repository.FocusedDisplayRepositoryImpl;
import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureStartable$observeUiState$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ScreenCaptureType $type;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ScreenCaptureStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureStartable$observeUiState$1(ScreenCaptureStartable screenCaptureStartable, ScreenCaptureType screenCaptureType, Continuation continuation) {
        super(3, continuation);
        this.this$0 = screenCaptureStartable;
        this.$type = screenCaptureType;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenCaptureStartable$observeUiState$1 screenCaptureStartable$observeUiState$1 = new ScreenCaptureStartable$observeUiState$1(this.this$0, this.$type, (Continuation) obj3);
        screenCaptureStartable$observeUiState$1.L$0 = (ScreenCaptureUiState) obj;
        screenCaptureStartable$observeUiState$1.L$1 = (ScreenCaptureComponent) obj2;
        Unit unit = Unit.INSTANCE;
        screenCaptureStartable$observeUiState$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenCaptureUiState screenCaptureUiState = (ScreenCaptureUiState) this.L$0;
        ScreenCaptureComponent screenCaptureComponent = (ScreenCaptureComponent) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (screenCaptureUiState instanceof ScreenCaptureUiState.Visible) {
            int iIntValue = ((Number) ((FocusedDisplayRepositoryImpl) this.this$0.focusedDisplayRepository).focusedDisplayId.$$delegate_0.getValue()).intValue();
            Display display = this.this$0.displayRepository.displayRepositoryFromLib.getDisplay(iIntValue);
            if (display == null) {
                InvocationLightsView$$ExternalSyntheticOutline0.m(iIntValue, "Couldn't find display for id=", "ScreenCapture");
                this.this$0.screenCaptureUiInteractor.hide(this.$type);
            } else {
                screenCaptureComponent.screenCaptureUiFactory().create(display, ((ScreenCaptureUiState.Visible) screenCaptureUiState).parameters.screenCaptureType).attachWindow();
            }
        }
        return Unit.INSTANCE;
    }
}
