package com.android.wm.shell.bubbles;

import android.graphics.Rect;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayChangeController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda10 implements DisplayChangeController.OnDisplayChangingListener {
    public /* synthetic */ BubbleController f$0;

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        BubbleStackView bubbleStackView;
        BubbleController bubbleController = this.f$0;
        Rect rect = new Rect();
        if (displayAreaInfo != null) {
            rect = displayAreaInfo.configuration.windowConfiguration.getBounds();
        }
        if ((i2 == i3 && rect.equals(bubbleController.mScreenBounds)) || (bubbleStackView = bubbleController.mStackView) == null) {
            return;
        }
        bubbleStackView.onOrientationChanged();
    }
}
