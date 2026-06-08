package com.android.wm.shell.windowdecor.viewholder;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import com.android.wm.shell.windowdecor.viewholder.AppHandleAnimator;
import kotlin.text.HexExtensionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleAnimator$ColorAnimator$newAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                ((AppHandleAnimator.ColorAnimator) this.this$0).targetView.setImageTintList(ColorStateList.valueOf(((Integer) valueAnimator.getAnimatedValue()).intValue()));
                if (AppHandleAnimator.DEBUG_ANIMATOR_STEPS) {
                    AppHandleAnimator.ColorAnimator colorAnimator = (AppHandleAnimator.ColorAnimator) this.this$0;
                    String hexString$default = HexExtensionsKt.toHexString$default(valueAnimator.hashCode());
                    Float fValueOf = Float.valueOf(valueAnimator.getAnimatedFraction());
                    AppHandleAnimator.ColorAnimator colorAnimator2 = (AppHandleAnimator.ColorAnimator) this.this$0;
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    colorAnimator2.getClass();
                    Object[] objArr = {hexString$default, fValueOf, AppHandleAnimator.ColorAnimator.toArgbString(iIntValue)};
                    colorAnimator.getClass();
                    AppHandleAnimator.ColorAnimator.logD("update: animator=ValueAnimator@%s f=%f color=%f", objArr);
                }
                break;
            default:
                AppHandleAnimator.VisibilityAnimator visibilityAnimator = (AppHandleAnimator.VisibilityAnimator) this.this$0;
                Object[] objArr2 = {HexExtensionsKt.toHexString$default(valueAnimator.hashCode()), Float.valueOf(valueAnimator.getAnimatedFraction()), valueAnimator.getAnimatedValue()};
                visibilityAnimator.getClass();
                AppHandleAnimator.VisibilityAnimator.logD("update: animator=ObjectAnimator@%s f=%f alpha=%f", objArr2);
                break;
        }
    }
}
