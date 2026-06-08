package com.android.systemui.statusbar.phone;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda15 implements Runnable {
    public /* synthetic */ KeyguardStatusBarViewController f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ((KeyguardStatusBarView) this.f$0.mView).mIsUserSwitcherEnabled = this.f$1;
    }
}
