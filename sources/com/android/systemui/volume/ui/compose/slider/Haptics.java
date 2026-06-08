package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.foundation.gestures.Orientation;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.haptics.ui.VolumeHapticsConfigs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface Haptics {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Disabled implements Haptics {
        public static final Disabled INSTANCE = new Disabled();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Disabled);
        }

        public final int hashCode() {
            return -141871110;
        }

        public final String toString() {
            return "Disabled";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Enabled implements Haptics {
        public final VolumeHapticsConfigs hapticConfigs;
        public final SliderHapticsViewModel.Factory hapticsViewModelFactory;
        public final Orientation orientation;

        public Enabled(SliderHapticsViewModel.Factory factory, VolumeHapticsConfigs volumeHapticsConfigs, Orientation orientation) {
            this.hapticsViewModelFactory = factory;
            this.hapticConfigs = volumeHapticsConfigs;
            this.orientation = orientation;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Enabled)) {
                return false;
            }
            Enabled enabled = (Enabled) obj;
            return Intrinsics.areEqual(this.hapticsViewModelFactory, enabled.hapticsViewModelFactory) && Intrinsics.areEqual(this.hapticConfigs, enabled.hapticConfigs) && this.orientation == enabled.orientation;
        }

        public final int hashCode() {
            return this.orientation.hashCode() + ((this.hapticConfigs.hashCode() + (this.hapticsViewModelFactory.hashCode() * 31)) * 31);
        }

        public final boolean isDiscrete() {
            return !(this.hapticConfigs.hapticFeedbackConfig.sliderStepSize == 0.0f);
        }

        public final String toString() {
            return "Enabled(hapticsViewModelFactory=" + this.hapticsViewModelFactory + ", hapticConfigs=" + this.hapticConfigs + ", orientation=" + this.orientation + ")";
        }
    }
}
