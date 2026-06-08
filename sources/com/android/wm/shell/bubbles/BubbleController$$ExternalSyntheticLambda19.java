package com.android.wm.shell.bubbles;

import android.view.View;
import android.view.WindowInsets;
import com.android.wm.shell.shared.bubbles.DeviceConfig;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda19 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ BubbleController f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        BubbleController bubbleController = this.f$0;
        if (!windowInsets.equals(bubbleController.mWindowInsets) && bubbleController.mStackView != null) {
            bubbleController.mWindowInsets = windowInsets;
            bubbleController.mBubblePositioner.update(DeviceConfig.Companion.create(bubbleController.mContext, bubbleController.mWindowManager));
            bubbleController.mStackView.onDisplaySizeChanged();
        }
        return windowInsets;
    }
}
