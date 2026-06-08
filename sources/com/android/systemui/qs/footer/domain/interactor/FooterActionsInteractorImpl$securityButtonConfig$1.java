package com.android.systemui.qs.footer.domain.interactor;

import com.android.systemui.security.data.model.SecurityModel;
import com.android.systemui.supervision.data.model.SupervisionModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FooterActionsInteractorImpl$securityButtonConfig$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ CoroutineDispatcher $bgDispatcher;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ FooterActionsInteractorImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl$securityButtonConfig$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SecurityModel $security;
        final /* synthetic */ SupervisionModel $supervision;
        int label;
        final /* synthetic */ FooterActionsInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FooterActionsInteractorImpl footerActionsInteractorImpl, SecurityModel securityModel, SupervisionModel supervisionModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = footerActionsInteractorImpl;
            this.$security = securityModel;
            this.$supervision = supervisionModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$security, this.$supervision, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:81:0x016f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 646
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl$securityButtonConfig$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FooterActionsInteractorImpl$securityButtonConfig$1(CoroutineDispatcher coroutineDispatcher, FooterActionsInteractorImpl footerActionsInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.$bgDispatcher = coroutineDispatcher;
        this.this$0 = footerActionsInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FooterActionsInteractorImpl$securityButtonConfig$1 footerActionsInteractorImpl$securityButtonConfig$1 = new FooterActionsInteractorImpl$securityButtonConfig$1(this.$bgDispatcher, this.this$0, (Continuation) obj3);
        footerActionsInteractorImpl$securityButtonConfig$1.L$0 = (SecurityModel) obj;
        footerActionsInteractorImpl$securityButtonConfig$1.L$1 = (SupervisionModel) obj2;
        return footerActionsInteractorImpl$securityButtonConfig$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        SecurityModel securityModel = (SecurityModel) this.L$0;
        SupervisionModel supervisionModel = (SupervisionModel) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineDispatcher coroutineDispatcher = this.$bgDispatcher;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, securityModel, supervisionModel, null);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this);
        return objWithContext == coroutineSingletons ? coroutineSingletons : objWithContext;
    }
}
