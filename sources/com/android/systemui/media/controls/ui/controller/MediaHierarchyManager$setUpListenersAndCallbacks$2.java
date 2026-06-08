package com.android.systemui.media.controls.ui.controller;

import android.view.animation.PathInterpolator;
import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaHierarchyManager$setUpListenersAndCallbacks$2 implements StatusBarStateController.StateListener {
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozeAmountChanged(float f, float f2) {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        boolean z = (f == 0.0f || f == 1.0f) ? false : true;
        if (mediaHierarchyManager.dozeAnimationRunning != z) {
            mediaHierarchyManager.dozeAnimationRunning = z;
            if (z) {
                return;
            }
            MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, false, 3);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        if (z) {
            MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, false, 3);
            mediaHierarchyManager.setQsExpanded(false);
            MediaCarouselController mediaCarouselController = mediaHierarchyManager.mediaCarouselController;
            PathInterpolator pathInterpolator = MediaCarouselController.TRANSFORM_BEZIER;
            mediaCarouselController.getClass();
            MediaCarouselController.closeGuts(true);
        } else if (mediaHierarchyManager.dozeAnimationRunning) {
            mediaHierarchyManager.dozeAnimationRunning = false;
            MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, false, 3);
        }
        mediaHierarchyManager.updateUserVisibility();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onExpandedChanged(boolean z) {
        this.this$0.updateUserVisibility();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        mediaHierarchyManager.updateTargetState();
        mediaHierarchyManager.updateUserVisibility();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStatePreChange(int i, int i2) {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        if (i2 == 2 && i == 1 && mediaHierarchyManager.fullShadeTransitionProgress < 1.0f) {
            mediaHierarchyManager.setTransitionToFullShadeAmount(mediaHierarchyManager.distanceForFullShadeTransition);
        }
        mediaHierarchyManager.statusbarState = i2;
        MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, false, 3);
    }
}
