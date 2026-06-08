package com.android.systemui.statusbar.phone;

import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda4 implements BiConsumer {
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        keyguardStatusBarViewController.getClass();
        keyguardStatusBarViewController.mKeyguardHeadsUpShowingAmount = ((Float) obj2).floatValue();
        keyguardStatusBarViewController.updateViewState();
    }
}
