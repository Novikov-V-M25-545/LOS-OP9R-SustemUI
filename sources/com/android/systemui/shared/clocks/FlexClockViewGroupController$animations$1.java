package com.android.systemui.shared.clocks;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.customization.clocks.DigitTranslateAnimator;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPositionAnimationArgs;
import com.android.systemui.shared.clocks.view.FlexClockTextView;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup$$ExternalSyntheticLambda1;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup$animateCharge$2$1$1;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockViewGroupController$animations$1 implements ClockAnimations {
    public boolean hasFontAxes;
    public /* synthetic */ FlexClockViewGroupController this$0;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void charge() {
        FlexClockViewGroup flexClockViewGroup = this.this$0.view;
        Iterator it = flexClockViewGroup.getChildViews().iterator();
        while (it.hasNext()) {
            ((FlexClockTextView) it.next()).animateCharge();
        }
        for (FlexClockTextView flexClockTextView : flexClockViewGroup.getChildViews()) {
            DigitTranslateAnimator digitTranslateAnimator = flexClockTextView.digitTranslateAnimator;
            if (digitTranslateAnimator != null) {
                boolean z = flexClockViewGroup.isAnimationEnabled;
                Interpolator interpolator = Interpolators.EMPHASIZED;
                FlexClockViewGroup$animateCharge$2$1$1 flexClockViewGroup$animateCharge$2$1$1 = new FlexClockViewGroup$animateCharge$2$1$1();
                flexClockViewGroup$animateCharge$2$1$1.this$0 = flexClockViewGroup;
                flexClockViewGroup$animateCharge$2$1$1.$textView = flexClockTextView;
                flexClockViewGroup$animateCharge$2$1$1.$it = digitTranslateAnimator;
                VarHandle.storeStoreFence();
                Interpolator interpolator2 = FlexClockViewGroup.STEP_INTERPOLATOR;
                DigitTranslateAnimator.m964animatePositionu3Bl9h0$default(digitTranslateAnimator, z, 300L, interpolator, FlexClockViewGroup.Companion.m2567updateDirectionalTargetTranslate3VAJFok(flexClockTextView.getId(), flexClockViewGroup.dozeFraction == 1.0f ? flexClockViewGroup.lockscreenTranslate : flexClockViewGroup.aodTranslate), flexClockViewGroup$animateCharge$2$1$1, 2);
            }
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void doze(float f) {
        FlexClockViewGroupController flexClockViewGroupController = this.this$0;
        FlexClockViewGroup flexClockViewGroup = flexClockViewGroupController.view;
        DefaultClockController$AnimationState defaultClockController$AnimationState = flexClockViewGroupController.dozeState;
        Pair pairUpdate = defaultClockController$AnimationState.update(f);
        boolean zBooleanValue = ((Boolean) pairUpdate.component1()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pairUpdate.component2()).booleanValue();
        if (zBooleanValue) {
            boolean z = defaultClockController$AnimationState.isActive;
            boolean z2 = !zBooleanValue2;
            if (flexClockViewGroup.isDozeReadyToAnimate) {
                FlexClockViewGroup.animateDoze$executeDozeAnimation(flexClockViewGroup, z, z2);
            } else {
                FlexClockViewGroup$$ExternalSyntheticLambda1 flexClockViewGroup$$ExternalSyntheticLambda1 = new FlexClockViewGroup$$ExternalSyntheticLambda1();
                flexClockViewGroup$$ExternalSyntheticLambda1.f$0 = flexClockViewGroup;
                flexClockViewGroup$$ExternalSyntheticLambda1.f$1 = z;
                flexClockViewGroup$$ExternalSyntheticLambda1.f$2 = z2;
                VarHandle.storeStoreFence();
                flexClockViewGroup.onAnimateDoze = flexClockViewGroup$$ExternalSyntheticLambda1;
            }
        }
        flexClockViewGroup.dozeFraction = f;
        for (FlexClockTextView flexClockTextView : flexClockViewGroup.getChildViews()) {
            flexClockTextView.dozeFraction = flexClockViewGroup.dozeFraction;
            flexClockTextView.invalidate();
        }
        flexClockViewGroup.invalidate();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void enter() {
        FlexClockViewGroupController.access$refreshTime(this.this$0);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void fold(float f) {
        FlexClockViewGroupController.access$refreshTime(this.this$0);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onFidgetTap(float f, float f2) {
        this.this$0.view.m2566animateFidgetwKagnMU(VPointF.m2400constructorimpl(f, f2), true);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onFontAxesChanged(ClockAxisStyle clockAxisStyle) {
        FlexClockViewGroup flexClockViewGroup = this.this$0.view;
        boolean z = this.hasFontAxes;
        Iterator it = flexClockViewGroup.getChildViews().iterator();
        while (it.hasNext()) {
            ((FlexClockTextView) it.next()).updateAxes(clockAxisStyle, z);
        }
        flexClockViewGroup.requestLayout();
        this.hasFontAxes = true;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onPickerCarouselSwiping(float f) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onPositionAnimated(ClockPositionAnimationArgs clockPositionAnimationArgs) {
    }
}
