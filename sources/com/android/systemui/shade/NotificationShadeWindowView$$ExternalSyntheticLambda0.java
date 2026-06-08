package com.android.systemui.shade;

import android.view.ViewTreeObserver;
import com.android.internal.view.FloatingActionMode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationShadeWindowView$$ExternalSyntheticLambda0 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ FloatingActionMode f$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        FloatingActionMode floatingActionMode = this.f$0;
        int i = NotificationShadeWindowView.$r8$clinit;
        floatingActionMode.updateViewLocationInWindow();
        return true;
    }
}
