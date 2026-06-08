package com.android.systemui.statusbar.events;

import android.view.View;
import com.android.systemui.statusbar.events.PrivacyDotViewController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotViewControllerImpl$hideDotView$1 implements Runnable {
    public /* synthetic */ View $dot;
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$dot.setVisibility(4);
        PrivacyDotViewController.ShowingListener showingListener = this.this$0.showingListener;
        if (showingListener != null) {
            showingListener.onPrivacyDotHidden(this.$dot);
        }
    }
}
