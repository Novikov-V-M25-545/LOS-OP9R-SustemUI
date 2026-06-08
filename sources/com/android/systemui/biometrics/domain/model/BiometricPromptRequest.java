package com.android.systemui.biometrics.domain.model;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.hardware.biometrics.PromptContentView;
import android.hardware.biometrics.PromptInfo;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricPromptRequest {
    public final PromptContentView contentView;
    public final String description;
    public final BiometricOperationInfo operationInfo;
    public final boolean showEmergencyCallButton;
    public final String subtitle;
    public final String title;
    public final BiometricUserInfo userInfo;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Biometric extends BiometricPromptRequest {
        public boolean allowBackgroundAuthentication;
        public ComponentName componentNameForConfirmDeviceCredentialActivity;
        public List fallbackOptions;
        public Bitmap logoBitmap;
        public String logoDescription;
        public BiometricModalities modalities;
        public String negativeButtonText;
        public String opPackageName;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Credential extends BiometricPromptRequest {
        public final boolean biometricsRequested;
        public final boolean credentialAllowed;
        public final boolean credentialRequested;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Password extends Credential {
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Pattern extends Credential {
            public boolean stealthMode;
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Pin extends Credential {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Credential(PromptInfo promptInfo, BiometricUserInfo biometricUserInfo, BiometricOperationInfo biometricOperationInfo) {
            String string;
            String string2;
            String string3;
            CharSequence deviceCredentialTitle = promptInfo.getDeviceCredentialTitle();
            deviceCredentialTitle = deviceCredentialTitle == null ? promptInfo.getTitle() : deviceCredentialTitle;
            String str = (deviceCredentialTitle == null || (string3 = deviceCredentialTitle.toString()) == null) ? "" : string3;
            CharSequence deviceCredentialSubtitle = promptInfo.getDeviceCredentialSubtitle();
            deviceCredentialSubtitle = deviceCredentialSubtitle == null ? promptInfo.getSubtitle() : deviceCredentialSubtitle;
            String str2 = (deviceCredentialSubtitle == null || (string2 = deviceCredentialSubtitle.toString()) == null) ? "" : string2;
            CharSequence deviceCredentialDescription = promptInfo.getDeviceCredentialDescription();
            deviceCredentialDescription = deviceCredentialDescription == null ? promptInfo.getDescription() : deviceCredentialDescription;
            super(str, str2, (deviceCredentialDescription == null || (string = deviceCredentialDescription.toString()) == null) ? "" : string, promptInfo.getContentView(), biometricUserInfo, biometricOperationInfo, promptInfo.isShowEmergencyCallButton());
            this.biometricsRequested = (promptInfo.getAuthenticators() & 255) != 0;
            this.credentialAllowed = (promptInfo.getAuthenticators() & 32768) != 0;
            this.credentialRequested = promptInfo.isDeviceCredentialAllowed();
        }
    }

    public BiometricPromptRequest(String str, String str2, String str3, PromptContentView promptContentView, BiometricUserInfo biometricUserInfo, BiometricOperationInfo biometricOperationInfo, boolean z) {
        this.title = str;
        this.subtitle = str2;
        this.description = str3;
        this.contentView = promptContentView;
        this.userInfo = biometricUserInfo;
        this.operationInfo = biometricOperationInfo;
        this.showEmergencyCallButton = z;
    }
}
