package com.android.systemui.lifecycle;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewLifecycleOwner$windowFocusListener$1 implements ViewTreeObserver.OnWindowFocusChangeListener {
    public /* synthetic */ ViewLifecycleOwner this$0;

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.this$0.updateState$2();
    }
}
