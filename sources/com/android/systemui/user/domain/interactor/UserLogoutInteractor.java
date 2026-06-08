package com.android.systemui.user.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserLogoutInteractor {
    public final CoroutineScope applicationScope;
    public final ReadonlyStateFlow isLogoutEnabled;
    public final ReadonlyStateFlow isLogoutToSystemUserEnabled;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserLogoutInteractor$logOut$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserLogoutInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
        
            if (r5.logOutWithPolicyManager(r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        
            if (r5.logOutWithUserManager(r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L5e
            L19:
                kotlin.ResultKt.throwOnFailure(r5)
                com.android.systemui.user.domain.interactor.UserLogoutInteractor r5 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.this
                com.android.systemui.user.data.repository.UserRepositoryImpl r5 = r5.userRepository
                kotlinx.coroutines.flow.ReadonlyStateFlow r5 = r5.isPolicyManagerLogoutEnabled
                kotlinx.coroutines.flow.StateFlow r5 = r5.$$delegate_0
                java.lang.Object r5 = r5.getValue()
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L3d
                com.android.systemui.user.domain.interactor.UserLogoutInteractor r5 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.this
                com.android.systemui.user.data.repository.UserRepositoryImpl r5 = r5.userRepository
                r4.label = r3
                java.lang.Object r4 = r5.logOutWithPolicyManager(r4)
                if (r4 != r0) goto L5e
                goto L5d
            L3d:
                com.android.systemui.user.domain.interactor.UserLogoutInteractor r5 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.this
                com.android.systemui.user.data.repository.UserRepositoryImpl r5 = r5.userRepository
                kotlinx.coroutines.flow.ReadonlyStateFlow r5 = r5.isUserManagerLogoutEnabled
                kotlinx.coroutines.flow.StateFlow r5 = r5.$$delegate_0
                java.lang.Object r5 = r5.getValue()
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L5e
                com.android.systemui.user.domain.interactor.UserLogoutInteractor r5 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.this
                com.android.systemui.user.data.repository.UserRepositoryImpl r5 = r5.userRepository
                r4.label = r2
                java.lang.Object r4 = r5.logOutWithUserManager(r4)
                if (r4 != r0) goto L5e
            L5d:
                return r0
            L5e:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserLogoutInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public UserLogoutInteractor(UserRepositoryImpl userRepositoryImpl, CoroutineScope coroutineScope) {
        this.userRepository = userRepositoryImpl;
        this.applicationScope = coroutineScope;
        ReadonlyStateFlow readonlyStateFlow = userRepositoryImpl.isPolicyManagerLogoutEnabled;
        ReadonlyStateFlow readonlyStateFlow2 = userRepositoryImpl.isUserManagerLogoutEnabled;
        this.isLogoutEnabled = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlow, readonlyStateFlow2, UserLogoutInteractor$isLogoutEnabled$1.INSTANCE), coroutineScope, SharingStarted.Companion.Eagerly, Boolean.FALSE);
        this.isLogoutToSystemUserEnabled = readonlyStateFlow2;
    }

    public final void logOut() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
