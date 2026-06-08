package com.android.systemui.communal.domain.interactor;

import android.content.pm.UserInfo;
import com.android.systemui.communal.data.repository.CommunalPrefsRepositoryImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalPrefsInteractor$setHubOnboardingDismissed$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ UserInfo $user;
    int label;
    final /* synthetic */ CommunalPrefsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalPrefsInteractor$setHubOnboardingDismissed$1(CommunalPrefsInteractor communalPrefsInteractor, UserInfo userInfo, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalPrefsInteractor;
        this.$user = userInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalPrefsInteractor$setHubOnboardingDismissed$1(this.this$0, this.$user, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalPrefsInteractor$setHubOnboardingDismissed$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        CommunalPrefsRepositoryImpl communalPrefsRepositoryImpl = this.this$0.repository;
        UserInfo userInfo = this.$user;
        this.label = 1;
        Object booleanKeyValueForUser = communalPrefsRepositoryImpl.setBooleanKeyValueForUser(userInfo, "hub_onboarding_dismissed", "Dismissed hub onboarding", this);
        if (booleanKeyValueForUser != coroutineSingletons) {
            booleanKeyValueForUser = unit;
        }
        return booleanKeyValueForUser == coroutineSingletons ? coroutineSingletons : unit;
    }
}
