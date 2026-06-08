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
public final class KeyguardActiveUnlockModel extends KeyguardListenModel {
    public static final List TABLE_HEADERS = Arrays.asList("timestamp", "time_millis", "userId", "listening", "awakeKeyguard", "authInterruptActive", "fpLockedOut", "primaryAuthRequired", "switchingUser", "triggerActiveUnlockForAssistant", "userCanDismissLockScreen");
    public final Lazy asStringList$delegate;
    public boolean authInterruptActive;
    public boolean awakeKeyguard;
    public boolean fpLockedOut;
    public boolean listening;
    public boolean primaryAuthRequired;
    public boolean switchingUser;
    public long timeMillis;
    public boolean triggerActiveUnlockForAssistant;
    public boolean userCanDismissLockScreen;
    public int userId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Buffer {
        public RingBuffer buffer;
    }

    public KeyguardActiveUnlockModel(long j, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.timeMillis = j;
        this.userId = i;
        this.listening = z;
        this.awakeKeyguard = z2;
        this.authInterruptActive = z3;
        this.fpLockedOut = z4;
        this.primaryAuthRequired = z5;
        this.switchingUser = z6;
        this.triggerActiveUnlockForAssistant = z7;
        this.userCanDismissLockScreen = z8;
        KeyguardActiveUnlockModel$$ExternalSyntheticLambda1 keyguardActiveUnlockModel$$ExternalSyntheticLambda1 = new KeyguardActiveUnlockModel$$ExternalSyntheticLambda1();
        keyguardActiveUnlockModel$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.asStringList$delegate = LazyKt__LazyJVMKt.lazy(keyguardActiveUnlockModel$$ExternalSyntheticLambda1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardActiveUnlockModel)) {
            return false;
        }
        KeyguardActiveUnlockModel keyguardActiveUnlockModel = (KeyguardActiveUnlockModel) obj;
        return this.timeMillis == keyguardActiveUnlockModel.timeMillis && this.userId == keyguardActiveUnlockModel.userId && this.listening == keyguardActiveUnlockModel.listening && this.awakeKeyguard == keyguardActiveUnlockModel.awakeKeyguard && this.authInterruptActive == keyguardActiveUnlockModel.authInterruptActive && this.fpLockedOut == keyguardActiveUnlockModel.fpLockedOut && this.primaryAuthRequired == keyguardActiveUnlockModel.primaryAuthRequired && this.switchingUser == keyguardActiveUnlockModel.switchingUser && this.triggerActiveUnlockForAssistant == keyguardActiveUnlockModel.triggerActiveUnlockForAssistant && this.userCanDismissLockScreen == keyguardActiveUnlockModel.userCanDismissLockScreen;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.userCanDismissLockScreen) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, Long.hashCode(this.timeMillis) * 31, 31), 31, this.listening), 31, this.awakeKeyguard), 31, this.authInterruptActive), 31, this.fpLockedOut), 31, this.primaryAuthRequired), 31, this.switchingUser), 31, this.triggerActiveUnlockForAssistant);
    }

    public final String toString() {
        long j = this.timeMillis;
        int i = this.userId;
        boolean z = this.listening;
        boolean z2 = this.awakeKeyguard;
        boolean z3 = this.authInterruptActive;
        boolean z4 = this.fpLockedOut;
        boolean z5 = this.primaryAuthRequired;
        boolean z6 = this.switchingUser;
        boolean z7 = this.triggerActiveUnlockForAssistant;
        boolean z8 = this.userCanDismissLockScreen;
        StringBuilder sb = new StringBuilder("KeyguardActiveUnlockModel(timeMillis=");
        sb.append(j);
        sb.append(", userId=");
        sb.append(i);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", listening=", ", awakeKeyguard=", sb, z, z2);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", authInterruptActive=", ", fpLockedOut=", sb, z3, z4);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", primaryAuthRequired=", ", switchingUser=", sb, z5, z6);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", triggerActiveUnlockForAssistant=", ", userCanDismissLockScreen=", sb, z7, z8);
        sb.append(")");
        return sb.toString();
    }
}
