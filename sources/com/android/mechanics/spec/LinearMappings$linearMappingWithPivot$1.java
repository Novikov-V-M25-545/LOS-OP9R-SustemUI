package com.android.mechanics.spec;

import androidx.compose.ui.util.MathHelpersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LinearMappings$linearMappingWithPivot$1 implements Mapping {
    public /* synthetic */ float $in0;
    public /* synthetic */ float $in1;
    public /* synthetic */ float $in2;
    public /* synthetic */ float $out0;
    public /* synthetic */ float $out1;
    public /* synthetic */ float $out2;

    @Override // com.android.mechanics.spec.Mapping
    public final float map(float f) {
        float f2 = this.$out1;
        float f3 = this.$in1;
        if (f > f3) {
            return MathHelpersKt.lerp(f2, this.$out2, (f - f3) / (this.$in2 - f3));
        }
        float f4 = this.$in0;
        return MathHelpersKt.lerp(this.$out0, f2, (f - f4) / (f3 - f4));
    }
}
