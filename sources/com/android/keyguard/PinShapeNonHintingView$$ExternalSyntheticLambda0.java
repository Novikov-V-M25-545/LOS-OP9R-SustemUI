package com.android.keyguard;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PinShapeNonHintingView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PinShapeNonHintingView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PinShapeNonHintingView pinShapeNonHintingView = this.f$0;
        switch (i) {
            case 0:
                pinShapeNonHintingView.delete();
                break;
            default:
                pinShapeNonHintingView.mIsAnimatingReset = false;
                for (int i2 = 0; i2 < pinShapeNonHintingView.mDelayedAppend; i2++) {
                    pinShapeNonHintingView.append();
                }
                pinShapeNonHintingView.mDelayedAppend = 0;
                break;
        }
    }
}
