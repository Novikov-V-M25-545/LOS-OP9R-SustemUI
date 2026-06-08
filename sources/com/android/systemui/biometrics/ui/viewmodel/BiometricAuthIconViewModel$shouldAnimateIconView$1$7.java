package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.Triple;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class BiometricAuthIconViewModel$shouldAnimateIconView$1$7 extends AdaptedFunctionReference implements Function4 {
    public static final BiometricAuthIconViewModel$shouldAnimateIconView$1$7 INSTANCE = new BiometricAuthIconViewModel$shouldAnimateIconView$1$7();

    public BiometricAuthIconViewModel$shouldAnimateIconView$1$7() {
        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj2;
        bool.booleanValue();
        Boolean bool2 = (Boolean) obj3;
        bool2.booleanValue();
        return new Triple((PromptAuthState) obj, bool, bool2);
    }
}
