package com.android.systemui.securelockdevice.ui.composable;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Pair f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue;
        int i = this.$r8$classId;
        Pair pair = this.f$0;
        switch (i) {
            case 0:
                iIntValue = ((Number) pair.getFirst()).intValue();
                break;
            default:
                iIntValue = ((Number) pair.getSecond()).intValue();
                break;
        }
        return Integer.valueOf(iIntValue);
    }
}
