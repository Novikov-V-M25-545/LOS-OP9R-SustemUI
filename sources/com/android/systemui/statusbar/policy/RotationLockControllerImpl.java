package com.android.systemui.statusbar.policy;

import com.android.internal.view.RotationPolicy;
import com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManagerImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.rotation.impl.RotationPolicyWrapperImpl;
import com.android.systemui.statusbar.policy.RotationLockController;
import com.android.systemui.util.wrapper.CameraRotationSettingProviderImpl;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RotationLockControllerImpl implements RotationLockController {
    public final Executor mBgExecutor;
    public final CopyOnWriteArrayList mCallbacks;
    public final CameraRotationSettingProviderImpl mCameraRotationSettingProvider;
    public final Executor mMainExecutor;
    public final RotationPolicyWrapperImpl mRotationPolicy;
    public final AnonymousClass1 mRotationPolicyListener;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.systemui.statusbar.policy.RotationLockControllerImpl$1] */
    public RotationLockControllerImpl(RotationPolicyWrapperImpl rotationPolicyWrapperImpl, CameraRotationSettingProviderImpl cameraRotationSettingProviderImpl, Optional optional, String[] strArr, Executor executor, Executor executor2) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.mCallbacks = copyOnWriteArrayList;
        this.mRotationPolicyListener = new RotationPolicy.RotationPolicyListener() { // from class: com.android.systemui.statusbar.policy.RotationLockControllerImpl.1
            public final void onChange() {
                RotationLockControllerImpl rotationLockControllerImpl = RotationLockControllerImpl.this;
                Executor executor3 = rotationLockControllerImpl.mBgExecutor;
                RotationLockControllerImpl$$ExternalSyntheticLambda0 rotationLockControllerImpl$$ExternalSyntheticLambda0 = new RotationLockControllerImpl$$ExternalSyntheticLambda0(1);
                rotationLockControllerImpl$$ExternalSyntheticLambda0.f$0 = rotationLockControllerImpl;
                VarHandle.storeStoreFence();
                executor3.execute(rotationLockControllerImpl$$ExternalSyntheticLambda0);
            }
        };
        this.mRotationPolicy = rotationPolicyWrapperImpl;
        this.mCameraRotationSettingProvider = cameraRotationSettingProviderImpl;
        int i = 0;
        boolean z = strArr.length > 0;
        if (z && optional.isPresent()) {
            copyOnWriteArrayList.add((RotationLockController.RotationLockControllerCallback) optional.get());
        }
        this.mBgExecutor = executor;
        this.mMainExecutor = executor2;
        RotationLockControllerImpl$$ExternalSyntheticLambda0 rotationLockControllerImpl$$ExternalSyntheticLambda0 = new RotationLockControllerImpl$$ExternalSyntheticLambda0(i);
        rotationLockControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(rotationLockControllerImpl$$ExternalSyntheticLambda0);
        if (z && optional.isPresent()) {
            DeviceStateRotationLockSettingController deviceStateRotationLockSettingController = (DeviceStateRotationLockSettingController) optional.get();
            DeviceStateAutoRotateSettingManagerImpl deviceStateAutoRotateSettingManagerImpl = deviceStateRotationLockSettingController.mDeviceStateAutoRotateSettingManager;
            LogBuffer logBuffer = deviceStateRotationLockSettingController.mLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("DSRotateLockSettingCon", LogLevel.VERBOSE, new DeviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda0(i), null);
            ((LogMessageImpl) logMessageObtain).bool1 = true;
            logBuffer.commit(logMessageObtain);
            DeviceStateRotationLockSettingController$$ExternalSyntheticLambda0 deviceStateRotationLockSettingController$$ExternalSyntheticLambda0 = new DeviceStateRotationLockSettingController$$ExternalSyntheticLambda0();
            deviceStateRotationLockSettingController$$ExternalSyntheticLambda0.f$0 = deviceStateRotationLockSettingController;
            VarHandle.storeStoreFence();
            deviceStateRotationLockSettingController.mDeviceStateCallback = deviceStateRotationLockSettingController$$ExternalSyntheticLambda0;
            deviceStateRotationLockSettingController.mDeviceStateManager.registerCallback(deviceStateRotationLockSettingController.mMainExecutor, deviceStateRotationLockSettingController$$ExternalSyntheticLambda0);
            DeviceStateRotationLockSettingController$$ExternalSyntheticLambda1 deviceStateRotationLockSettingController$$ExternalSyntheticLambda1 = new DeviceStateRotationLockSettingController$$ExternalSyntheticLambda1();
            deviceStateRotationLockSettingController$$ExternalSyntheticLambda1.f$0 = deviceStateRotationLockSettingController;
            VarHandle.storeStoreFence();
            deviceStateAutoRotateSettingManagerImpl.mSettingListeners.add(deviceStateRotationLockSettingController$$ExternalSyntheticLambda1);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        RotationLockController.RotationLockControllerCallback rotationLockControllerCallback = (RotationLockController.RotationLockControllerCallback) obj;
        this.mCallbacks.add(rotationLockControllerCallback);
        Executor executor = this.mBgExecutor;
        RotationLockControllerImpl$$ExternalSyntheticLambda2 rotationLockControllerImpl$$ExternalSyntheticLambda2 = new RotationLockControllerImpl$$ExternalSyntheticLambda2();
        rotationLockControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        rotationLockControllerImpl$$ExternalSyntheticLambda2.f$1 = rotationLockControllerCallback;
        VarHandle.storeStoreFence();
        executor.execute(rotationLockControllerImpl$$ExternalSyntheticLambda2);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mCallbacks.remove((RotationLockController.RotationLockControllerCallback) obj);
    }
}
