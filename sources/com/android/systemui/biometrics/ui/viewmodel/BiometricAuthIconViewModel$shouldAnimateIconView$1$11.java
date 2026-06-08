package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.util.kotlin.Quad;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class BiometricAuthIconViewModel$shouldAnimateIconView$1$11 extends AdaptedFunctionReference implements Function5 {
    public static final BiometricAuthIconViewModel$shouldAnimateIconView$1$11 INSTANCE = new BiometricAuthIconViewModel$shouldAnimateIconView$1$11();

    public BiometricAuthIconViewModel$shouldAnimateIconView$1$11() {
        super(5, Quad.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Boolean bool = (Boolean) obj2;
        bool.booleanValue();
        Boolean bool2 = (Boolean) obj3;
        bool2.booleanValue();
        Boolean bool3 = (Boolean) obj4;
        bool3.booleanValue();
        return new Quad((PromptAuthState) obj, bool, bool2, bool3);
    }
}
