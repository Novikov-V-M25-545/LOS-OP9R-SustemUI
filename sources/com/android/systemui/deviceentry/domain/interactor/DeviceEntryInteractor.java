package com.android.systemui.deviceentry.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryInteractor {
    public final Lazy alternateBouncerInteractor;
    public final CoroutineScope applicationScope;
    public final Lazy authenticationInteractor;
    public final kotlin.Lazy canSwipeToEnter$delegate;
    public final Lazy deviceUnlockedInteractor;
    public final kotlin.Lazy isDeviceEntered$delegate;
    public final kotlin.Lazy isDeviceEnteredDirectly$delegate;
    public final kotlin.Lazy isLockscreenEnabled$delegate;
    public final kotlin.Lazy isUnlocked$delegate;
    public final Lazy repository;
    public final Lazy sceneBackInteractor;
    public final Lazy sceneInteractor;
    public final Lazy tableLogBuffer;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor$isAuthenticationRequired$1, reason: invalid class name */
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
            return DeviceEntryInteractor.this.isAuthenticationRequired(this);
        }
    }

    public DeviceEntryInteractor(CoroutineScope coroutineScope, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8) {
        this.applicationScope = coroutineScope;
        this.repository = lazy;
        this.authenticationInteractor = lazy2;
        this.sceneInteractor = lazy3;
        this.deviceUnlockedInteractor = lazy4;
        this.alternateBouncerInteractor = lazy5;
        this.sceneBackInteractor = lazy7;
        this.tableLogBuffer = lazy8;
        DeviceEntryInteractor$$ExternalSyntheticLambda1 deviceEntryInteractor$$ExternalSyntheticLambda1 = new DeviceEntryInteractor$$ExternalSyntheticLambda1(4);
        deviceEntryInteractor$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.isUnlocked$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryInteractor$$ExternalSyntheticLambda1);
        DeviceEntryInteractor$$ExternalSyntheticLambda1 deviceEntryInteractor$$ExternalSyntheticLambda12 = new DeviceEntryInteractor$$ExternalSyntheticLambda1(0);
        deviceEntryInteractor$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.isDeviceEnteredDirectly$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryInteractor$$ExternalSyntheticLambda12);
        DeviceEntryInteractor$$ExternalSyntheticLambda1 deviceEntryInteractor$$ExternalSyntheticLambda13 = new DeviceEntryInteractor$$ExternalSyntheticLambda1(1);
        deviceEntryInteractor$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.isDeviceEntered$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryInteractor$$ExternalSyntheticLambda13);
        DeviceEntryInteractor$$ExternalSyntheticLambda1 deviceEntryInteractor$$ExternalSyntheticLambda14 = new DeviceEntryInteractor$$ExternalSyntheticLambda1(2);
        deviceEntryInteractor$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        this.isLockscreenEnabled$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryInteractor$$ExternalSyntheticLambda14);
        DeviceEntryInteractor$$ExternalSyntheticLambda1 deviceEntryInteractor$$ExternalSyntheticLambda15 = new DeviceEntryInteractor$$ExternalSyntheticLambda1(3);
        deviceEntryInteractor$$ExternalSyntheticLambda15.f$0 = this;
        VarHandle.storeStoreFence();
        this.canSwipeToEnter$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryInteractor$$ExternalSyntheticLambda15);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isAuthenticationRequired(kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor$isAuthenticationRequired$1 r0 = (com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor$isAuthenticationRequired$1 r0 = new com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor$isAuthenticationRequired$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            goto L59
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            dagger.Lazy r5 = r4.deviceUnlockedInteractor
            java.lang.Object r5 = r5.get()
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor r5 = (com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor) r5
            kotlinx.coroutines.flow.ReadonlyStateFlow r5 = r5.deviceUnlockStatus
            kotlinx.coroutines.flow.StateFlow r5 = r5.$$delegate_0
            java.lang.Object r5 = r5.getValue()
            com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus r5 = (com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus) r5
            boolean r5 = r5.isUnlocked
            if (r5 != 0) goto L60
            dagger.Lazy r4 = r4.authenticationInteractor
            java.lang.Object r4 = r4.get()
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor r4 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor) r4
            r0.label = r3
            java.lang.Object r5 = r4.getAuthenticationMethod(r0)
            if (r5 != r1) goto L59
            return r1
        L59:
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel r5 = (com.android.systemui.authentication.shared.model.AuthenticationMethodModel) r5
            boolean r4 = r5.isSecure
            if (r4 == 0) goto L60
            goto L61
        L60:
            r3 = 0
        L61:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor.isAuthenticationRequired(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final StateFlow isDeviceEntered() {
        return (StateFlow) this.isDeviceEntered$delegate.getValue();
    }
}
