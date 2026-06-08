package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UpdatableAnimationState {
    public static final AnimationVector1D ZeroVector = new AnimationVector1D(0.0f);
    public boolean isRunning;
    public long lastFrameTime;
    public AnimationVector1D lastVelocity;
    public float value;
    public VectorizedAnimationSpec vectorizedSpec;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UpdatableAnimationState.this.animateToZero(null, null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
    
        if (androidx.compose.runtime.MonotonicFrameClockKt.getMonotonicFrameClock(r0.getContext()).withFrameNanos(r0, r15) == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077 A[Catch: all -> 0x0035, PHI: r13 r14 r15
  0x0077: PHI (r13v4 float) = (r13v2 float), (r13v5 float) binds: [B:29:0x0071, B:37:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x0077: PHI (r14v7 kotlin.jvm.functions.Function1) = (r14v1 kotlin.jvm.functions.Function1), (r14v8 kotlin.jvm.functions.Function1) binds: [B:29:0x0071, B:37:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x0077: PHI (r15v16 kotlin.jvm.functions.Function0) = (r15v8 kotlin.jvm.functions.Function0), (r15v17 kotlin.jvm.functions.Function0) binds: [B:29:0x0071, B:37:0x00b0] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:45:0x00e0, B:20:0x004a, B:36:0x00ab, B:30:0x0077, B:39:0x00b3, B:42:0x00be, B:33:0x0086), top: B:50:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:45:0x00e0, B:20:0x004a, B:36:0x00ab, B:30:0x0077, B:39:0x00b3, B:42:0x00be, B:33:0x0086), top: B:50:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:45:0x00e0, B:20:0x004a, B:36:0x00ab, B:30:0x0077, B:39:0x00b3, B:42:0x00be, B:33:0x0086), top: B:50:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a8 -> B:36:0x00ab). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object animateToZero(androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1$$ExternalSyntheticLambda0 r13, androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1$$ExternalSyntheticLambda1 r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero(androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1$$ExternalSyntheticLambda0, androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1$$ExternalSyntheticLambda1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
