package com.android.systemui.lifecycle;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewLifecycleOwner$windowVisibleListener$1 implements ViewTreeObserver.OnWindowVisibilityChangeListener {
    public /* synthetic */ ViewLifecycleOwner this$0;

    @Override // android.view.ViewTreeObserver.OnWindowVisibilityChangeListener
    public final void onWindowVisibilityChanged(int i) {
        this.this$0.updateState$2();
    }
}
