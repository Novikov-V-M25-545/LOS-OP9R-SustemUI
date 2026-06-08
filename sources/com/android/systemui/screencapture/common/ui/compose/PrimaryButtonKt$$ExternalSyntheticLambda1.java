package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.common.shared.model.Icon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PrimaryButtonKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Icon f$4;
    public /* synthetic */ PaddingValues f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ ButtonColors f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        Icon icon = this.f$4;
        PaddingValues paddingValues = this.f$5;
        float f = this.f$6;
        ButtonColors buttonColors = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).getClass();
        PrimaryButtonKt.m2544PrimaryButton0vH8DBg(str, function0, modifier, z, icon, paddingValues, f, buttonColors, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
