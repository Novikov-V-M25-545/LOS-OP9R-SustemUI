package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Rgb$Companion$$ExternalSyntheticLambda0 implements DoubleFunction {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransferParameters f$0;

    public /* synthetic */ Rgb$Companion$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double invoke(double d) {
        switch (this.$r8$classId) {
            case 0:
                TransferParameters transferParameters = this.f$0;
                ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
                return ColorSpaces.transferHlgEotf$ui_graphics_release(transferParameters, d);
            case 1:
                TransferParameters transferParameters2 = this.f$0;
                ColorSpaces colorSpaces2 = ColorSpaces.INSTANCE;
                return ColorSpaces.transferSt2048Eotf$ui_graphics_release(transferParameters2, d);
            case 2:
                TransferParameters transferParameters3 = this.f$0;
                double d2 = transferParameters3.a;
                return d >= transferParameters3.d ? Math.pow((d2 * d) + transferParameters3.b, transferParameters3.gamma) : transferParameters3.c * d;
            case 3:
                TransferParameters transferParameters4 = this.f$0;
                double d3 = transferParameters4.a;
                double d4 = transferParameters4.b;
                double d5 = transferParameters4.c;
                return d >= transferParameters4.d ? Math.pow((d3 * d) + d4, transferParameters4.gamma) + transferParameters4.e : (d5 * d) + transferParameters4.f;
            case 4:
                TransferParameters transferParameters5 = this.f$0;
                ColorSpaces colorSpaces3 = ColorSpaces.INSTANCE;
                return ColorSpaces.transferHlgOetf$ui_graphics_release(transferParameters5, d);
            case 5:
                TransferParameters transferParameters6 = this.f$0;
                ColorSpaces colorSpaces4 = ColorSpaces.INSTANCE;
                return ColorSpaces.transferSt2048Oetf$ui_graphics_release(transferParameters6, d);
            case 6:
                TransferParameters transferParameters7 = this.f$0;
                double d6 = transferParameters7.a;
                double d7 = transferParameters7.b;
                double d8 = transferParameters7.c;
                return d >= transferParameters7.d * d8 ? (Math.pow(d, 1.0d / transferParameters7.gamma) - d7) / d6 : d / d8;
            default:
                TransferParameters transferParameters8 = this.f$0;
                double d9 = transferParameters8.a;
                double d10 = transferParameters8.b;
                double d11 = transferParameters8.c;
                return d >= transferParameters8.d * d11 ? (Math.pow(d - transferParameters8.e, 1.0d / transferParameters8.gamma) - d10) / d9 : (d - transferParameters8.f) / d11;
        }
    }
}
