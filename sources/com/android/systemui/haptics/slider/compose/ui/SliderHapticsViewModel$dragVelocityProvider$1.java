package com.android.systemui.haptics.slider.compose.ui;

import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.unit.Velocity;
import com.android.systemui.haptics.slider.SliderDragVelocityProvider;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderHapticsViewModel$dragVelocityProvider$1 implements SliderDragVelocityProvider {
    public /* synthetic */ SliderHapticsViewModel this$0;

    @Override // com.android.systemui.haptics.slider.SliderDragVelocityProvider
    public final float getTrackedVelocity() {
        float fM778getYimpl;
        SliderHapticsViewModel sliderHapticsViewModel = this.this$0;
        long j = sliderHapticsViewModel.maxVelocity;
        VelocityTracker velocityTracker = sliderHapticsViewModel.velocityTracker;
        int iOrdinal = sliderHapticsViewModel.orientation.ordinal();
        if (iOrdinal == 0) {
            fM778getYimpl = Velocity.m778getYimpl(velocityTracker.m541calculateVelocityAH228Gc(j));
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            fM778getYimpl = Velocity.m777getXimpl(velocityTracker.m541calculateVelocityAH228Gc(j));
        }
        return Math.abs(fM778getYimpl);
    }
}
