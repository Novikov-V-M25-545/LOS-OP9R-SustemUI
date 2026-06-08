package com.android.systemui.flashlight.ui.composable;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iMo52roundToPx0680j_4;
        switch (this.$r8$classId) {
            case 0:
                iMo52roundToPx0680j_4 = ((Density) obj).mo52roundToPx0680j_4(DpSize.m746getWidthD9Ej5fM(this.f$0));
                break;
            default:
                iMo52roundToPx0680j_4 = ((Density) obj).mo52roundToPx0680j_4(DpSize.m745getHeightD9Ej5fM(this.f$0));
                break;
        }
        return Integer.valueOf(iMo52roundToPx0680j_4);
    }
}
