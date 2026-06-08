package com.android.systemui.ambient.lowlight;

import android.os.PowerManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AmbientSuppressionLowLightAction extends ExclusiveActivatable {
    public int flags;
    public PowerManager powerManager;
    public String suppressionToken;

    /* JADX INFO: renamed from: com.android.systemui.ambient.lowlight.AmbientSuppressionLowLightAction$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            AmbientSuppressionLowLightAction.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            java.lang.String r0 = r5.suppressionToken
            boolean r1 = r6 instanceof com.android.systemui.ambient.lowlight.AmbientSuppressionLowLightAction.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r6
            com.android.systemui.ambient.lowlight.AmbientSuppressionLowLightAction$onActivated$1 r1 = (com.android.systemui.ambient.lowlight.AmbientSuppressionLowLightAction.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1c
        L15:
            com.android.systemui.ambient.lowlight.AmbientSuppressionLowLightAction$onActivated$1 r1 = new com.android.systemui.ambient.lowlight.AmbientSuppressionLowLightAction$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r1.<init>(r6)
        L1c:
            java.lang.Object r6 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L3a
            if (r3 == r4) goto L2f
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L38
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L38
            r6.<init>()     // Catch: java.lang.Throwable -> L38
            throw r6     // Catch: java.lang.Throwable -> L38
        L38:
            r6 = move-exception
            goto L4a
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            android.os.PowerManager r6 = r5.powerManager     // Catch: java.lang.Throwable -> L38
            int r3 = r5.flags     // Catch: java.lang.Throwable -> L38
            r6.suppressAmbientDisplay(r0, r3)     // Catch: java.lang.Throwable -> L38
            r1.label = r4     // Catch: java.lang.Throwable -> L38
            kotlinx.coroutines.DelayKt.awaitCancellation(r1)     // Catch: java.lang.Throwable -> L38
            return r2
        L4a:
            android.os.PowerManager r5 = r5.powerManager
            r1 = 0
            r5.suppressAmbientDisplay(r0, r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ambient.lowlight.AmbientSuppressionLowLightAction.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
