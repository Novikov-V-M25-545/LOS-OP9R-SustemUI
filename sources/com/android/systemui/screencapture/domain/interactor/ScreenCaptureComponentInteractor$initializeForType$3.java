package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureComponentInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureComponentInteractor$initializeForType$3 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ScreenCaptureComponentInteractor$initializeForType$3 screenCaptureComponentInteractor$initializeForType$3 = new ScreenCaptureComponentInteractor$initializeForType$3(3, (Continuation) obj3);
        screenCaptureComponentInteractor$initializeForType$3.L$0 = (ScreenCaptureUiState) obj;
        screenCaptureComponentInteractor$initializeForType$3.Z$0 = zBooleanValue;
        return screenCaptureComponentInteractor$initializeForType$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenCaptureUiState screenCaptureUiState = (ScreenCaptureUiState) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ScreenCaptureComponentInteractor.CapturingContext capturingContext = new ScreenCaptureComponentInteractor.CapturingContext();
        capturingContext.uiState = screenCaptureUiState;
        capturingContext.isCapturing = z;
        VarHandle.storeStoreFence();
        return capturingContext;
    }
}
