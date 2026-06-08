package com.android.systemui.biometrics.ui.binder;

import android.util.Log;
import com.airbnb.lottie.LottieListener;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptIconViewBinderKt$setFailureListener$1 implements LottieListener {
    public /* synthetic */ BiometricAuthIconViewModel.BiometricAuthModalities $activeBiometricAuthType;
    public /* synthetic */ int $asset;
    public /* synthetic */ String $assetName;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        Log.d("PromptIconViewBinder", "Collecting iconAsset: activeBiometricAuthType = " + this.$activeBiometricAuthType + ", invalid resource id: " + this.$asset + ", name " + this.$assetName, (Throwable) obj);
    }
}
