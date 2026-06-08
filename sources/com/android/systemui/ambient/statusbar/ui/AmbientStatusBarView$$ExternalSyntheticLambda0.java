package com.android.systemui.ambient.statusbar.ui;

import android.view.View;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientStatusBarView$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ AmbientStatusBarView f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AmbientStatusBarView ambientStatusBarView = this.f$0;
        View view = (View) obj;
        int i = AmbientStatusBarView.$r8$clinit;
        ambientStatusBarView.getClass();
        view.setFocusable(true);
        view.setImportantForAccessibility(1);
        ambientStatusBarView.mExtraSystemStatusViewGroup.addView(view);
    }
}
