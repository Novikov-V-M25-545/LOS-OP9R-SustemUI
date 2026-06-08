package com.android.systemui.common.ui.compose.windowinsets;

import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenDecorProviderKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ScreenDecorProviderKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return new ScreenDecorProviderKt$$ExternalSyntheticLambda0(2);
            case 1:
                return Dp.m738boximpl(Dp.m739constructorimpl(0));
            default:
                return new DisplayCutout(0, 0, 0, 0, CutoutLocation.NONE, null);
        }
    }
}
