package com.android.systemui.user.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserRepositoryImpl$special$$inlined$map$3$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ UserRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserRepositoryImpl$special$$inlined$map$3$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b2, code lost:
    
        if (r8.emit(r9, r1) != r2) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            r8 = this;
            com.android.systemui.user.data.repository.UserRepositoryImpl r0 = r8.this$0
            boolean r1 = r10 instanceof com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r10
            com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2$1 r1 = (com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2$1 r1 = new com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2$1
            r1.<init>(r10)
        L1a:
            java.lang.Object r10 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L58
            if (r3 == r5) goto L3e
            if (r3 != r4) goto L36
            java.lang.Object r8 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
            java.lang.Object r8 = r1.L$1
            com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2$1 r8 = (com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2.AnonymousClass1) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb5
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            int r8 = r1.I$0
            java.lang.Object r9 = r1.L$6
            com.android.systemui.user.data.model.SelectedUserModel r9 = (com.android.systemui.user.data.model.SelectedUserModel) r9
            java.lang.Object r9 = r1.L$5
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            java.lang.Object r9 = r1.L$4
            kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
            java.lang.Object r0 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r0 = r1.L$1
            com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2$1 r0 = (com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2.AnonymousClass1) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L99
        L58:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_unsafeFlow
            com.android.systemui.user.data.model.SelectedUserModel r9 = (com.android.systemui.user.data.model.SelectedUserModel) r9
            android.content.res.Resources r10 = r0.resources
            r3 = 17892020(0x11102b4, float:2.6634233E-38)
            boolean r10 = r10.getBoolean(r3)
            r3 = 0
            if (r10 != 0) goto L6c
            goto L72
        L6c:
            com.android.systemui.user.data.model.SelectionStatus r10 = r9.selectionStatus
            com.android.systemui.user.data.model.SelectionStatus r7 = com.android.systemui.user.data.model.SelectionStatus.SELECTION_COMPLETE
            if (r10 == r7) goto L75
        L72:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            goto L9c
        L75:
            kotlinx.coroutines.CoroutineDispatcher r10 = r0.backgroundDispatcher
            com.android.systemui.user.data.repository.UserRepositoryImpl$isUserManagerLogoutEnabled$1$1 r7 = new com.android.systemui.user.data.repository.UserRepositoryImpl$isUserManagerLogoutEnabled$1$1
            r7.<init>(r0, r9, r6)
            r1.L$0 = r6
            r1.L$1 = r6
            r1.L$2 = r6
            r1.L$3 = r6
            r1.L$4 = r8
            r1.L$5 = r6
            r1.L$6 = r6
            r1.I$0 = r3
            r1.I$1 = r3
            r1.label = r5
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r7, r1)
            if (r10 != r2) goto L97
            goto Lb4
        L97:
            r9 = r8
            r8 = r3
        L99:
            r3 = r8
            r8 = r9
            r9 = r10
        L9c:
            r1.L$0 = r6
            r1.L$1 = r6
            r1.L$2 = r6
            r1.L$3 = r6
            r1.L$4 = r6
            r1.L$5 = r6
            r1.L$6 = r6
            r1.I$0 = r3
            r1.label = r4
            java.lang.Object r8 = r8.emit(r9, r1)
            if (r8 != r2) goto Lb5
        Lb4:
            return r2
        Lb5:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$3$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
