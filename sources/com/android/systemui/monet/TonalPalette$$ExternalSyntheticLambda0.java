package com.android.systemui.monet;

import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TonalPalette$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TonalPalette f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        TonalPalette tonalPalette = this.f$0;
        Integer num = (Integer) obj;
        switch (i) {
            case 0:
                return Integer.valueOf(tonalPalette.mMaterialTonalPalette.tone((int) ((1000.0f - num.floatValue()) / 10.0f)));
            default:
                return Integer.valueOf(tonalPalette.mMaterialTonalPalette.tone((int) ((1000.0f - num.floatValue()) / 10.0f)));
        }
    }
}
