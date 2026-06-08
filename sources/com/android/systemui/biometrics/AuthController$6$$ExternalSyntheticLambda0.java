package com.android.systemui.biometrics;

import android.content.Context;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.util.concurrency.ExecutionImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthController$6$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AuthController.AnonymousClass6 f$0;
    public /* synthetic */ List f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AuthController.AnonymousClass6 anonymousClass6 = this.f$0;
        List list = this.f$1;
        AuthController authController = AuthController.this;
        ExecutionImpl executionImpl = authController.mExecution;
        executionImpl.assertIsMainThread();
        authController.mAllFingerprintAuthenticatorsRegistered = true;
        authController.mFpProps = list;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal : authController.mFpProps) {
            if (fingerprintSensorPropertiesInternal.isAnyUdfpsType()) {
                arrayList.add(fingerprintSensorPropertiesInternal);
            }
            if (fingerprintSensorPropertiesInternal.isAnySidefpsType()) {
                arrayList2.add(fingerprintSensorPropertiesInternal);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        authController.mUdfpsProps = arrayList;
        if (arrayList != null) {
            UdfpsController udfpsController = (UdfpsController) authController.mUdfpsControllerFactory.get();
            authController.mUdfpsController = udfpsController;
            AuthController.AnonymousClass3 anonymousClass3 = new AuthController.AnonymousClass3();
            anonymousClass3.this$0 = authController;
            VarHandle.storeStoreFence();
            udfpsController.mCallbacks.add(anonymousClass3);
            UdfpsController udfpsController2 = authController.mUdfpsController;
            AuthController$$ExternalSyntheticLambda3 authController$$ExternalSyntheticLambda3 = new AuthController$$ExternalSyntheticLambda3(0);
            authController$$ExternalSyntheticLambda3.f$0 = authController;
            VarHandle.storeStoreFence();
            udfpsController2.mAuthControllerUpdateUdfpsLocation = authController$$ExternalSyntheticLambda3;
            Context context = authController.mContext;
            UdfpsLogger udfpsLogger = (UdfpsLogger) authController.mUdfpsLogger.get();
            UdfpsDisplayMode udfpsDisplayMode = new UdfpsDisplayMode();
            udfpsDisplayMode.context = context;
            udfpsDisplayMode.execution = executionImpl;
            udfpsDisplayMode.authController = authController;
            udfpsDisplayMode.logger = udfpsLogger;
            VarHandle.storeStoreFence();
            udfpsController2.mUdfpsDisplayMode = udfpsDisplayMode;
            authController.mUdfpsBounds = ((FingerprintSensorPropertiesInternal) authController.mUdfpsProps.get(0)).getLocation().getRect();
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        authController.mSidefpsProps = arrayList2;
        authController.mFingerprintManager.registerBiometricStateListener(new AuthController.AnonymousClass4(authController, 0));
        authController.updateSensorLocations();
        Iterator it = ((HashSet) authController.mCallbacks).iterator();
        while (it.hasNext()) {
            ((AuthController.Callback) it.next()).onAllAuthenticatorsRegistered(2);
        }
    }
}
