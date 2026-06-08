package com.android.systemui.shade;

import com.android.keyguard.KeyguardUnfoldTransition;
import com.android.systemui.shared.animation.UnfoldConstantTranslateAnimator;
import com.android.wm.shell.R;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationShadeWindowViewController$$ExternalSyntheticLambda5 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        KeyguardUnfoldTransition keyguardUnfoldTransition = (KeyguardUnfoldTransition) obj;
        float dimensionPixelSize = keyguardUnfoldTransition.context.getResources().getDimensionPixelSize(R.dimen.keyguard_unfold_translation_x);
        ((UnfoldConstantTranslateAnimator) keyguardUnfoldTransition.translateAnimator$delegate.getValue()).init(keyguardUnfoldTransition.shadeWindowView, dimensionPixelSize);
        ((UnfoldConstantTranslateAnimator) keyguardUnfoldTransition.shortcutButtonsAnimator$delegate.getValue()).init(keyguardUnfoldTransition.keyguardRootView, dimensionPixelSize);
    }
}
