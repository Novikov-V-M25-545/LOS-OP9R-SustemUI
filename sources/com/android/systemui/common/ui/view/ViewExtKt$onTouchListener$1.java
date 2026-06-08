package com.android.systemui.common.ui.view;

import android.view.View;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewExtKt$onTouchListener$1 implements DisposableHandle {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View $this_onTouchListener;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                this.$this_onTouchListener.setOnTouchListener(null);
                break;
            default:
                this.$this_onTouchListener.setOnApplyWindowInsetsListener(null);
                break;
        }
    }
}
