package com.android.systemui.qs.panels.ui.dialog;

import androidx.lifecycle.DefaultLifecycleObserver;
import com.android.systemui.util.Assert;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSResetDialogDelegate$createDialog$2$1 implements DefaultLifecycleObserver {
    public /* synthetic */ QSResetDialogDelegate this$0;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop$1() {
        Assert.isMainThread();
        this.this$0.currentDialog = null;
    }
}
