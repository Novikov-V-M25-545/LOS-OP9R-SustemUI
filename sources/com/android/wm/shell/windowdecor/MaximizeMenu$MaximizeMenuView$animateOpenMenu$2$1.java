package com.android.wm.shell.windowdecor;

import android.animation.ValueAnimator;
import android.view.View;
import com.android.wm.shell.windowdecor.MaximizeMenu;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MaximizeMenu$MaximizeMenuView$animateOpenMenu$2$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ MaximizeMenu.MaximizeMenuView this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                float fFloatValue = ((Float) this.$this_apply.getAnimatedValue()).floatValue();
                int iMeasureHeight = this.this$0.menuPadding - ((int) ((1 - fFloatValue) * r0.measureHeight()));
                MaximizeMenu.MaximizeMenuView maximizeMenuView = this.this$0;
                View view = maximizeMenuView.container;
                int i = maximizeMenuView.menuPadding;
                view.setPadding(i, iMeasureHeight, i, i);
                break;
            case 1:
                float fFloatValue2 = ((Float) this.$this_apply.getAnimatedValue()).floatValue();
                int iMeasureHeight2 = this.this$0.menuPadding - ((int) ((1 - fFloatValue2) * r0.measureHeight()));
                MaximizeMenu.MaximizeMenuView maximizeMenuView2 = this.this$0;
                View view2 = maximizeMenuView2.container;
                int i2 = maximizeMenuView2.menuPadding;
                view2.setPadding(i2, iMeasureHeight2, i2, i2);
                break;
            case 2:
                float fFloatValue3 = ((Float) this.$this_apply.getAnimatedValue()).floatValue();
                this.this$0.sizeToggleButton.setScaleY(fFloatValue3);
                this.this$0.immersiveToggleButton.setScaleY(fFloatValue3);
                this.this$0.snapButtonsLayout.setScaleY(fFloatValue3);
                this.this$0.sizeToggleButtonText.setScaleY(fFloatValue3);
                this.this$0.immersiveToggleButtonText.setScaleY(fFloatValue3);
                this.this$0.snapWindowText.setScaleY(fFloatValue3);
                break;
            case 3:
                float fFloatValue4 = ((Float) this.$this_apply.getAnimatedValue()).floatValue();
                this.this$0.sizeToggleButton.setAlpha(fFloatValue4);
                this.this$0.immersiveToggleButton.setAlpha(fFloatValue4);
                this.this$0.snapButtonsLayout.setAlpha(fFloatValue4);
                this.this$0.sizeToggleButtonText.setAlpha(fFloatValue4);
                this.this$0.immersiveToggleButtonText.setAlpha(fFloatValue4);
                this.this$0.snapWindowText.setAlpha(fFloatValue4);
                break;
            case 4:
                float fFloatValue5 = ((Float) this.$this_apply.getAnimatedValue()).floatValue();
                this.this$0.sizeToggleButton.setScaleY(fFloatValue5);
                this.this$0.immersiveToggleButton.setScaleY(fFloatValue5);
                this.this$0.snapButtonsLayout.setScaleY(fFloatValue5);
                this.this$0.sizeToggleButtonText.setScaleY(fFloatValue5);
                this.this$0.immersiveToggleButtonText.setScaleY(fFloatValue5);
                this.this$0.snapWindowText.setScaleY(fFloatValue5);
                break;
            default:
                float fFloatValue6 = ((Float) this.$this_apply.getAnimatedValue()).floatValue();
                this.this$0.sizeToggleButton.setAlpha(fFloatValue6);
                this.this$0.immersiveToggleButton.setAlpha(fFloatValue6);
                this.this$0.snapButtonsLayout.setAlpha(fFloatValue6);
                this.this$0.sizeToggleButtonText.setAlpha(fFloatValue6);
                this.this$0.immersiveToggleButtonText.setAlpha(fFloatValue6);
                this.this$0.snapWindowText.setAlpha(fFloatValue6);
                break;
        }
    }
}
