package com.android.systemui.statusbar.events;

import android.view.View;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.util.leak.RotationUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemEventChipAnimationControllerImpl$prepareChipAnimation$1$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ BackgroundAnimatableView $it;
    public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.this$0.measure(view);
        SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl = this.this$0;
        BackgroundAnimatableView backgroundAnimatableView = this.$it;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) systemEventChipAnimationControllerImpl.contentInsetsProvider;
        systemEventChipAnimationControllerImpl.updateChipBounds(backgroundAnimatableView, statusBarContentInsetsProviderImpl.getStatusBarContentAreaForRotation(RotationUtils.getExactRotation(statusBarContentInsetsProviderImpl.context)));
        view.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
