package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeStatusBarViewBinderImpl$hide$1 implements Runnable {
    public /* synthetic */ int $state;
    public /* synthetic */ View $this_hide;

    @Override // java.lang.Runnable
    public final void run() {
        this.$this_hide.setVisibility(this.$state);
    }
}
