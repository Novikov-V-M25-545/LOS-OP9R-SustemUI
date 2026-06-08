package com.android.systemui.statusbar.notification.stack.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SummarizationOnboardingInteractor$summarizationAvailableAndDisabled$1 extends SuspendLambda implements Function2 {
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ SummarizationOnboardingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummarizationOnboardingInteractor$summarizationAvailableAndDisabled$1(SummarizationOnboardingInteractor summarizationOnboardingInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = summarizationOnboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SummarizationOnboardingInteractor$summarizationAvailableAndDisabled$1 summarizationOnboardingInteractor$summarizationAvailableAndDisabled$1 = new SummarizationOnboardingInteractor$summarizationAvailableAndDisabled$1(this.this$0, continuation);
        summarizationOnboardingInteractor$summarizationAvailableAndDisabled$1.I$0 = ((Number) obj).intValue();
        return summarizationOnboardingInteractor$summarizationAvailableAndDisabled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SummarizationOnboardingInteractor$summarizationAvailableAndDisabled$1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        SummarizationOnboardingInteractor summarizationOnboardingInteractor = this.this$0;
        this.I$0 = i;
        this.label = 1;
        Object objWithContext = BuildersKt.withContext(summarizationOnboardingInteractor.bgDispatcher, new SummarizationOnboardingInteractor$isAvailableAndDisabled$2(summarizationOnboardingInteractor, i, null), this);
        return objWithContext == coroutineSingletons ? coroutineSingletons : objWithContext;
    }
}
