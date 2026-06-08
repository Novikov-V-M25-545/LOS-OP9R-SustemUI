package com.android.systemui.util;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.android.systemui.animation.view.LaunchableFrameLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogKt$maybeForceFullscreen$decorViewLayoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ LaunchableFrameLayout $dialogContentWithBackground;
    public /* synthetic */ Window $window;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.$window.getAttributes().width == -1 && this.$window.getAttributes().height == -1) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.$dialogContentWithBackground.getLayoutParams();
        layoutParams.width = this.$window.getAttributes().width;
        layoutParams.height = this.$window.getAttributes().height;
        this.$dialogContentWithBackground.setLayoutParams(layoutParams);
        this.$window.setLayout(-1, -1);
    }
}
