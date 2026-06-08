package com.android.systemui.customization.clocks.view;

import com.android.systemui.animation.TextAnimatorListener;
import com.android.systemui.shared.clocks.view.FlexClockTextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DigitalClockTextView$animatorListener$1 implements TextAnimatorListener {
    public /* synthetic */ FlexClockTextView this$0;

    @Override // com.android.systemui.animation.TextAnimatorListener
    public final void onInvalidate() {
        this.this$0.invalidate();
    }

    @Override // com.android.systemui.animation.TextAnimatorListener
    public final void onPaintModified() {
        this.this$0.updateAnimationTextBounds();
    }

    @Override // com.android.systemui.animation.TextAnimatorListener
    public final void onRebased() {
        this.this$0.updateAnimationTextBounds();
    }
}
