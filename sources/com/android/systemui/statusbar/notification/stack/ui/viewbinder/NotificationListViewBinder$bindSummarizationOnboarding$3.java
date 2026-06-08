package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationListViewBinder$bindSummarizationOnboarding$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ SummarizationOnboardingViewModel $summarizationViewModel;
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NotificationListViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationListViewBinder$bindSummarizationOnboarding$3(NotificationListViewBinder notificationListViewBinder, SummarizationOnboardingViewModel summarizationOnboardingViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationListViewBinder;
        this.$summarizationViewModel = summarizationOnboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$bindSummarizationOnboarding$3 notificationListViewBinder$bindSummarizationOnboarding$3 = new NotificationListViewBinder$bindSummarizationOnboarding$3(this.this$0, this.$summarizationViewModel, continuation);
        notificationListViewBinder$bindSummarizationOnboarding$3.L$0 = obj;
        return notificationListViewBinder$bindSummarizationOnboarding$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationListViewBinder$bindSummarizationOnboarding$3) create((OnboardingAffordanceView) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OnboardingAffordanceView onboardingAffordanceView = (OnboardingAffordanceView) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.summarizationOnboardingMgr.setOnboardingAffordanceView(onboardingAffordanceView);
            if (onboardingAffordanceView != null) {
                NotificationListViewBinder notificationListViewBinder = this.this$0;
                SummarizationOnboardingViewModel summarizationOnboardingViewModel = this.$summarizationViewModel;
                SummarizationOnboardingViewBinder summarizationOnboardingViewBinder = (SummarizationOnboardingViewBinder) notificationListViewBinder.summarizationOnboardingBinder.get();
                this.L$0 = null;
                this.L$1 = null;
                this.I$0 = 0;
                this.label = 1;
                summarizationOnboardingViewBinder.bind(summarizationOnboardingViewModel, onboardingAffordanceView, this);
                return coroutineSingletons;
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
