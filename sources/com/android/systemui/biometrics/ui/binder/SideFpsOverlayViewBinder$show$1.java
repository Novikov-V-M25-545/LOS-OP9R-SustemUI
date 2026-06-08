package com.android.systemui.biometrics.ui.binder;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SideFpsOverlayViewBinder$show$1 implements View.OnClickListener {
    public /* synthetic */ SideFpsOverlayViewBinder this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SideFpsOverlayViewBinder sideFpsOverlayViewBinder = this.this$0;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.requireViewById(R.id.sidefps_animation);
        sideFpsOverlayViewBinder.getClass();
        if (lottieAnimationView.isAnimating()) {
            lottieAnimationView.pauseAnimation();
            ViewCompat.setAccessibilityDelegate(lottieAnimationView, sideFpsOverlayViewBinder.resumeDelegate);
        } else {
            lottieAnimationView.resumeAnimation();
            ViewCompat.setAccessibilityDelegate(lottieAnimationView, sideFpsOverlayViewBinder.pauseDelegate);
        }
    }
}
