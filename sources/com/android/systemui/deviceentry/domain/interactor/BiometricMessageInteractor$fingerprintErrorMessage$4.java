package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.shared.model.ErrorFingerprintAuthenticationStatus;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class BiometricMessageInteractor$fingerprintErrorMessage$4 extends AdaptedFunctionReference implements Function3 {
    public static final BiometricMessageInteractor$fingerprintErrorMessage$4 INSTANCE = new BiometricMessageInteractor$fingerprintErrorMessage$4();

    public BiometricMessageInteractor$fingerprintErrorMessage$4() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Boolean bool = (Boolean) obj2;
        bool.booleanValue();
        return new Pair((ErrorFingerprintAuthenticationStatus) obj, bool);
    }
}
