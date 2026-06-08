package com.android.systemui.screenshot.ui;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotAnimationController$getActionsAnimator$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotAnimationController this$0;

    public /* synthetic */ ScreenshotAnimationController$getActionsAnimator$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.actionContainer.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                this.this$0.scrollingScrim.setImageTintList(ColorStateList.valueOf(Color.argb(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f, 0.0f, 0.0f)));
                break;
            case 2:
                Iterator it = this.this$0.fadeUI.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                break;
            case 3:
                Iterator it2 = this.this$0.staticUI.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                break;
            case 4:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                this.this$0.screenshotPreview.setY(fFloatValue - (r2.getHeight() / 2.0f));
                break;
            case 5:
                this.this$0.view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.view.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
                break;
            case 6:
                this.this$0.view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                this.this$0.scrollingScrim.setAlpha(1 - valueAnimator.getAnimatedFraction());
                break;
            default:
                this.this$0.scrollTransitionPreview.setAlpha(1 - valueAnimator.getAnimatedFraction());
                break;
        }
    }
}
