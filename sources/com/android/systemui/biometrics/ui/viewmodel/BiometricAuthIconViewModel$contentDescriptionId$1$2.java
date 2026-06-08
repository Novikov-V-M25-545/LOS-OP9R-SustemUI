package com.android.systemui.biometrics.ui.viewmodel;

import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricAuthIconViewModel$contentDescriptionId$1$2 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$contentDescriptionId$1$2(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        BiometricAuthIconViewModel$contentDescriptionId$1$2 biometricAuthIconViewModel$contentDescriptionId$1$2 = new BiometricAuthIconViewModel$contentDescriptionId$1$2(this.this$0, (Continuation) obj4);
        biometricAuthIconViewModel$contentDescriptionId$1$2.L$0 = (PromptAuthState) obj;
        biometricAuthIconViewModel$contentDescriptionId$1$2.Z$0 = zBooleanValue;
        biometricAuthIconViewModel$contentDescriptionId$1$2.Z$1 = zBooleanValue2;
        return biometricAuthIconViewModel$contentDescriptionId$1$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PromptAuthState promptAuthState = (PromptAuthState) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getClass();
        return new Integer(promptAuthState.isAuthenticatedAndExplicitlyConfirmed() ? R.string.biometric_dialog_face_icon_description_confirmed : promptAuthState.isAuthenticated ? R.string.biometric_dialog_face_icon_description_authenticated : z ? R.string.biometric_dialog_face_icon_description_authenticating : z2 ? R.string.keyguard_face_failed : R.string.biometric_dialog_face_icon_description_idle);
    }
}
