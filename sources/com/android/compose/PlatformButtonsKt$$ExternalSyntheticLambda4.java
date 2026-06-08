package com.android.compose;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PlatformButtonsKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ ButtonColors f$3;
    public /* synthetic */ PaddingValues f$4;
    public /* synthetic */ Shape f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        ButtonColors buttonColors = this.f$3;
        PaddingValues paddingValues = this.f$4;
        Shape shape = this.f$5;
        Function3 function3 = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).getClass();
        PlatformButtonsKt.PlatformButton(function0, modifier, z, buttonColors, paddingValues, shape, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
