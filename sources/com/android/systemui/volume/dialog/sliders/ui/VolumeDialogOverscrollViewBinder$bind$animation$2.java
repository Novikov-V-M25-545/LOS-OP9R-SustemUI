package com.android.systemui.volume.dialog.sliders.ui;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogOverscrollViewBinder$bind$animation$2 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ View[] $viewsToAnimate;
    public /* synthetic */ VolumeDialogOverscrollViewBinder this$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        for (View view : this.$viewsToAnimate) {
            view.setTranslationY(f);
        }
    }
}
