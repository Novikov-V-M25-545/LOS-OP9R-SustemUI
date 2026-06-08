package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import android.view.animation.PathInterpolator;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInputEventsInteractor;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogOverscrollViewModel {
    public VolumeDialogSliderInputEventsInteractor inputEventsInteractor;
    public float maxDeviation;
    public PathInterpolator offsetInterpolator;
    public ChannelFlowTransformLatest overscrollEvent;
    public StateFlowImpl sliderValue;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OverscrollEventModel {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Animate implements OverscrollEventModel {
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Animate) && Float.compare(0.0f, 0.0f) == 0;
            }

            public final int hashCode() {
                return Float.hashCode(0.0f);
            }

            public final String toString() {
                return "Animate(targetOffsetPx=0.0)";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Move implements OverscrollEventModel {
            public float touchOffsetPx;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Move) && Float.compare(this.touchOffsetPx, ((Move) obj).touchOffsetPx) == 0;
            }

            public final int hashCode() {
                return Float.hashCode(this.touchOffsetPx);
            }

            public final String toString() {
                return "Move(touchOffsetPx=" + this.touchOffsetPx + ")";
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Slider {
        public float max;
        public float min;
        public float value;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Slider)) {
                return false;
            }
            Slider slider = (Slider) obj;
            return Float.compare(this.value, slider.value) == 0 && Float.compare(this.min, slider.min) == 0 && Float.compare(this.max, slider.max) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.max) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.value) * 31, this.min, 31);
        }

        public final String toString() {
            float f = this.value;
            float f2 = this.min;
            return DpCornerSize$$ExternalSyntheticOutline0.m(CubicBezierEasing$$ExternalSyntheticOutline0.m("Slider(value=", f, ", min=", f2, ", max="), this.max, ")");
        }
    }
}
