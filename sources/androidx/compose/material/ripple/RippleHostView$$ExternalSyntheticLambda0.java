package androidx.compose.material.ripple;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RippleHostView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RippleHostView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        RippleHostView rippleHostView = this.f$0;
        UnprojectedRipple unprojectedRipple = rippleHostView.ripple;
        if (unprojectedRipple != null) {
            unprojectedRipple.setState(RippleHostView.RestingState);
        }
        rippleHostView.resetRippleRunnable = null;
    }
}
