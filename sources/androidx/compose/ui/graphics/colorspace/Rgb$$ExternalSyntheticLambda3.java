package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Rgb$$ExternalSyntheticLambda3 implements DoubleFunction {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ double f$0;

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double invoke(double d) {
        switch (this.$r8$classId) {
            case 0:
                double d2 = this.f$0;
                if (d < 0.0d) {
                    d = 0.0d;
                }
                return Math.pow(d, 1.0d / d2);
            default:
                double d3 = this.f$0;
                if (d < 0.0d) {
                    d = 0.0d;
                }
                return Math.pow(d, d3);
        }
    }
}
