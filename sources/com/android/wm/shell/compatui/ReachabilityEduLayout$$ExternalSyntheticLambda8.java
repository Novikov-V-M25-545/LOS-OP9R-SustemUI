package com.android.wm.shell.compatui;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ReachabilityEduLayout$$ExternalSyntheticLambda8 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ BiConsumer f$0;
    public /* synthetic */ FrameLayout.LayoutParams f$1;
    public /* synthetic */ View f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BiConsumer biConsumer = this.f$0;
        FrameLayout.LayoutParams layoutParams = this.f$1;
        View view = this.f$2;
        int i = ReachabilityEduLayout.$r8$clinit;
        biConsumer.accept(layoutParams, (Integer) valueAnimator.getAnimatedValue());
        view.requestLayout();
    }
}
