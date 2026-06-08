package com.android.compose;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.material3.ButtonColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PlatformButtonsKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ ButtonColors f$3;
    public /* synthetic */ BorderStroke f$4;
    public /* synthetic */ Function3 f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        ButtonColors buttonColors = this.f$3;
        BorderStroke borderStroke = this.f$4;
        Function3 function3 = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).getClass();
        PlatformButtonsKt.PlatformOutlinedButton(function0, modifier, z, buttonColors, borderStroke, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
