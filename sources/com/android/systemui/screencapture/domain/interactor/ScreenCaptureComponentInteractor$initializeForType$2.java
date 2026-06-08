package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureComponentInteractor$initializeForType$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenCaptureType $type;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenCaptureComponentInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureComponentInteractor$initializeForType$2(ScreenCaptureComponentInteractor screenCaptureComponentInteractor, ScreenCaptureType screenCaptureType, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureComponentInteractor;
        this.$type = screenCaptureType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureComponentInteractor$initializeForType$2 screenCaptureComponentInteractor$initializeForType$2 = new ScreenCaptureComponentInteractor$initializeForType$2(this.this$0, this.$type, continuation);
        screenCaptureComponentInteractor$initializeForType$2.L$0 = obj;
        return screenCaptureComponentInteractor$initializeForType$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureComponentInteractor$initializeForType$2) create((ScreenCaptureUiState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenCaptureUiState screenCaptureUiState = (ScreenCaptureUiState) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (screenCaptureUiState instanceof ScreenCaptureUiState.Visible) {
                ScreenCaptureComponentInteractor screenCaptureComponentInteractor = this.this$0;
                ScreenCaptureComponentRepository screenCaptureComponentRepository = screenCaptureComponentInteractor.repository;
                ScreenCaptureType screenCaptureType = this.$type;
                ScreenCaptureComponentInteractor$initializeForType$2$$ExternalSyntheticLambda0 screenCaptureComponentInteractor$initializeForType$2$$ExternalSyntheticLambda0 = new ScreenCaptureComponentInteractor$initializeForType$2$$ExternalSyntheticLambda0();
                screenCaptureComponentInteractor$initializeForType$2$$ExternalSyntheticLambda0.f$0 = screenCaptureComponentInteractor;
                screenCaptureComponentInteractor$initializeForType$2$$ExternalSyntheticLambda0.f$1 = screenCaptureType;
                screenCaptureComponentInteractor$initializeForType$2$$ExternalSyntheticLambda0.f$2 = screenCaptureUiState;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (screenCaptureComponentRepository.update(screenCaptureType, screenCaptureComponentInteractor$initializeForType$2$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
