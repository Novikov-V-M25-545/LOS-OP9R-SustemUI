package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricAuthIconViewModel$activeBiometricAuthType$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        BiometricAuthIconViewModel$activeBiometricAuthType$1 biometricAuthIconViewModel$activeBiometricAuthType$1 = new BiometricAuthIconViewModel$activeBiometricAuthType$1(3, (Continuation) obj3);
        biometricAuthIconViewModel$activeBiometricAuthType$1.L$0 = (BiometricModalities) obj;
        biometricAuthIconViewModel$activeBiometricAuthType$1.Z$0 = zBooleanValue;
        return biometricAuthIconViewModel$activeBiometricAuthType$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BiometricModalities biometricModalities = (BiometricModalities) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return (biometricModalities.getHasFace() && biometricModalities.getHasSfps() && !z) ? BiometricAuthIconViewModel.BiometricAuthModalities.SfpsCoex : (!biometricModalities.getHasFaceAndFingerprint() || z) ? (biometricModalities.getHasFaceOnly() || z) ? BiometricAuthIconViewModel.BiometricAuthModalities.Face : (biometricModalities.getHasFingerprint() && !biometricModalities.getHasFace() && biometricModalities.getHasSfps()) ? BiometricAuthIconViewModel.BiometricAuthModalities.Sfps : (!biometricModalities.getHasFingerprint() || biometricModalities.getHasFace()) ? BiometricAuthIconViewModel.BiometricAuthModalities.None : BiometricAuthIconViewModel.BiometricAuthModalities.NonSfps : BiometricAuthIconViewModel.BiometricAuthModalities.NonSfpsCoex;
    }
}
