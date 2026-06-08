package com.android.systemui.qs.footer.ui.viewmodel;

import androidx.lifecycle.DefaultLifecycleObserver;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterActionsViewModel$Factory$create$1 implements DefaultLifecycleObserver {
    public /* synthetic */ GlobalActionsDialogLite $globalActionsDialogLite;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy$1() {
        this.$globalActionsDialogLite.destroy();
    }
}
