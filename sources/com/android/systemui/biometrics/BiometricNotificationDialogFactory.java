package com.android.systemui.biometrics;

import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.face.FaceManager;
import android.hardware.fingerprint.FingerprintManager;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricNotificationDialogFactory {
    public ShadeDialogContextInteractorImpl mDialogContextInteractor;
    public FaceManager mFaceManager;
    public FingerprintManager mFingerprintManager;
    public Resources mResources;
    public SystemUIDialog.Factory mSystemUIDialogFactory;

    public final SystemUIDialog createReenrollDialog(int i, BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0, BiometricSourceType biometricSourceType, boolean z) {
        SystemUIDialog systemUIDialogCreate = this.mSystemUIDialogFactory.create(this.mDialogContextInteractor.getContext());
        if (biometricSourceType == BiometricSourceType.FACE) {
            systemUIDialogCreate.setTitle(this.mResources.getString(R.string.face_re_enroll_dialog_title));
            systemUIDialogCreate.setMessage(this.mResources.getString(R.string.face_re_enroll_dialog_content));
        } else if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            systemUIDialogCreate.setTitle(this.mResources.getString(R.string.fingerprint_re_enroll_dialog_title));
            if (this.mFingerprintManager.getEnrolledFingerprints().size() == 1) {
                systemUIDialogCreate.setMessage(this.mResources.getString(R.string.fingerprint_re_enroll_dialog_content_singular));
            } else {
                systemUIDialogCreate.setMessage(this.mResources.getString(R.string.fingerprint_re_enroll_dialog_content));
            }
        }
        BiometricNotificationDialogFactory$$ExternalSyntheticLambda0 biometricNotificationDialogFactory$$ExternalSyntheticLambda0 = new BiometricNotificationDialogFactory$$ExternalSyntheticLambda0();
        biometricNotificationDialogFactory$$ExternalSyntheticLambda0.f$0 = this;
        biometricNotificationDialogFactory$$ExternalSyntheticLambda0.f$1 = i;
        biometricNotificationDialogFactory$$ExternalSyntheticLambda0.f$2 = biometricSourceType;
        biometricNotificationDialogFactory$$ExternalSyntheticLambda0.f$3 = biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setPositiveButton(R.string.biometric_re_enroll_dialog_confirm, biometricNotificationDialogFactory$$ExternalSyntheticLambda0);
        if (!z) {
            systemUIDialogCreate.setNegativeButton(R.string.biometric_re_enroll_dialog_cancel, new BiometricNotificationDialogFactory$$ExternalSyntheticLambda1(), true);
        }
        systemUIDialogCreate.setCanceledOnTouchOutside(!z);
        return systemUIDialogCreate;
    }

    public final SystemUIDialog createReenrollFailureDialog(BiometricSourceType biometricSourceType) {
        SystemUIDialog systemUIDialogCreate = this.mSystemUIDialogFactory.create(this.mDialogContextInteractor.getContext());
        if (biometricSourceType == BiometricSourceType.FACE) {
            systemUIDialogCreate.setMessage(this.mResources.getString(R.string.face_reenroll_failure_dialog_content));
        } else if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            systemUIDialogCreate.setMessage(this.mResources.getString(R.string.fingerprint_reenroll_failure_dialog_content));
        }
        systemUIDialogCreate.setPositiveButton(R.string.ok, new BiometricNotificationDialogFactory$$ExternalSyntheticLambda1());
        return systemUIDialogCreate;
    }
}
