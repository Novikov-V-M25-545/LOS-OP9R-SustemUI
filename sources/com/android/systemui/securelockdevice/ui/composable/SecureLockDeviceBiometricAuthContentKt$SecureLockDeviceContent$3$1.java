package com.android.systemui.securelockdevice.ui.composable;

import android.view.View;
import androidx.compose.animation.core.MutableTransitionState;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InteractionJankMonitor $interactionJankMonitor;
    final /* synthetic */ boolean $isReadyToDismissBiometricAuth;
    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel $secureLockDeviceViewModel;
    final /* synthetic */ View $view;
    final /* synthetic */ MutableTransitionState $visibleState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1(MutableTransitionState mutableTransitionState, boolean z, InteractionJankMonitor interactionJankMonitor, View view, SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
        super(2, continuation);
        this.$visibleState = mutableTransitionState;
        this.$isReadyToDismissBiometricAuth = z;
        this.$interactionJankMonitor = interactionJankMonitor;
        this.$view = view;
        this.$secureLockDeviceViewModel = secureLockDeviceBiometricAuthContentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1(this.$visibleState, this.$isReadyToDismissBiometricAuth, this.$interactionJankMonitor, this.$view, this.$secureLockDeviceViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1 secureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1 = (SecureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        secureLockDeviceBiometricAuthContentKt$SecureLockDeviceContent$3$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) this.$visibleState.currentState$delegate.getValue()).booleanValue();
        boolean zIsIdle = this.$visibleState.isIdle();
        boolean zBooleanValue2 = ((Boolean) this.$visibleState.targetState$delegate.getValue()).booleanValue();
        boolean z = this.$isReadyToDismissBiometricAuth;
        InteractionJankMonitor interactionJankMonitor = this.$interactionJankMonitor;
        View view = this.$view;
        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.$secureLockDeviceViewModel;
        SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda9 secureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda9 = new SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda9(1);
        secureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda9.f$0 = secureLockDeviceBiometricAuthContentViewModel;
        VarHandle.storeStoreFence();
        SecureLockDeviceBiometricAuthContentKt.handleJankMonitoring(zBooleanValue, zIsIdle, zBooleanValue2, z, interactionJankMonitor, view, secureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda9);
        return Unit.INSTANCE;
    }
}
