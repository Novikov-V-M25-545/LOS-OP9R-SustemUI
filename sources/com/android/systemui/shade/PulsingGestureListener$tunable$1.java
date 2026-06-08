package com.android.systemui.shade;

import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.tuner.TunerService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PulsingGestureListener$tunable$1 implements TunerService.Tunable {
    public /* synthetic */ UserTracker $userTracker;
    public /* synthetic */ PulsingGestureListener this$0;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        UserTracker userTracker = this.$userTracker;
        PulsingGestureListener pulsingGestureListener = this.this$0;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1415590690) {
                if (str.equals("double_tap_to_wake")) {
                    pulsingGestureListener.doubleTapEnabledNative = TunerService.parseIntegerSwitch(str2, false);
                }
            } else if (iHashCode == 417936100) {
                if (str.equals("doze_tap_gesture")) {
                    pulsingGestureListener.singleTapEnabled = pulsingGestureListener.ambientDisplayConfiguration.tapGestureEnabled(((UserTrackerImpl) userTracker).getUserId());
                }
            } else if (iHashCode == 1073289638 && str.equals("doze_pulse_on_double_tap")) {
                pulsingGestureListener.doubleTapEnabled = pulsingGestureListener.ambientDisplayConfiguration.doubleTapGestureEnabled(((UserTrackerImpl) userTracker).getUserId());
            }
        }
    }
}
