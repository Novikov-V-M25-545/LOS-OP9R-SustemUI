package com.android.systemui.common.ui.view;

import android.os.Handler;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.TrackTracer;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerUtilsImpl {
    public static final ChoreographerUtilsImpl INSTANCE = new ChoreographerUtilsImpl();
    public static final TrackTracer t = new TrackTracer("ChoreographerUtils", 6);

    /* JADX INFO: renamed from: com.android.systemui.common.ui.view.ChoreographerUtilsImpl$waitUntilNextDoFrameDone$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ChoreographerUtilsImpl.this.waitUntilNextDoFrameDone(null, this);
        }
    }

    public static Object waitUntilNextDoFrameDoneTraced(View view, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1 choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1 = new ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1();
        choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1.$view = view;
        choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1.$cont = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1 choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1 = new ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1();
        choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1.$cont = cancellableContinuationImpl;
        choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1.$frameCallback = choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1;
        VarHandle.storeStoreFence();
        if (view.getHandler().getLooper().isCurrentThread()) {
            choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1.invoke();
        } else {
            Handler handler = view.getHandler();
            ChoreographerUtilsImpl$sam$java_lang_Runnable$0 choreographerUtilsImpl$sam$java_lang_Runnable$0 = new ChoreographerUtilsImpl$sam$java_lang_Runnable$0(0);
            choreographerUtilsImpl$sam$java_lang_Runnable$0.function = choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(choreographerUtilsImpl$sam$java_lang_Runnable$0);
        }
        Object result = cancellableContinuationImpl.getResult();
        return result == CoroutineSingletons.COROUTINE_SUSPENDED ? result : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object waitUntilNextDoFrameDone(android.view.View r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.common.ui.view.ChoreographerUtilsImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.common.ui.view.ChoreographerUtilsImpl$waitUntilNextDoFrameDone$1 r0 = (com.android.systemui.common.ui.view.ChoreographerUtilsImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.common.ui.view.ChoreographerUtilsImpl$waitUntilNextDoFrameDone$1 r0 = new com.android.systemui.common.ui.view.ChoreographerUtilsImpl$waitUntilNextDoFrameDone$1
            r0.<init>(r8)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L49
            if (r1 != r2) goto L41
            int r7 = r0.I$2
            long r1 = r0.J$0
            java.lang.Object r8 = r0.L$4
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r8 = r0.L$3
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r3 = r0.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r0.L$1
            com.android.app.tracing.coroutines.TrackTracer r3 = (com.android.app.tracing.coroutines.TrackTracer) r3
            java.lang.Object r0 = r0.L$0
            android.view.View r0 = (android.view.View) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L3f
            goto L85
        L3f:
            r6 = move-exception
            goto L90
        L41:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L49:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.app.tracing.coroutines.TrackTracer r6 = com.android.systemui.common.ui.view.ChoreographerUtilsImpl.t
            r6.getClass()
            java.lang.String r6 = r6.trackName
            java.util.concurrent.ThreadLocalRandom r1 = java.util.concurrent.ThreadLocalRandom.current()
            int r1 = r1.nextInt()
            r3 = 4096(0x1000, double:2.0237E-320)
            java.lang.String r5 = "waitUntilNextDoFrameDone"
            android.os.Trace.asyncTraceForTrackBegin(r3, r6, r5, r1)
            r5 = 0
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L8b
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L8b
            r0.L$2 = r5     // Catch: java.lang.Throwable -> L8b
            r0.L$3 = r6     // Catch: java.lang.Throwable -> L8b
            r0.L$4 = r5     // Catch: java.lang.Throwable -> L8b
            r5 = 0
            r0.I$0 = r5     // Catch: java.lang.Throwable -> L8b
            r0.J$0 = r3     // Catch: java.lang.Throwable -> L8b
            r0.I$1 = r5     // Catch: java.lang.Throwable -> L8b
            r0.I$2 = r1     // Catch: java.lang.Throwable -> L8b
            r0.I$3 = r5     // Catch: java.lang.Throwable -> L8b
            r0.label = r2     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r7 = waitUntilNextDoFrameDoneTraced(r7, r0)     // Catch: java.lang.Throwable -> L8b
            if (r7 != r8) goto L82
            return r8
        L82:
            r8 = r6
            r7 = r1
            r1 = r3
        L85:
            android.os.Trace.asyncTraceForTrackEnd(r1, r8, r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L8b:
            r7 = move-exception
            r8 = r6
            r6 = r7
            r7 = r1
            r1 = r3
        L90:
            android.os.Trace.asyncTraceForTrackEnd(r1, r8, r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.view.ChoreographerUtilsImpl.waitUntilNextDoFrameDone(android.view.View, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
