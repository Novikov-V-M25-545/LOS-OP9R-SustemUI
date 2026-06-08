package com.android.app.displaylib;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayRepositoryImpl$special$$inlined$map$5$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ DisplayRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2$1, reason: invalid class name */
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
            return DisplayRepositoryImpl$special$$inlined$map$5$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            com.android.app.displaylib.DisplayRepositoryImpl r0 = r7.this$0
            boolean r1 = r9 instanceof com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r9
            com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2$1 r1 = (com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2$1 r1 = new com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2$1
            r1.<init>(r9)
        L1a:
            java.lang.Object r9 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            java.lang.Object r7 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            java.lang.Object r7 = r1.L$1
            com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2$1 r7 = (com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2.AnonymousClass1) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L97
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
            java.lang.Integer r8 = (java.lang.Integer) r8
            r9 = 0
            if (r8 == 0) goto L82
            int r8 = r8.intValue()
            android.view.Display r3 = r0.getDisplay(r8)
            if (r3 != 0) goto L53
            android.hardware.display.DisplayManager r3 = r0.displayManager
            android.view.Display r3 = r3.getDisplay(r8)
        L53:
            if (r3 == 0) goto L82
            java.lang.String r3 = r3.getUniqueId()
            if (r3 != 0) goto L5c
            goto L82
        L5c:
            android.hardware.display.DisplayManager r5 = r0.displayManager
            int r5 = r5.getExternalDisplayConnectionPreference(r3)
            com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1 r6 = new com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1
            r6.<init>()
            r6.$id = r8
            r6.this$0 = r0
            r6.$uniqueId = r3
            r6.id = r8
            if (r5 == r4) goto L7a
            r8 = 2
            if (r5 == r8) goto L77
            com.android.app.displaylib.ExternalDisplayConnectionType r8 = com.android.app.displaylib.ExternalDisplayConnectionType.NOT_SPECIFIED
            goto L7c
        L77:
            com.android.app.displaylib.ExternalDisplayConnectionType r8 = com.android.app.displaylib.ExternalDisplayConnectionType.MIRROR
            goto L7c
        L7a:
            com.android.app.displaylib.ExternalDisplayConnectionType r8 = com.android.app.displaylib.ExternalDisplayConnectionType.DESKTOP
        L7c:
            r6.connectionType = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L83
        L82:
            r6 = r9
        L83:
            r1.L$0 = r9
            r1.L$1 = r9
            r1.L$2 = r9
            r1.L$3 = r9
            r8 = 0
            r1.I$0 = r8
            r1.label = r4
            java.lang.Object r7 = r7.emit(r6, r1)
            if (r7 != r2) goto L97
            return r2
        L97:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplayRepositoryImpl$special$$inlined$map$5$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
