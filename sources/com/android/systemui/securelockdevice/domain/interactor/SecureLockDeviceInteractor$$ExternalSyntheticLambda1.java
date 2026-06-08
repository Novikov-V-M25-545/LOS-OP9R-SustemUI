package com.android.systemui.securelockdevice.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedLazily;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceInteractor$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SecureLockDeviceInteractor f$0;
    public /* synthetic */ CoroutineScope f$1;

    public /* synthetic */ SecureLockDeviceInteractor$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        StartedLazily startedLazily = SharingStarted.Companion.Lazily;
        switch (i) {
            case 0:
                SecureLockDeviceInteractor secureLockDeviceInteractor = this.f$0;
                CoroutineScope coroutineScope = this.f$1;
                Flow flow = (Flow) secureLockDeviceInteractor.enrolledStrongBiometricModalities$delegate.getValue();
                SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1 secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1 = new SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1(2);
                secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = flow;
                VarHandle.storeStoreFence();
                return FlowKt.stateIn(secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1, coroutineScope, startedLazily, Boolean.FALSE);
            default:
                SecureLockDeviceInteractor secureLockDeviceInteractor2 = this.f$0;
                CoroutineScope coroutineScope2 = this.f$1;
                Flow flow2 = (Flow) secureLockDeviceInteractor2.enrolledStrongBiometricModalities$delegate.getValue();
                SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1 secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$12 = new SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1(1);
                secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$12.$this_unsafeTransform$inlined = flow2;
                VarHandle.storeStoreFence();
                return FlowKt.stateIn(secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$12, coroutineScope2, startedLazily, Boolean.FALSE);
        }
    }
}
