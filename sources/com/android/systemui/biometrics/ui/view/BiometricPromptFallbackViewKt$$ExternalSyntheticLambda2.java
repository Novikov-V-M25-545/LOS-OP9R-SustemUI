package com.android.systemui.biometrics.ui.view;

import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricPromptFallbackViewKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PromptViewModel f$0;
    public /* synthetic */ Spaghetti.Callback f$1;

    public /* synthetic */ BiometricPromptFallbackViewKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                PromptViewModel promptViewModel = this.f$0;
                Spaghetti.Callback callback = this.f$1;
                promptViewModel.promptSelectorInteractor.onSwitchToAuth();
                callback.onResumeAuthentication();
                break;
            case 1:
                PromptViewModel promptViewModel2 = this.f$0;
                Spaghetti.Callback callback2 = this.f$1;
                promptViewModel2.onSwitchToCredential();
                callback2.onUseDeviceCredential();
                break;
            default:
                PromptViewModel promptViewModel3 = this.f$0;
                Spaghetti.Callback callback3 = this.f$1;
                promptViewModel3.onSwitchToCredential();
                callback3.onUseDeviceCredential();
                break;
        }
        return Unit.INSTANCE;
    }
}
