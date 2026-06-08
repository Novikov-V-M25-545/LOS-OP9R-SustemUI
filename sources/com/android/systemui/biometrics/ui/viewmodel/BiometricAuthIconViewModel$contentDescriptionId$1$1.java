package com.android.systemui.biometrics.ui.viewmodel;

import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricAuthIconViewModel$contentDescriptionId$1$1 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$contentDescriptionId$1$1(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(6, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
        BiometricAuthIconViewModel$contentDescriptionId$1$1 biometricAuthIconViewModel$contentDescriptionId$1$1 = new BiometricAuthIconViewModel$contentDescriptionId$1$1(this.this$0, (Continuation) obj6);
        biometricAuthIconViewModel$contentDescriptionId$1$1.Z$0 = zBooleanValue;
        biometricAuthIconViewModel$contentDescriptionId$1$1.L$0 = (PromptAuthState) obj2;
        biometricAuthIconViewModel$contentDescriptionId$1$1.Z$1 = zBooleanValue2;
        biometricAuthIconViewModel$contentDescriptionId$1$1.Z$2 = zBooleanValue3;
        biometricAuthIconViewModel$contentDescriptionId$1$1.Z$3 = zBooleanValue4;
        return biometricAuthIconViewModel$contentDescriptionId$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        PromptAuthState promptAuthState = (PromptAuthState) this.L$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BiometricAuthIconViewModel biometricAuthIconViewModel = this.this$0;
        boolean z5 = promptAuthState.isAuthenticated;
        biometricAuthIconViewModel.getClass();
        int i = -1;
        if (z3) {
            if (!z) {
                i = biometricAuthIconViewModel.secureLockDeviceViewModel != null ? R.string.accessibility_confirm_biometric_auth_to_unlock : R.string.biometric_dialog_confirm;
            }
        } else if (z2 || z5) {
            i = z ? R.string.security_settings_sfps_enroll_find_sensor_message : R.string.accessibility_fingerprint_label;
        } else if (z4) {
            i = R.string.biometric_dialog_try_again;
        }
        return new Integer(i);
    }
}
