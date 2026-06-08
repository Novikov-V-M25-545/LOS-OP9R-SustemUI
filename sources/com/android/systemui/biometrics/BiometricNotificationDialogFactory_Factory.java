package com.android.systemui.biometrics;

import android.content.res.Resources;
import android.hardware.face.FaceManager;
import android.hardware.fingerprint.FingerprintManager;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricNotificationDialogFactory_Factory implements Provider {
    public static BiometricNotificationDialogFactory newInstance(Resources resources, SystemUIDialog.Factory factory, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl, FingerprintManager fingerprintManager, FaceManager faceManager) {
        BiometricNotificationDialogFactory biometricNotificationDialogFactory = new BiometricNotificationDialogFactory();
        biometricNotificationDialogFactory.mResources = resources;
        biometricNotificationDialogFactory.mSystemUIDialogFactory = factory;
        biometricNotificationDialogFactory.mDialogContextInteractor = shadeDialogContextInteractorImpl;
        biometricNotificationDialogFactory.mFingerprintManager = fingerprintManager;
        biometricNotificationDialogFactory.mFaceManager = faceManager;
        VarHandle.storeStoreFence();
        return biometricNotificationDialogFactory;
    }
}
