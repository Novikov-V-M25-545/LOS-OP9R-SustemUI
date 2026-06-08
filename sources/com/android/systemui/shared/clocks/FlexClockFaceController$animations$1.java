package com.android.systemui.shared.clocks;

import android.util.MathUtils;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.android.systemui.animation.AxisDefinition;
import com.android.systemui.animation.GSFAxes;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFontAxis;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPositionAnimationArgs;
import com.android.systemui.shared.clocks.FlexClockController;
import com.android.systemui.shared.clocks.view.FlexClockTextView;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockFaceController$animations$1 implements ClockAnimations {
    public /* synthetic */ FlexClockFaceController this$0;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void charge() {
        this.this$0.layerController.getAnimations().charge();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void doze(float f) {
        this.this$0.layerController.getAnimations().doze(f);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void enter() {
        this.this$0.layerController.getAnimations().enter();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void fold(float f) {
        this.this$0.layerController.getAnimations().fold(f);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onFidgetTap(float f, float f2) {
        this.this$0.layerController.getAnimations().onFidgetTap(f, f2);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onFontAxesChanged(ClockAxisStyle clockAxisStyle) {
        ClockFontAxis.Companion companion = ClockFontAxis.Companion;
        List list = FlexClockController.FONT_AXES;
        FlexClockFaceController flexClockFaceController = this.this$0;
        ClockAxisStyle clockAxisStyle2 = new ClockAxisStyle(companion.merge(FlexClockController.Companion.getDefaultAxes(flexClockFaceController.clockCtx.settings), clockAxisStyle));
        if (!flexClockFaceController.isLargeClock) {
            AxisDefinition axisDefinition = GSFAxes.WEIGHT;
            Float f = clockAxisStyle2.get("wdth");
            float fFloatValue = f != null ? f.floatValue() : 100.0f;
            LayerConfig layerConfig = FlexClockFaceController.SMALL_LAYER_CONFIG;
            if (fFloatValue > 120.0f) {
                clockAxisStyle2.set("wdth", 120.0f);
            }
        }
        flexClockFaceController.layerController.getAnimations().onFontAxesChanged(clockAxisStyle2);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onPickerCarouselSwiping(float f) {
        FlexClockFaceController flexClockFaceController = this.this$0;
        FlexClockViewController flexClockViewController = flexClockFaceController.layerController;
        if (flexClockFaceController.isLargeClock) {
            flexClockViewController.getView().setTranslationY((flexClockFaceController.keyguardLargeClockTopMargin / 2.0f) * f);
        }
        flexClockViewController.getAnimations().onPickerCarouselSwiping(f);
        flexClockViewController.getView().invalidate();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onPositionAnimated(ClockPositionAnimationArgs clockPositionAnimationArgs) {
        FlexClockFaceController flexClockFaceController = this.this$0;
        FlexClockViewController flexClockViewController = flexClockFaceController.layerController;
        flexClockViewController.getAnimations().onPositionAnimated(clockPositionAnimationArgs);
        if (flexClockFaceController.isLargeClock) {
            View view = flexClockViewController.getView();
            FlexClockViewGroup flexClockViewGroup = view instanceof FlexClockViewGroup ? (FlexClockViewGroup) view : null;
            if (flexClockViewGroup != null) {
                int left = flexClockViewGroup.getLeft() - clockPositionAnimationArgs.getFromLeft();
                int i = 0;
                List list = flexClockViewGroup.isLayoutRtl() == (flexClockViewGroup.isLayoutRtl() == (left < 0)) ? FlexClockViewGroup.STEP_LEFT_DELAYS : FlexClockViewGroup.STEP_RIGHT_DELAYS;
                for (Object obj : flexClockViewGroup.getChildViews()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                        throw null;
                    }
                    flexClockViewGroup.digitOffsets.put(Integer.valueOf(((FlexClockTextView) obj).getId()), Float.valueOf((((PathInterpolator) FlexClockViewGroup.STEP_INTERPOLATOR).getInterpolation(MathUtils.constrainedMap(0.0f, 1.0f, ((Number) list.get(i)).floatValue(), ((Number) list.get(i)).floatValue() + FlexClockViewGroup.STEP_ANIMATION_TIME, clockPositionAnimationArgs.getFraction())) - 1) * left));
                    i = i2;
                }
                flexClockViewGroup.invalidate();
            }
        }
    }
}
