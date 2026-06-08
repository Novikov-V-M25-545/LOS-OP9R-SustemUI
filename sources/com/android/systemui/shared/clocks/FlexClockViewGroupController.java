package com.android.systemui.shared.clocks;

import android.graphics.Rect;
import android.view.View;
import com.android.systemui.animation.TextAnimator;
import com.android.systemui.customization.clocks.ClockContext;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.customization.clocks.utils.PaintUtils;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import com.android.systemui.shared.clocks.view.FlexClockTextView;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockViewGroupController implements FlexClockViewController {
    public FlexClockViewGroupController$animations$1 animations;
    public ClockContext clockCtx;
    public DefaultClockController$AnimationState dozeState;
    public FlexClockViewGroupController$events$1 events;
    public FlexClockViewGroupController$faceEvents$1 faceEvents;
    public List layerControllers;
    public FlexClockViewGroup onViewBoundsChanged$receiver;
    public FlexClockViewGroup onViewMaxSizeChanged$receiver;
    public FlexClockViewGroup view;

    public static final void _init_$createController(FlexClockViewGroupController flexClockViewGroupController, LayerConfig layerConfig) {
        FlexClockTextViewController flexClockTextViewController = new FlexClockTextViewController(flexClockViewGroupController.clockCtx, layerConfig, true);
        flexClockViewGroupController.view.addView(flexClockTextViewController.view);
        flexClockViewGroupController.layerControllers.add(flexClockTextViewController);
    }

    public static final void access$refreshTime(FlexClockViewGroupController flexClockViewGroupController) {
        Iterator it = flexClockViewGroupController.layerControllers.iterator();
        while (it.hasNext()) {
            ((FlexClockViewController) it.next()).getFaceEvents().onTimeTick();
        }
        FlexClockViewGroup flexClockViewGroup = flexClockViewGroupController.view;
        ClockLogger logger = flexClockViewGroup.getLogger();
        logger.getClass();
        Logger.d$default(logger, "refreshTime()", null, 2, null);
        for (FlexClockTextView flexClockTextView : flexClockViewGroup.getChildViews()) {
            flexClockTextView.getClass();
            Rect rect = PaintUtils.tempRect;
            flexClockTextView.textBounds = PaintUtils.m965getTextBoundsiONtfk4(flexClockTextView.lockScreenPaint, flexClockTextView.getText());
            flexClockTextView.updateAnimationTextBounds();
            if (flexClockTextView.getLayout() == null) {
                flexClockTextView.requestLayout();
            } else {
                TextAnimator textAnimator = flexClockTextView.textAnimator;
                if (textAnimator == null) {
                    textAnimator = null;
                }
                textAnimator.updateLayout(flexClockTextView.getLayout(), -1.0f);
            }
        }
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final ClockAnimations getAnimations() {
        return this.animations;
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final ClockEvents getEvents() {
        return this.events;
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final ClockFaceEvents getFaceEvents() {
        return this.faceEvents;
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final View getView() {
        return this.view;
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final void setOnViewBoundsChanged(Function1 function1) {
        this.onViewBoundsChanged$receiver.onViewBoundsChanged = function1;
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final void setOnViewMaxSizeChanged(Function1 function1) {
        this.onViewMaxSizeChanged$receiver.onViewMaxSizeChanged = function1;
    }
}
