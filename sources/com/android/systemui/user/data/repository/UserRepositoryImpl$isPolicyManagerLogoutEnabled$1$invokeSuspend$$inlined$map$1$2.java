package com.android.systemui.user.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ UserRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            com.android.systemui.user.data.repository.UserRepositoryImpl r0 = r5.this$0
            boolean r1 = r7 instanceof com.android.systemui.user.data.repository.UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r7
            com.android.systemui.user.data.repository.UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2$1 r1 = (com.android.systemui.user.data.repository.UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.user.data.repository.UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2$1 r1 = new com.android.systemui.user.data.repository.UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2$1
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            java.lang.Object r5 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            java.lang.Object r5 = r1.L$1
            com.android.systemui.user.data.repository.UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2$1 r5 = (com.android.systemui.user.data.repository.UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2.AnonymousClass1) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6c
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
            kotlin.Unit r6 = (kotlin.Unit) r6
            android.app.admin.DevicePolicyManager r6 = r0.devicePolicyManager
            boolean r6 = r6.isLogoutEnabled()
            r7 = 0
            if (r6 == 0) goto L53
            android.app.admin.DevicePolicyManager r6 = r0.devicePolicyManager
            android.os.UserHandle r6 = r6.getLogoutUser()
            if (r6 == 0) goto L53
            r6 = r4
            goto L54
        L53:
            r6 = r7
        L54:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r0 = 0
            r1.L$0 = r0
            r1.L$1 = r0
            r1.L$2 = r0
            r1.L$3 = r0
            r1.I$0 = r7
            r1.label = r4
            java.lang.Object r5 = r5.emit(r6, r1)
            if (r5 != r2) goto L6c
            return r2
        L6c:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
