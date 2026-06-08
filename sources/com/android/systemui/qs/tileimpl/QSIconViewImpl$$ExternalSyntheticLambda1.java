package com.android.systemui.qs.tileimpl;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.widget.ImageView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSIconViewImpl$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ QSIconViewImpl f$0;
    public /* synthetic */ ImageView f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        QSIconViewImpl qSIconViewImpl = this.f$0;
        ImageView imageView = this.f$1;
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        imageView.setImageTintList(ColorStateList.valueOf(iIntValue));
        qSIconViewImpl.mTint = iIntValue;
    }
}
