package com.android.systemui.scene.domain.interactor;

import com.android.systemui.scene.data.repository.DualShadeEducationRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DualShadeEducationInteractor$hydrateRepository$2 extends SuspendLambda implements Function2 {
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ DualShadeEducationInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DualShadeEducationInteractor$hydrateRepository$2(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dualShadeEducationInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DualShadeEducationInteractor$hydrateRepository$2 dualShadeEducationInteractor$hydrateRepository$2 = new DualShadeEducationInteractor$hydrateRepository$2(this.this$0, continuation);
        dualShadeEducationInteractor$hydrateRepository$2.I$0 = ((Number) obj).intValue();
        return dualShadeEducationInteractor$hydrateRepository$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DualShadeEducationInteractor$hydrateRepository$2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DualShadeEducationRepository dualShadeEducationRepository = this.this$0.repository;
            this.I$0 = i;
            this.label = 1;
            if (dualShadeEducationRepository.activateFor(i, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
