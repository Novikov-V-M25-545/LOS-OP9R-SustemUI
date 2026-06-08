package com.android.systemui.dagger;

import android.hardware.SensorPrivacyManager;
import com.android.systemui.statusbar.policy.SensorPrivacyControllerImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ReferenceSystemUIModule_ProvideSensorPrivacyControllerFactory implements Provider {
    public static SensorPrivacyControllerImpl provideSensorPrivacyController(SensorPrivacyManager sensorPrivacyManager) {
        SensorPrivacyControllerImpl sensorPrivacyControllerImpl = new SensorPrivacyControllerImpl();
        sensorPrivacyControllerImpl.mListeners = new ArrayList(1);
        sensorPrivacyControllerImpl.mLock = new Object();
        VarHandle.storeStoreFence();
        sensorPrivacyControllerImpl.mSensorPrivacyEnabled = sensorPrivacyManager.isAllSensorPrivacyEnabled();
        sensorPrivacyManager.addAllSensorPrivacyListener(sensorPrivacyControllerImpl);
        return sensorPrivacyControllerImpl;
    }
}
