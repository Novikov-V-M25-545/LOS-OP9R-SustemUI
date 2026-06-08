package com.android.systemui.volume.dialog.ui.binder;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogViewBinder$animateVisibility$animation$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ boolean $isLeft;
    public /* synthetic */ View $view;
    public /* synthetic */ VolumeDialogViewBinder this$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        VolumeDialogViewBinder volumeDialogViewBinder = this.this$0;
        View view = this.$view;
        boolean z = this.$isLeft;
        volumeDialogViewBinder.getClass();
        VolumeDialogViewBinder.applyAnimationProgress(view, f, z);
    }
}
