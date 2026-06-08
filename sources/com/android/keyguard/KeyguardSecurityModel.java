package com.android.keyguard;

import android.telephony.SubscriptionManager;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.DejankUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSecurityModel {
    public boolean mAuthenticatedInSecureLockDevice;
    public boolean mIsPukScreenAvailable;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public LockPatternUtils mLockPatternUtils;
    public boolean mRequiresBiometricForSecureLockDevice;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SecurityMode {
        public static final /* synthetic */ SecurityMode[] $VALUES;
        public static final SecurityMode Invalid;
        public static final SecurityMode None;
        public static final SecurityMode PIN;
        public static final SecurityMode Password;
        public static final SecurityMode Pattern;
        public static final SecurityMode SecureLockDeviceBiometricAuth;
        public static final SecurityMode SimPin;
        public static final SecurityMode SimPuk;

        static {
            SecurityMode securityMode = new SecurityMode("Invalid", 0);
            Invalid = securityMode;
            SecurityMode securityMode2 = new SecurityMode("None", 1);
            None = securityMode2;
            SecurityMode securityMode3 = new SecurityMode("Pattern", 2);
            Pattern = securityMode3;
            SecurityMode securityMode4 = new SecurityMode("Password", 3);
            Password = securityMode4;
            SecurityMode securityMode5 = new SecurityMode("PIN", 4);
            PIN = securityMode5;
            SecurityMode securityMode6 = new SecurityMode("SimPin", 5);
            SimPin = securityMode6;
            SecurityMode securityMode7 = new SecurityMode("SimPuk", 6);
            SimPuk = securityMode7;
            SecurityMode securityMode8 = new SecurityMode("SecureLockDeviceBiometricAuth", 7);
            SecureLockDeviceBiometricAuth = securityMode8;
            $VALUES = new SecurityMode[]{securityMode, securityMode2, securityMode3, securityMode4, securityMode5, securityMode6, securityMode7, securityMode8};
        }

        public static SecurityMode valueOf(String str) {
            return (SecurityMode) Enum.valueOf(SecurityMode.class, str);
        }

        public static SecurityMode[] values() {
            return (SecurityMode[]) $VALUES.clone();
        }
    }

    public final SecurityMode getSecurityMode(int i) {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (this.mRequiresBiometricForSecureLockDevice || this.mAuthenticatedInSecureLockDevice) {
            return SecurityMode.SecureLockDeviceBiometricAuth;
        }
        if (this.mIsPukScreenAvailable && SubscriptionManager.isValidSubscriptionId(keyguardUpdateMonitor.getNextSubIdForState(3))) {
            return SecurityMode.SimPuk;
        }
        if (SubscriptionManager.isValidSubscriptionId(keyguardUpdateMonitor.getNextSubIdForState(2))) {
            return SecurityMode.SimPin;
        }
        KeyguardSecurityModel$$ExternalSyntheticLambda2 keyguardSecurityModel$$ExternalSyntheticLambda2 = new KeyguardSecurityModel$$ExternalSyntheticLambda2();
        keyguardSecurityModel$$ExternalSyntheticLambda2.f$0 = this;
        keyguardSecurityModel$$ExternalSyntheticLambda2.f$1 = i;
        VarHandle.storeStoreFence();
        int iIntValue = ((Integer) DejankUtils.whitelistIpcs(keyguardSecurityModel$$ExternalSyntheticLambda2)).intValue();
        if (iIntValue == 0) {
            return SecurityMode.None;
        }
        if (iIntValue == 65536) {
            return SecurityMode.Pattern;
        }
        if (iIntValue == 131072 || iIntValue == 196608) {
            return SecurityMode.PIN;
        }
        if (iIntValue == 262144 || iIntValue == 327680 || iIntValue == 393216 || iIntValue == 524288) {
            return SecurityMode.Password;
        }
        throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(iIntValue, "Unknown security quality:"));
    }
}
