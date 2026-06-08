package com.android.systemui.securelockdevice.ui.composable;

import androidx.compose.animation.core.MutableTransitionState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isVisible;
    final /* synthetic */ MutableTransitionState $visibleState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$2$1(MutableTransitionState mutableTransitionState, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$visibleState = mutableTransitionState;
        this.$isVisible = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$2$1(this.$visibleState, this.$isVisible, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$2$1 secureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$2$1 = (SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        secureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$visibleState.setTargetState(Boolean.valueOf(this.$isVisible));
        return Unit.INSTANCE;
    }
}
