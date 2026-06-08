package com.android.keyguard;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.systemui.common.buffer.RingBuffer;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardFingerprintListenModel extends KeyguardListenModel {
    public static final List TABLE_HEADERS = Arrays.asList("timestamp", "time_millis", "userId", "listening", "allowOnCurrentOccludingActivity", "alternateBouncerShowing", "biometricAllowedForUser", "biometricPromptShowing", "bouncerIsOrWillShow", "canSkipBouncer", "credentialAttempted", "deviceInteractive", "dreaming", "fingerprintDisabled", "fingerprintLockedOut", "goingToSleep", "keyguardGoingAway", "keyguardIsVisible", "keyguardOccluded", "occludingAppRequestingFp", "shouldListenSidFingerprintState", "shouldListenForFingerprintAssistant", "strongAuthRequired", "switchingUser", "systemUser", "underDisplayFingerprint", "userDoesNotHaveTrust", "communalShowing");
    public boolean allowOnCurrentOccludingActivity;
    public boolean alternateBouncerShowing;
    public final Lazy asStringList$delegate;
    public boolean biometricEnabledForUser;
    public boolean biometricPromptShowing;
    public boolean bouncerIsOrWillShow;
    public boolean canSkipBouncer;
    public boolean communalShowing;
    public boolean credentialAttempted;
    public boolean deviceInteractive;
    public boolean dreaming;
    public boolean fingerprintDisabled;
    public boolean fingerprintLockedOut;
    public boolean goingToSleep;
    public boolean keyguardGoingAway;
    public boolean keyguardIsVisible;
    public boolean keyguardOccluded;
    public boolean listening;
    public boolean occludingAppRequestingFp;
    public boolean shouldListenForFingerprintAssistant;
    public boolean strongerAuthRequired;
    public boolean switchingUser;
    public boolean systemUser;
    public long timeMillis;
    public boolean udfps;
    public boolean userDoesNotHaveTrust;
    public int userId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Buffer {
        public RingBuffer buffer;
    }

    public KeyguardFingerprintListenModel(long j, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24) {
        this.timeMillis = j;
        this.userId = i;
        this.listening = z;
        this.allowOnCurrentOccludingActivity = z2;
        this.alternateBouncerShowing = z3;
        this.biometricEnabledForUser = z4;
        this.biometricPromptShowing = z5;
        this.bouncerIsOrWillShow = z6;
        this.canSkipBouncer = z7;
        this.credentialAttempted = z8;
        this.deviceInteractive = z9;
        this.dreaming = z10;
        this.fingerprintDisabled = z11;
        this.fingerprintLockedOut = z12;
        this.goingToSleep = z13;
        this.keyguardGoingAway = z14;
        this.keyguardIsVisible = z15;
        this.keyguardOccluded = z16;
        this.occludingAppRequestingFp = z17;
        this.shouldListenForFingerprintAssistant = z18;
        this.strongerAuthRequired = z19;
        this.switchingUser = z20;
        this.systemUser = z21;
        this.udfps = z22;
        this.userDoesNotHaveTrust = z23;
        this.communalShowing = z24;
        KeyguardFingerprintListenModel$$ExternalSyntheticLambda0 keyguardFingerprintListenModel$$ExternalSyntheticLambda0 = new KeyguardFingerprintListenModel$$ExternalSyntheticLambda0();
        keyguardFingerprintListenModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.asStringList$delegate = LazyKt__LazyJVMKt.lazy(keyguardFingerprintListenModel$$ExternalSyntheticLambda0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardFingerprintListenModel)) {
            return false;
        }
        KeyguardFingerprintListenModel keyguardFingerprintListenModel = (KeyguardFingerprintListenModel) obj;
        return this.timeMillis == keyguardFingerprintListenModel.timeMillis && this.userId == keyguardFingerprintListenModel.userId && this.listening == keyguardFingerprintListenModel.listening && this.allowOnCurrentOccludingActivity == keyguardFingerprintListenModel.allowOnCurrentOccludingActivity && this.alternateBouncerShowing == keyguardFingerprintListenModel.alternateBouncerShowing && this.biometricEnabledForUser == keyguardFingerprintListenModel.biometricEnabledForUser && this.biometricPromptShowing == keyguardFingerprintListenModel.biometricPromptShowing && this.bouncerIsOrWillShow == keyguardFingerprintListenModel.bouncerIsOrWillShow && this.canSkipBouncer == keyguardFingerprintListenModel.canSkipBouncer && this.credentialAttempted == keyguardFingerprintListenModel.credentialAttempted && this.deviceInteractive == keyguardFingerprintListenModel.deviceInteractive && this.dreaming == keyguardFingerprintListenModel.dreaming && this.fingerprintDisabled == keyguardFingerprintListenModel.fingerprintDisabled && this.fingerprintLockedOut == keyguardFingerprintListenModel.fingerprintLockedOut && this.goingToSleep == keyguardFingerprintListenModel.goingToSleep && this.keyguardGoingAway == keyguardFingerprintListenModel.keyguardGoingAway && this.keyguardIsVisible == keyguardFingerprintListenModel.keyguardIsVisible && this.keyguardOccluded == keyguardFingerprintListenModel.keyguardOccluded && this.occludingAppRequestingFp == keyguardFingerprintListenModel.occludingAppRequestingFp && this.shouldListenForFingerprintAssistant == keyguardFingerprintListenModel.shouldListenForFingerprintAssistant && this.strongerAuthRequired == keyguardFingerprintListenModel.strongerAuthRequired && this.switchingUser == keyguardFingerprintListenModel.switchingUser && this.systemUser == keyguardFingerprintListenModel.systemUser && this.udfps == keyguardFingerprintListenModel.udfps && this.userDoesNotHaveTrust == keyguardFingerprintListenModel.userDoesNotHaveTrust && this.communalShowing == keyguardFingerprintListenModel.communalShowing;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.communalShowing) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, Long.hashCode(this.timeMillis) * 31, 31), 31, this.listening), 31, this.allowOnCurrentOccludingActivity), 31, this.alternateBouncerShowing), 31, this.biometricEnabledForUser), 31, this.biometricPromptShowing), 31, this.bouncerIsOrWillShow), 31, this.canSkipBouncer), 31, this.credentialAttempted), 31, this.deviceInteractive), 31, this.dreaming), 31, this.fingerprintDisabled), 31, this.fingerprintLockedOut), 31, this.goingToSleep), 31, this.keyguardGoingAway), 31, this.keyguardIsVisible), 31, this.keyguardOccluded), 31, this.occludingAppRequestingFp), 31, this.shouldListenForFingerprintAssistant), 31, this.strongerAuthRequired), 31, this.switchingUser), 31, this.systemUser), 31, this.udfps), 31, this.userDoesNotHaveTrust);
    }

    public final String toString() {
        long j = this.timeMillis;
        int i = this.userId;
        boolean z = this.listening;
        boolean z2 = this.allowOnCurrentOccludingActivity;
        boolean z3 = this.alternateBouncerShowing;
        boolean z4 = this.biometricEnabledForUser;
        boolean z5 = this.biometricPromptShowing;
        boolean z6 = this.bouncerIsOrWillShow;
        boolean z7 = this.canSkipBouncer;
        boolean z8 = this.credentialAttempted;
        boolean z9 = this.deviceInteractive;
        boolean z10 = this.dreaming;
        boolean z11 = this.fingerprintDisabled;
        boolean z12 = this.fingerprintLockedOut;
        boolean z13 = this.goingToSleep;
        boolean z14 = this.keyguardGoingAway;
        boolean z15 = this.keyguardIsVisible;
        boolean z16 = this.keyguardOccluded;
        boolean z17 = this.occludingAppRequestingFp;
        boolean z18 = this.shouldListenForFingerprintAssistant;
        boolean z19 = this.strongerAuthRequired;
        boolean z20 = this.switchingUser;
        boolean z21 = this.systemUser;
        boolean z22 = this.udfps;
        boolean z23 = this.userDoesNotHaveTrust;
        boolean z24 = this.communalShowing;
        StringBuilder sb = new StringBuilder("KeyguardFingerprintListenModel(timeMillis=");
        sb.append(j);
        sb.append(", userId=");
        sb.append(i);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", listening=", ", allowOnCurrentOccludingActivity=", sb, z, z2);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", alternateBouncerShowing=", ", biometricEnabledForUser=", sb, z3, z4);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", biometricPromptShowing=", ", bouncerIsOrWillShow=", sb, z5, z6);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", canSkipBouncer=", ", credentialAttempted=", sb, z7, z8);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", deviceInteractive=", ", dreaming=", sb, z9, z10);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", fingerprintDisabled=", ", fingerprintLockedOut=", sb, z11, z12);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", goingToSleep=", ", keyguardGoingAway=", sb, z13, z14);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", keyguardIsVisible=", ", keyguardOccluded=", sb, z15, z16);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", occludingAppRequestingFp=", ", shouldListenForFingerprintAssistant=", sb, z17, z18);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", strongerAuthRequired=", ", switchingUser=", sb, z19, z20);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", systemUser=", ", udfps=", sb, z21, z22);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", userDoesNotHaveTrust=", ", communalShowing=", sb, z23, z24);
        sb.append(")");
        return sb.toString();
    }
}
