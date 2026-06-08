package com.android.systemui.statusbar.policy;

import android.hardware.SensorPrivacyManager;
import android.util.ArraySet;
import android.util.SparseBooleanArray;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.util.ListenerSet;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IndividualSensorPrivacyControllerImpl implements IndividualSensorPrivacyController {
    public static final int[] SENSORS = {2, 1};
    public ListenerSet mCallbacks;
    public SparseBooleanArray mHardwareToggleState;
    public SensorPrivacyManager mSensorPrivacyManager;
    public SparseBooleanArray mSoftwareToggleState;
    public UserTracker mUserTracker;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements SensorPrivacyManager.OnSensorPrivacyChangedListener {
        public /* synthetic */ IndividualSensorPrivacyControllerImpl this$0;

        public final void onSensorPrivacyChanged(int i, boolean z) {
        }

        public final void onSensorPrivacyChanged(SensorPrivacyManager.OnSensorPrivacyChangedListener.SensorPrivacyChangedParams sensorPrivacyChangedParams) {
            IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = this.this$0;
            int sensor = sensorPrivacyChangedParams.getSensor();
            int toggleType = sensorPrivacyChangedParams.getToggleType();
            boolean zIsEnabled = sensorPrivacyChangedParams.isEnabled();
            if (toggleType == 1) {
                individualSensorPrivacyControllerImpl.mSoftwareToggleState.put(sensor, zIsEnabled);
            } else if (toggleType == 2) {
                individualSensorPrivacyControllerImpl.mHardwareToggleState.put(sensor, zIsEnabled);
            }
            Iterator it = new ArraySet(individualSensorPrivacyControllerImpl.mCallbacks).iterator();
            while (it.hasNext()) {
                ((IndividualSensorPrivacyController.Callback) it.next()).onSensorBlockedChanged(sensor, individualSensorPrivacyControllerImpl.isSensorBlocked(sensor));
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.mCallbacks.addIfAbsent((IndividualSensorPrivacyController.Callback) obj);
    }

    public final boolean isSensorBlocked(int i) {
        return this.mSoftwareToggleState.get(i, false) || this.mHardwareToggleState.get(i, false);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mCallbacks.remove((IndividualSensorPrivacyController.Callback) obj);
    }

    public final void setSensorBlocked(int i, int i2, boolean z) {
        this.mSensorPrivacyManager.setSensorPrivacyForProfileGroup(i, i2, z, ((UserTrackerImpl) this.mUserTracker).getUserId());
    }
}
