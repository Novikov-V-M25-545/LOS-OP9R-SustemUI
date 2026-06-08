package com.android.systemui.accessibility.floatingmenu;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuView$$ExternalSyntheticLambda0 implements ViewTreeObserver.OnDrawListener {
    public /* synthetic */ MenuView f$0;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        MenuView menuView = this.f$0;
        ((ViewGroup) menuView.getParent()).setSystemGestureExclusionRects(Collections.singletonList(menuView.mBoundsInParent));
    }
}
