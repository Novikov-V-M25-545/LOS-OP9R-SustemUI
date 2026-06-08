package com.android.systemui.lifecycle;

import androidx.constraintlayout.widget.ConstraintSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ExclusiveActivatable implements Activatable {
    public final AtomicBoolean _isActive = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.ExclusiveActivatable$activate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            ExclusiveActivatable.this.activate(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // com.android.systemui.lifecycle.Activatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void activate(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.android.systemui.lifecycle.ExclusiveActivatable.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.lifecycle.ExclusiveActivatable$activate$1 r0 = (com.android.systemui.lifecycle.ExclusiveActivatable.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.ExclusiveActivatable$activate$1 r0 = new com.android.systemui.lifecycle.ExclusiveActivatable$activate$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L4d
            if (r2 == r6) goto L47
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L32
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            java.lang.Object r7 = r0.L$0
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7c
        L3a:
            boolean r2 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L45
            kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L45
            r8.<init>()     // Catch: java.lang.Throwable -> L45
            throw r8     // Catch: java.lang.Throwable -> L45
        L45:
            r8 = move-exception
            goto L6b
        L47:
            boolean r2 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L45
            goto L63
        L4d:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.concurrent.atomic.AtomicBoolean r8 = r7._isActive
            boolean r2 = r8.compareAndSet(r3, r6)
            if (r2 == 0) goto L7d
            r0.Z$0 = r2     // Catch: java.lang.Throwable -> L45
            r0.label = r6     // Catch: java.lang.Throwable -> L45
            java.lang.Object r8 = r7.onActivated(r0)     // Catch: java.lang.Throwable -> L45
            if (r8 != r1) goto L63
            goto L7a
        L63:
            r0.Z$0 = r2     // Catch: java.lang.Throwable -> L45
            r0.label = r5     // Catch: java.lang.Throwable -> L45
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L45
            return
        L6b:
            java.util.concurrent.atomic.AtomicBoolean r7 = r7._isActive
            r7.set(r3)
            r0.L$0 = r8
            r0.Z$0 = r2
            r0.label = r4
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            if (r7 != r1) goto L7b
        L7a:
            return
        L7b:
            r7 = r8
        L7c:
            throw r7
        L7d:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Cannot activate an already active ExclusiveActivatable! "
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.ExclusiveActivatable.activate(kotlin.coroutines.Continuation):void");
    }

    public abstract Object onActivated(Continuation continuation);
}
