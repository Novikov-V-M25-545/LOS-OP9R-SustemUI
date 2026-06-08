package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.util.kotlin.Quad;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricAuthIconViewModel$iconAsset$1$12 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$iconAsset$1$12(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        BiometricAuthIconViewModel$iconAsset$1$12 biometricAuthIconViewModel$iconAsset$1$12 = new BiometricAuthIconViewModel$iconAsset$1$12(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$iconAsset$1$12.L$0 = (Quad) obj;
        biometricAuthIconViewModel$iconAsset$1$12.Z$0 = zBooleanValue;
        return biometricAuthIconViewModel$iconAsset$1$12.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Quad quad = (Quad) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PromptAuthState promptAuthState = (PromptAuthState) quad.first;
        boolean zBooleanValue = ((Boolean) quad.second).booleanValue();
        boolean zBooleanValue2 = ((Boolean) quad.third).booleanValue();
        boolean zBooleanValue3 = ((Boolean) quad.fourth).booleanValue();
        this.this$0.getClass();
        boolean z2 = promptAuthState.isAuthenticated;
        return new Integer((z2 && zBooleanValue2) ? R.raw.face_dialog_wink_from_dark : z2 ? R.raw.face_dialog_dark_to_checkmark : zBooleanValue ? R.raw.face_dialog_authenticating : zBooleanValue3 ? R.raw.face_dialog_dark_to_error : z ? R.raw.face_dialog_error_to_idle : R.raw.face_dialog_idle_static);
    }
}
