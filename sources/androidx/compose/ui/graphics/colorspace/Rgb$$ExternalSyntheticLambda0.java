package androidx.compose.ui.graphics.colorspace;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Rgb$$ExternalSyntheticLambda0 implements DoubleFunction {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Rgb f$0;

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double invoke(double d) {
        switch (this.$r8$classId) {
            case 0:
                return RangesKt.coerceIn(this.f$0.oetfOrig.invoke(d), r8.min, r8.max);
            default:
                return this.f$0.eotfOrig.invoke(RangesKt.coerceIn(d, r8.min, r8.max));
        }
    }
}
