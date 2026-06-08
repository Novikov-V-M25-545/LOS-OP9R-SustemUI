package com.android.systemui.statusbar.phone;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        switch (i) {
            case 0:
                keyguardStatusBarViewController.mExplicitAlpha = ((Float) obj).floatValue();
                keyguardStatusBarViewController.updateViewState();
                break;
            case 1:
                keyguardStatusBarViewController.mExplicitAlpha = ((Float) obj).floatValue();
                keyguardStatusBarViewController.updateViewState();
                break;
            case 2:
                keyguardStatusBarViewController.updateViewState();
                break;
            case 3:
                keyguardStatusBarViewController.updateCommunalShowing(((Boolean) obj).booleanValue());
                break;
            default:
                keyguardStatusBarViewController.updateCommunalAlphaTransition(((Float) obj).floatValue());
                break;
        }
    }
}
