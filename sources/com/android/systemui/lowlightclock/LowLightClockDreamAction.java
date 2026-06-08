package com.android.systemui.lowlightclock;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.dream.lowlight.LowLightDreamManager;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import dagger.Lazy;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightClockDreamAction extends ExclusiveActivatable {
    public static boolean componentEnabled;
    public final Lazy lowLightDreamManager;
    public final ComponentName lowLightDreamService;
    public final PackageManager packageManager;

    /* JADX INFO: renamed from: com.android.systemui.lowlightclock.LowLightClockDreamAction$onActivated$1, reason: invalid class name */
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
            LowLightClockDreamAction.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public LowLightClockDreamAction(PackageManager packageManager, Lazy lazy, ComponentName componentName) {
        this.packageManager = packageManager;
        this.lowLightDreamManager = lazy;
        this.lowLightDreamService = componentName;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.lowlightclock.LowLightClockDreamAction.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.lowlightclock.LowLightClockDreamAction$onActivated$1 r0 = (com.android.systemui.lowlightclock.LowLightClockDreamAction.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.lowlightclock.LowLightClockDreamAction$onActivated$1 r0 = new com.android.systemui.lowlightclock.LowLightClockDreamAction$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L36
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L36
            r5.<init>()     // Catch: java.lang.Throwable -> L36
            throw r5     // Catch: java.lang.Throwable -> L36
        L36:
            r5 = move-exception
            goto L44
        L38:
            kotlin.ResultKt.throwOnFailure(r5)
            r4.setEnabled(r3)     // Catch: java.lang.Throwable -> L36
            r0.label = r3     // Catch: java.lang.Throwable -> L36
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L36
            return r1
        L44:
            r0 = 0
            r4.setEnabled(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lowlightclock.LowLightClockDreamAction.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setEnabled(boolean z) {
        ComponentName componentName = this.lowLightDreamService;
        if (componentName == null) {
            return;
        }
        if (!componentEnabled) {
            this.packageManager.setComponentEnabledSetting(componentName, 1, 1);
            componentEnabled = true;
        }
        ((LowLightDreamManager) this.lowLightDreamManager.get()).setAmbientLightMode(z ? 2 : 1);
    }
}
