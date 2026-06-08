package com.android.systemui.shared.clocks;

import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPositionAnimationArgs;
import com.android.systemui.shared.clocks.view.FlexClockTextView;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockTextViewController$animations$1 implements ClockAnimations {
    public boolean hasFontAxes;
    public /* synthetic */ FlexClockTextViewController this$0;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void charge() {
        this.this$0.view.animateCharge();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void doze(float f) {
        FlexClockTextViewController flexClockTextViewController = this.this$0;
        FlexClockTextView flexClockTextView = flexClockTextViewController.view;
        DefaultClockController$AnimationState defaultClockController$AnimationState = flexClockTextViewController.dozeState;
        if (defaultClockController$AnimationState == null) {
            DefaultClockController$AnimationState defaultClockController$AnimationState2 = new DefaultClockController$AnimationState(f);
            flexClockTextViewController.dozeState = defaultClockController$AnimationState2;
            flexClockTextView.animateDoze(defaultClockController$AnimationState2.isActive, false);
        } else {
            Pair pairUpdate = defaultClockController$AnimationState.update(f);
            boolean zBooleanValue = ((Boolean) pairUpdate.component1()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pairUpdate.component2()).booleanValue();
            if (zBooleanValue) {
                DefaultClockController$AnimationState defaultClockController$AnimationState3 = flexClockTextViewController.dozeState;
                defaultClockController$AnimationState3.getClass();
                flexClockTextView.animateDoze(defaultClockController$AnimationState3.isActive, !zBooleanValue2);
            }
        }
        flexClockTextView.dozeFraction = f;
        flexClockTextView.invalidate();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void enter() throws Exception {
        FlexClockTextViewController flexClockTextViewController = this.this$0;
        FlexClockTextViewController.access$applyLayout(flexClockTextViewController);
        flexClockTextViewController.refreshTime();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void fold(float f) throws Exception {
        FlexClockTextViewController flexClockTextViewController = this.this$0;
        FlexClockTextViewController.access$applyLayout(flexClockTextViewController);
        flexClockTextViewController.refreshTime();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onFidgetTap(float f, float f2) {
        this.this$0.view.m967animateFidgetwKagnMU(VPointF.m2400constructorimpl(f, f2), true);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onFontAxesChanged(ClockAxisStyle clockAxisStyle) {
        this.this$0.view.updateAxes(clockAxisStyle, this.hasFontAxes);
        this.hasFontAxes = true;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onPickerCarouselSwiping(float f) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations
    public final void onPositionAnimated(ClockPositionAnimationArgs clockPositionAnimationArgs) {
    }
}
