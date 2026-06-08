package com.android.systemui.biometrics.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricPromptFallbackViewKt$$ExternalSyntheticLambda15 implements Function2 {
    public /* synthetic */ ImageVector f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ Integer f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ImageVector imageVector = this.f$0;
        String str = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        Integer num = this.f$4;
        Modifier modifier = this.f$5;
        boolean z = this.f$6;
        Function0 function0 = this.f$7;
        int i3 = this.f$8;
        int i4 = this.f$9;
        ((Integer) obj2).getClass();
        BiometricPromptFallbackViewKt.OptionItem(imageVector, str, i, i2, num, modifier, z, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}
