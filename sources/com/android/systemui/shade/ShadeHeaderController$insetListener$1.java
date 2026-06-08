package com.android.systemui.shade;

import android.view.View;
import android.view.WindowInsets;
import androidx.constraintlayout.motion.widget.MotionLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeHeaderController$insetListener$1 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ ShadeHeaderController this$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2 = new WindowInsets(windowInsets);
        if (windowInsets2.equals(this.this$0.lastInsets)) {
            return windowInsets;
        }
        this.this$0.updateConstraintsForInsets((MotionLayout) view, windowInsets);
        this.this$0.lastInsets = windowInsets2;
        return view.onApplyWindowInsets(windowInsets);
    }
}
