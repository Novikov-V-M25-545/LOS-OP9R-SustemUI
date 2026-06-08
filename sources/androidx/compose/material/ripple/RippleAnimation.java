package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RippleAnimation {
    public Animatable animatedAlpha;
    public Animatable animatedCenterPercent;
    public Animatable animatedRadiusPercent;
    public boolean bounded;
    public ParcelableSnapshotMutableState finishRequested$delegate;
    public CompletableDeferredImpl finishSignalDeferred;
    public ParcelableSnapshotMutableState finishedFadingIn$delegate;
    public Offset origin;
    public float radius;
    public Float startRadius;
    public Offset targetCenter;

    /* JADX INFO: renamed from: androidx.compose.material.ripple.RippleAnimation$animate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return RippleAnimation.this.animate(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object animate(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof androidx.compose.material.ripple.RippleAnimation.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.material.ripple.RippleAnimation$animate$1 r0 = (androidx.compose.material.ripple.RippleAnimation.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material.ripple.RippleAnimation$animate$1 r0 = new androidx.compose.material.ripple.RippleAnimation$animate$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            r7 = 0
            if (r2 == 0) goto L48
            if (r2 == r5) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r9)
            return r6
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.Object r8 = r0.L$0
            androidx.compose.material.ripple.RippleAnimation r8 = (androidx.compose.material.ripple.RippleAnimation) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L73
        L40:
            java.lang.Object r8 = r0.L$0
            androidx.compose.material.ripple.RippleAnimation r8 = (androidx.compose.material.ripple.RippleAnimation) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5f
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.L$0 = r8
            r0.label = r5
            androidx.compose.material.ripple.RippleAnimation$fadeIn$2 r9 = new androidx.compose.material.ripple.RippleAnimation$fadeIn$2
            r9.<init>(r8, r7)
            java.lang.Object r9 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r9)
            if (r9 != r1) goto L5b
            goto L5c
        L5b:
            r9 = r6
        L5c:
            if (r9 != r1) goto L5f
            goto L89
        L5f:
            androidx.compose.runtime.ParcelableSnapshotMutableState r9 = r8.finishedFadingIn$delegate
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r9.setValue(r2)
            kotlinx.coroutines.CompletableDeferredImpl r9 = r8.finishSignalDeferred
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r9.awaitInternal(r0)
            if (r9 != r1) goto L73
            goto L89
        L73:
            r0.L$0 = r7
            r0.label = r3
            r8.getClass()
            androidx.compose.material.ripple.RippleAnimation$fadeOut$2 r9 = new androidx.compose.material.ripple.RippleAnimation$fadeOut$2
            r9.<init>(r8, r7)
            java.lang.Object r8 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r9)
            if (r8 != r1) goto L86
            goto L87
        L86:
            r8 = r6
        L87:
            if (r8 != r1) goto L8a
        L89:
            return r1
        L8a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ripple.RippleAnimation.animate(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
