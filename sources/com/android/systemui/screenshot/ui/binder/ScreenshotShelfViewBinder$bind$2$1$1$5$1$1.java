package com.android.systemui.screenshot.ui.binder;

import android.view.View;
import com.android.systemui.screenshot.ui.viewmodel.PreviewAction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotShelfViewBinder$bind$2$1$1$5$1$1 implements View.OnClickListener {
    public /* synthetic */ PreviewAction $action;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PreviewAction previewAction = this.$action;
        if (previewAction != null) {
            previewAction.onClick.invoke();
        }
    }
}
