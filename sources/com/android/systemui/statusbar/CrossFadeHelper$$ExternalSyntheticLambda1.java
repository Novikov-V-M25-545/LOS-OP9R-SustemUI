package com.android.systemui.statusbar;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CrossFadeHelper$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ View f$0;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f$0;
        if (view.getVisibility() != 8) {
            view.setVisibility(4);
        }
    }
}
