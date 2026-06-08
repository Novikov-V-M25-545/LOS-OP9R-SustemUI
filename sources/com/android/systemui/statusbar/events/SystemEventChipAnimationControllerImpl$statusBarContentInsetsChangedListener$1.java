package com.android.systemui.statusbar.events;

import android.graphics.Rect;
import android.widget.FrameLayout;
import androidx.core.animation.ValueAnimator;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.util.leak.RotationUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1 implements StatusBarContentInsetsChangedListener {
    public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener
    public final void onStatusBarContentInsetsChanged() {
        SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl = this.this$0;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) systemEventChipAnimationControllerImpl.contentInsetsProvider;
        Rect statusBarContentAreaForRotation = statusBarContentInsetsProviderImpl.getStatusBarContentAreaForRotation(RotationUtils.getExactRotation(statusBarContentInsetsProviderImpl.context));
        FrameLayout frameLayout = systemEventChipAnimationControllerImpl.animationWindowView;
        if (frameLayout == null) {
            frameLayout = null;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.height = statusBarContentAreaForRotation.height();
        FrameLayout frameLayout2 = systemEventChipAnimationControllerImpl.animationWindowView;
        (frameLayout2 != null ? frameLayout2 : null).setLayoutParams(layoutParams);
        BackgroundAnimatableView backgroundAnimatableView = systemEventChipAnimationControllerImpl.currentAnimatedView;
        if (backgroundAnimatableView != null) {
            systemEventChipAnimationControllerImpl.updateChipBounds(backgroundAnimatableView, statusBarContentAreaForRotation);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
            valueAnimatorOfInt.setDuration(0L);
            SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1 systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1 = new SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1();
            systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1.this$0 = systemEventChipAnimationControllerImpl;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1);
            valueAnimatorOfInt.start(false);
        }
    }
}
