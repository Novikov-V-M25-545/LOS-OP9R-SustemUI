package com.android.systemui.securelockdevice.ui.composable;

import com.airbnb.lottie.compose.LottieAnimatable;
import com.airbnb.lottie.compose.LottieAnimatableImpl;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((DaggerReferenceGlobalRootComponent.KeyguardBouncerComponentImpl.SwitchingProvider.AnonymousClass1) obj).create();
            default:
                return Float.valueOf(((Number) ((LottieAnimatableImpl) ((LottieAnimatable) obj)).getValue()).floatValue());
        }
    }
}
