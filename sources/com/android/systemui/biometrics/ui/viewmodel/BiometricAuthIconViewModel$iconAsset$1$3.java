package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.display.shared.model.DisplayRotation;
import com.android.systemui.util.kotlin.Quint;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class BiometricAuthIconViewModel$iconAsset$1$3 extends AdaptedFunctionReference implements Function6 {
    public static final BiometricAuthIconViewModel$iconAsset$1$3 INSTANCE = new BiometricAuthIconViewModel$iconAsset$1$3();

    public BiometricAuthIconViewModel$iconAsset$1$3() {
        super(6, Quint.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Boolean bool = (Boolean) obj2;
        bool.booleanValue();
        Boolean bool2 = (Boolean) obj4;
        bool2.booleanValue();
        Boolean bool3 = (Boolean) obj5;
        bool3.booleanValue();
        return new Quint((DisplayRotation) obj, bool, (PromptAuthState) obj3, bool2, bool3);
    }
}
