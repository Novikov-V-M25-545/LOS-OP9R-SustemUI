package com.android.systemui.qs.tileimpl;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.widget.ImageView;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$1$2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ QSTileViewImpl this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) this.$this_apply.getAnimatedValue()).floatValue();
        if (fFloatValue == 0.0f) {
            this.this$0.bringToFront();
            return;
        }
        QSTileViewImpl qSTileViewImpl = this.this$0;
        if (qSTileViewImpl.isLongClickable() && qSTileViewImpl.longPressEffect != null && qSTileViewImpl.hasLongClickEffect) {
            if (qSTileViewImpl.haveLongPressPropertiesBeenReset) {
                qSTileViewImpl.haveLongPressPropertiesBeenReset = false;
            }
            QSLongPressProperties qSLongPressProperties = qSTileViewImpl.initialLongPressProperties;
            float f = qSLongPressProperties != null ? qSLongPressProperties.height : 0.0f;
            QSLongPressProperties qSLongPressProperties2 = qSTileViewImpl.finalLongPressProperties;
            int iM = (int) AndroidFlingSpline$$ExternalSyntheticOutline0.m(qSLongPressProperties2 != null ? qSLongPressProperties2.height : 0.0f, f, fFloatValue, f);
            float f2 = qSLongPressProperties != null ? qSLongPressProperties.width : 0.0f;
            int iM2 = (int) AndroidFlingSpline$$ExternalSyntheticOutline0.m(qSLongPressProperties2 != null ? qSLongPressProperties2.width : 0.0f, f2, fFloatValue, f2);
            int i = (iM - (qSLongPressProperties != null ? (int) qSLongPressProperties.height : 0)) / 2;
            int i2 = (iM2 - (qSLongPressProperties != null ? (int) qSLongPressProperties.width : 0)) / 2;
            qSTileViewImpl.getBackground().setBounds(-i2, -i, iM2 - i2, iM - i);
            QSLongPressProperties qSLongPressProperties3 = qSTileViewImpl.initialLongPressProperties;
            float f3 = qSLongPressProperties3 != null ? qSLongPressProperties3.cornerRadius : 0.0f;
            QSLongPressProperties qSLongPressProperties4 = qSTileViewImpl.finalLongPressProperties;
            qSTileViewImpl.changeCornerRadius((((qSLongPressProperties4 != null ? qSLongPressProperties4.cornerRadius : 0.0f) - f3) * fFloatValue) + f3);
            ArgbEvaluator argbEvaluator = qSTileViewImpl.colorEvaluator;
            QSLongPressProperties qSLongPressProperties5 = qSTileViewImpl.initialLongPressProperties;
            Integer numValueOf = Integer.valueOf(qSLongPressProperties5 != null ? qSLongPressProperties5.backgroundColor : 0);
            QSLongPressProperties qSLongPressProperties6 = qSTileViewImpl.finalLongPressProperties;
            int iIntValue = ((Integer) argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(qSLongPressProperties6 != null ? qSLongPressProperties6.backgroundColor : 0))).intValue();
            ArgbEvaluator argbEvaluator2 = qSTileViewImpl.colorEvaluator;
            QSLongPressProperties qSLongPressProperties7 = qSTileViewImpl.initialLongPressProperties;
            Integer numValueOf2 = Integer.valueOf(qSLongPressProperties7 != null ? qSLongPressProperties7.labelColor : 0);
            QSLongPressProperties qSLongPressProperties8 = qSTileViewImpl.finalLongPressProperties;
            int iIntValue2 = ((Integer) argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(qSLongPressProperties8 != null ? qSLongPressProperties8.labelColor : 0))).intValue();
            ArgbEvaluator argbEvaluator3 = qSTileViewImpl.colorEvaluator;
            QSLongPressProperties qSLongPressProperties9 = qSTileViewImpl.initialLongPressProperties;
            Integer numValueOf3 = Integer.valueOf(qSLongPressProperties9 != null ? qSLongPressProperties9.secondaryLabelColor : 0);
            QSLongPressProperties qSLongPressProperties10 = qSTileViewImpl.finalLongPressProperties;
            int iIntValue3 = ((Integer) argbEvaluator3.evaluate(fFloatValue, numValueOf3, Integer.valueOf(qSLongPressProperties10 != null ? qSLongPressProperties10.secondaryLabelColor : 0))).intValue();
            ArgbEvaluator argbEvaluator4 = qSTileViewImpl.colorEvaluator;
            QSLongPressProperties qSLongPressProperties11 = qSTileViewImpl.initialLongPressProperties;
            Integer numValueOf4 = Integer.valueOf(qSLongPressProperties11 != null ? qSLongPressProperties11.chevronColor : 0);
            QSLongPressProperties qSLongPressProperties12 = qSTileViewImpl.finalLongPressProperties;
            int iIntValue4 = ((Integer) argbEvaluator4.evaluate(fFloatValue, numValueOf4, Integer.valueOf(qSLongPressProperties12 != null ? qSLongPressProperties12.chevronColor : 0))).intValue();
            ArgbEvaluator argbEvaluator5 = qSTileViewImpl.colorEvaluator;
            QSLongPressProperties qSLongPressProperties13 = qSTileViewImpl.initialLongPressProperties;
            Integer numValueOf5 = Integer.valueOf(qSLongPressProperties13 != null ? qSLongPressProperties13.overlayColor : 0);
            QSLongPressProperties qSLongPressProperties14 = qSTileViewImpl.finalLongPressProperties;
            qSTileViewImpl.setAllColors(iIntValue, iIntValue2, iIntValue3, iIntValue4, ((Integer) argbEvaluator5.evaluate(fFloatValue, numValueOf5, Integer.valueOf(qSLongPressProperties14 != null ? qSLongPressProperties14.overlayColor : 0))).intValue());
            QSIconViewImpl qSIconViewImpl = qSTileViewImpl.icon;
            ImageView imageView = (ImageView) qSIconViewImpl.mIcon;
            ArgbEvaluator argbEvaluator6 = qSTileViewImpl.colorEvaluator;
            QSLongPressProperties qSLongPressProperties15 = qSTileViewImpl.initialLongPressProperties;
            Integer numValueOf6 = Integer.valueOf(qSLongPressProperties15 != null ? qSLongPressProperties15.iconColor : 0);
            QSLongPressProperties qSLongPressProperties16 = qSTileViewImpl.finalLongPressProperties;
            int iIntValue5 = ((Integer) argbEvaluator6.evaluate(fFloatValue, numValueOf6, Integer.valueOf(qSLongPressProperties16 != null ? qSLongPressProperties16.iconColor : 0))).intValue();
            imageView.setImageTintList(ColorStateList.valueOf(iIntValue5));
            qSIconViewImpl.mTint = iIntValue5;
        }
    }
}
