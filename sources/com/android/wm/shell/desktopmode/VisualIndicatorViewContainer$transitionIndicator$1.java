package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;
import com.android.wm.shell.desktopmode.VisualIndicatorViewContainer;
import com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualIndicatorViewContainer$transitionIndicator$1 implements Runnable {
    public /* synthetic */ DesktopModeVisualIndicator.IndicatorType $currentType;
    public /* synthetic */ DisplayController $displayController;
    public /* synthetic */ DesktopModeVisualIndicator.IndicatorType $newType;
    public /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
    public /* synthetic */ VisualIndicatorViewContainer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayLayout displayLayout = this.$displayController.getDisplayLayout(this.$taskInfo.displayId);
        if (displayLayout == null) {
            throw new IllegalStateException(("Expected to find DisplayLayout for taskId" + this.$taskInfo.taskId + ".").toString());
        }
        DesktopModeVisualIndicator.IndicatorType indicatorType = this.$currentType;
        DesktopModeVisualIndicator.IndicatorType indicatorType2 = DesktopModeVisualIndicator.IndicatorType.NO_INDICATOR;
        if (indicatorType == indicatorType2) {
            VisualIndicatorViewContainer visualIndicatorViewContainer = this.this$0;
            visualIndicatorViewContainer.fadeInIndicatorInternal(displayLayout, this.$newType, this.$taskInfo.displayId, visualIndicatorViewContainer.snapEventHandler);
            return;
        }
        if (this.$newType == indicatorType2) {
            VisualIndicatorViewContainer visualIndicatorViewContainer2 = this.this$0;
            visualIndicatorViewContainer2.fadeOutIndicator(displayLayout, indicatorType, null, this.$taskInfo.displayId, visualIndicatorViewContainer2.snapEventHandler);
            return;
        }
        DesktopModeVisualIndicator.IndicatorType indicatorTypeValueOf = DesktopModeVisualIndicator.IndicatorType.valueOf(indicatorType.name());
        VisualIndicatorViewContainer visualIndicatorViewContainer3 = this.this$0;
        View view = visualIndicatorViewContainer3.indicatorView;
        if (view == null) {
            return;
        }
        int i = VisualIndicatorViewContainer.VisualIndicatorAnimator.$r8$clinit;
        DesktopModeVisualIndicator.IndicatorType indicatorType3 = this.$newType;
        BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider = visualIndicatorViewContainer3.bubbleBoundsProvider;
        int i2 = this.$taskInfo.displayId;
        SnapEventHandler snapEventHandler = visualIndicatorViewContainer3.snapEventHandler;
        VisualIndicatorViewContainer.VisualIndicatorAnimator visualIndicatorAnimator = new VisualIndicatorViewContainer.VisualIndicatorAnimator(view, VisualIndicatorViewContainer.VisualIndicatorAnimator.Companion.getIndicatorBounds(displayLayout, indicatorTypeValueOf, bubbleDropTargetBoundsProvider, i2, snapEventHandler), VisualIndicatorViewContainer.VisualIndicatorAnimator.Companion.getIndicatorBounds(displayLayout, indicatorType3, bubbleDropTargetBoundsProvider, i2, snapEventHandler));
        visualIndicatorAnimator.setInterpolator(new DecelerateInterpolator());
        VisualIndicatorViewContainer.VisualIndicatorAnimator.Companion.setupIndicatorAnimation(visualIndicatorAnimator, VisualIndicatorViewContainer.VisualIndicatorAnimator.AlphaAnimType.ALPHA_NO_CHANGE_ANIM);
        visualIndicatorAnimator.start();
    }
}
