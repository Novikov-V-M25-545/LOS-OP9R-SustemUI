package com.android.systemui.common.ui.view;

import android.view.View;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewExtKt$onLayoutChanged$2 implements DisposableHandle {
    public /* synthetic */ View.OnLayoutChangeListener $listener;
    public /* synthetic */ View $this_onLayoutChanged;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        this.$this_onLayoutChanged.removeOnLayoutChangeListener(this.$listener);
    }
}
