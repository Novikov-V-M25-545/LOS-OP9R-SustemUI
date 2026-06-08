package com.android.systemui.scene.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OnBootTransitionInteractor {
    public final DeviceEntryInteractor deviceEntryInteractor;
    public final DeviceProvisioningInteractor deviceProvisioningInteractor;
    public final SceneInteractor sceneInteractor;

    /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor$showLockscreenOnBoot$1, reason: invalid class name */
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
            return OnBootTransitionInteractor.this.showLockscreenOnBoot(this);
        }
    }

    public OnBootTransitionInteractor(DeviceEntryInteractor deviceEntryInteractor, DeviceProvisioningInteractor deviceProvisioningInteractor, SceneInteractor sceneInteractor) {
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        this.sceneInteractor = sceneInteractor;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r7 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object showLockscreenOnBoot(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor$showLockscreenOnBoot$1 r0 = (com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor$showLockscreenOnBoot$1 r0 = new com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor$showLockscreenOnBoot$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor r3 = r6.deviceEntryInteractor
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L38
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            return r7
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L54
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor r6 = r6.deviceProvisioningInteractor
            com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepositoryImpl r6 = r6.repository
            com.android.systemui.statusbar.policy.DeviceProvisionedController r6 = r6.deviceProvisionedController
            com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl r6 = (com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl) r6
            java.util.concurrent.atomic.AtomicBoolean r6 = r6.deviceProvisioned
            boolean r6 = r6.get()
            if (r6 != 0) goto L60
            r0.label = r5
            java.lang.Object r7 = r3.isAuthenticationRequired(r0)
            if (r7 != r1) goto L54
            goto L70
        L54:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            if (r6 == 0) goto L5d
            goto L60
        L5d:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L60:
            r0.label = r4
            dagger.Lazy r6 = r3.repository
            java.lang.Object r6 = r6.get()
            com.android.systemui.deviceentry.data.repository.DeviceEntryRepositoryImpl r6 = (com.android.systemui.deviceentry.data.repository.DeviceEntryRepositoryImpl) r6
            java.lang.Object r6 = r6.isLockscreenEnabled(r0)
            if (r6 != r1) goto L71
        L70:
            return r1
        L71:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor.showLockscreenOnBoot(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
