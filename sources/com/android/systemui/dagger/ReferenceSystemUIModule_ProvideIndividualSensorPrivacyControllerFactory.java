package com.android.systemui.dagger;

import android.hardware.SensorPrivacyManager;
import android.util.SparseBooleanArray;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.util.ListenerSet;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ReferenceSystemUIModule_ProvideIndividualSensorPrivacyControllerFactory implements Provider {
    public static IndividualSensorPrivacyControllerImpl provideIndividualSensorPrivacyController(SensorPrivacyManager sensorPrivacyManager, UserTracker userTracker) {
        IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = new IndividualSensorPrivacyControllerImpl();
        individualSensorPrivacyControllerImpl.mSoftwareToggleState = new SparseBooleanArray();
        individualSensorPrivacyControllerImpl.mHardwareToggleState = new SparseBooleanArray();
        individualSensorPrivacyControllerImpl.mCallbacks = new ListenerSet();
        individualSensorPrivacyControllerImpl.mSensorPrivacyManager = sensorPrivacyManager;
        individualSensorPrivacyControllerImpl.mUserTracker = userTracker;
        VarHandle.storeStoreFence();
        IndividualSensorPrivacyControllerImpl.AnonymousClass1 anonymousClass1 = new IndividualSensorPrivacyControllerImpl.AnonymousClass1();
        anonymousClass1.this$0 = individualSensorPrivacyControllerImpl;
        VarHandle.storeStoreFence();
        sensorPrivacyManager.addSensorPrivacyListener(anonymousClass1);
        for (int i = 0; i < 2; i++) {
            int i2 = IndividualSensorPrivacyControllerImpl.SENSORS[i];
            boolean zIsSensorPrivacyEnabled = individualSensorPrivacyControllerImpl.mSensorPrivacyManager.isSensorPrivacyEnabled(1, i2);
            boolean zIsSensorPrivacyEnabled2 = individualSensorPrivacyControllerImpl.mSensorPrivacyManager.isSensorPrivacyEnabled(2, i2);
            individualSensorPrivacyControllerImpl.mSoftwareToggleState.put(i2, zIsSensorPrivacyEnabled);
            individualSensorPrivacyControllerImpl.mHardwareToggleState.put(i2, zIsSensorPrivacyEnabled2);
        }
        return individualSensorPrivacyControllerImpl;
    }
}
