package com.android.systemui.clipboardoverlay;

import android.animation.ValueAnimator;
import android.util.MathUtils;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayView$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardOverlayView f$0;

    public /* synthetic */ ClipboardOverlayView$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        ClipboardOverlayView clipboardOverlayView = this.f$0;
        switch (i) {
            case 0:
                int i2 = ClipboardOverlayView.$r8$clinit;
                clipboardOverlayView.getClass();
                clipboardOverlayView.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
                break;
            case 1:
                int i3 = ClipboardOverlayView.$r8$clinit;
                clipboardOverlayView.getClass();
                float fLerp = MathUtils.lerp(1.0f, 0.9f, valueAnimator.getAnimatedFraction());
                clipboardOverlayView.mMinimizedPreview.setScaleX(fLerp);
                clipboardOverlayView.mMinimizedPreview.setScaleY(fLerp);
                clipboardOverlayView.mClipboardPreview.setScaleX(fLerp);
                clipboardOverlayView.mClipboardPreview.setScaleY(fLerp);
                clipboardOverlayView.mPreviewBorder.setScaleX(fLerp);
                clipboardOverlayView.mPreviewBorder.setScaleY(fLerp);
                float x = clipboardOverlayView.mClipboardPreview.getX() + (clipboardOverlayView.mClipboardPreview.getWidth() / 2.0f);
                View view = clipboardOverlayView.mActionContainerBackground;
                view.setPivotX(x - view.getX());
                LinearLayout linearLayout = clipboardOverlayView.mActionContainer;
                linearLayout.setPivotX(x - ((View) linearLayout.getParent()).getX());
                float fLerp2 = MathUtils.lerp(1.0f, 0.8f, valueAnimator.getAnimatedFraction());
                float fLerp3 = MathUtils.lerp(1.0f, 0.9f, valueAnimator.getAnimatedFraction());
                clipboardOverlayView.mActionContainer.setScaleX(fLerp2);
                clipboardOverlayView.mActionContainer.setScaleY(fLerp3);
                clipboardOverlayView.mActionContainerBackground.setScaleX(fLerp2);
                clipboardOverlayView.mActionContainerBackground.setScaleY(fLerp3);
                break;
            case 2:
                int i4 = ClipboardOverlayView.$r8$clinit;
                clipboardOverlayView.getClass();
                float animatedFraction = 1.0f - valueAnimator.getAnimatedFraction();
                clipboardOverlayView.mMinimizedPreview.setAlpha(animatedFraction);
                clipboardOverlayView.mClipboardPreview.setAlpha(animatedFraction);
                clipboardOverlayView.mPreviewBorder.setAlpha(animatedFraction);
                clipboardOverlayView.mActionContainer.setAlpha(animatedFraction);
                break;
            case 3:
                int i5 = ClipboardOverlayView.$r8$clinit;
                clipboardOverlayView.getClass();
                clipboardOverlayView.setAlpha(valueAnimator.getAnimatedFraction());
                break;
            case 4:
                int i6 = ClipboardOverlayView.$r8$clinit;
                clipboardOverlayView.getClass();
                float fLerp4 = MathUtils.lerp(0.9f, 1.0f, valueAnimator.getAnimatedFraction());
                clipboardOverlayView.mMinimizedPreview.setScaleX(fLerp4);
                clipboardOverlayView.mMinimizedPreview.setScaleY(fLerp4);
                clipboardOverlayView.mClipboardPreview.setScaleX(fLerp4);
                clipboardOverlayView.mClipboardPreview.setScaleY(fLerp4);
                clipboardOverlayView.mPreviewBorder.setScaleX(fLerp4);
                clipboardOverlayView.mPreviewBorder.setScaleY(fLerp4);
                float x2 = clipboardOverlayView.mClipboardPreview.getX() + (clipboardOverlayView.mClipboardPreview.getWidth() / 2.0f);
                View view2 = clipboardOverlayView.mActionContainerBackground;
                view2.setPivotX(x2 - view2.getX());
                LinearLayout linearLayout2 = clipboardOverlayView.mActionContainer;
                linearLayout2.setPivotX(x2 - ((View) linearLayout2.getParent()).getX());
                float fLerp5 = MathUtils.lerp(0.7f, 1.0f, valueAnimator.getAnimatedFraction());
                float fLerp6 = MathUtils.lerp(0.9f, 1.0f, valueAnimator.getAnimatedFraction());
                clipboardOverlayView.mActionContainer.setScaleX(fLerp5);
                clipboardOverlayView.mActionContainer.setScaleY(fLerp6);
                clipboardOverlayView.mActionContainerBackground.setScaleX(fLerp5);
                clipboardOverlayView.mActionContainerBackground.setScaleY(fLerp6);
                break;
            case 5:
                int i7 = ClipboardOverlayView.$r8$clinit;
                clipboardOverlayView.getClass();
                float animatedFraction2 = valueAnimator.getAnimatedFraction();
                clipboardOverlayView.mMinimizedPreview.setAlpha(animatedFraction2);
                clipboardOverlayView.mClipboardPreview.setAlpha(animatedFraction2);
                clipboardOverlayView.mPreviewBorder.setAlpha(animatedFraction2);
                clipboardOverlayView.mActionContainer.setAlpha(animatedFraction2);
                break;
            default:
                int i8 = ClipboardOverlayView.$r8$clinit;
                clipboardOverlayView.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                clipboardOverlayView.mActionContainer.setAlpha(fFloatValue);
                clipboardOverlayView.mActionContainerBackground.setAlpha(fFloatValue);
                clipboardOverlayView.mPreviewBorder.setAlpha(fFloatValue);
                break;
        }
    }
}
