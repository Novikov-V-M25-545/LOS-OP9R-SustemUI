package com.android.systemui.statusbar.notification.stack.domain.interactor;

import android.content.SharedPreferences;
import com.android.systemui.util.kotlin.SharedPreferencesExt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SummarizationOnboardingInteractor$onboardingUnseen$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SummarizationOnboardingInteractor$onboardingUnseen$1 summarizationOnboardingInteractor$onboardingUnseen$1 = new SummarizationOnboardingInteractor$onboardingUnseen$1(2, continuation);
        summarizationOnboardingInteractor$onboardingUnseen$1.L$0 = obj;
        return summarizationOnboardingInteractor$onboardingUnseen$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SummarizationOnboardingInteractor$onboardingUnseen$1) create((SharedPreferences) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowObserveBoolean;
        SharedPreferences sharedPreferences = (SharedPreferences) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return (sharedPreferences == null || (flowObserveBoolean = SharedPreferencesExt.observeBoolean(sharedPreferences, "show_summarization_onboarding")) == null) ? FlowKt.flowOf(Boolean.FALSE) : flowObserveBoolean;
    }
}
