package com.android.systemui.user.data.source;

import android.content.pm.UserInfo;
import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.RestrictedLockUtils;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserRecord {
    public final RestrictedLockUtils.EnforcedAdmin enforcedAdmin;
    public final UserInfo info;
    public final boolean isAddSupervisedUser;
    public final boolean isAddUser;
    public final boolean isCurrent;
    public final boolean isGuest;
    public final boolean isManageUsers;
    public final boolean isRestricted;
    public final boolean isSignOut;
    public final boolean isSwitchToEnabled;
    public final Bitmap picture;

    public UserRecord(UserInfo userInfo, Bitmap bitmap, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, RestrictedLockUtils.EnforcedAdmin enforcedAdmin, boolean z8, int i) {
        userInfo = (i & 1) != 0 ? null : userInfo;
        bitmap = (i & 2) != 0 ? null : bitmap;
        z2 = (i & 8) != 0 ? false : z2;
        z3 = (i & 16) != 0 ? false : z3;
        z4 = (i & 32) != 0 ? false : z4;
        z6 = (i & 128) != 0 ? false : z6;
        z7 = (i & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? false : z7;
        enforcedAdmin = (i & 512) != 0 ? null : enforcedAdmin;
        z8 = (i & LineageHardwareManager.FEATURE_VIBRATOR) != 0 ? false : z8;
        this.info = userInfo;
        this.picture = bitmap;
        this.isGuest = z;
        this.isCurrent = z2;
        this.isAddUser = z3;
        this.isRestricted = z4;
        this.isSwitchToEnabled = z5;
        this.isAddSupervisedUser = z6;
        this.isSignOut = z7;
        this.enforcedAdmin = enforcedAdmin;
        this.isManageUsers = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserRecord)) {
            return false;
        }
        UserRecord userRecord = (UserRecord) obj;
        return Intrinsics.areEqual(this.info, userRecord.info) && Intrinsics.areEqual(this.picture, userRecord.picture) && this.isGuest == userRecord.isGuest && this.isCurrent == userRecord.isCurrent && this.isAddUser == userRecord.isAddUser && this.isRestricted == userRecord.isRestricted && this.isSwitchToEnabled == userRecord.isSwitchToEnabled && this.isAddSupervisedUser == userRecord.isAddSupervisedUser && this.isSignOut == userRecord.isSignOut && Intrinsics.areEqual(this.enforcedAdmin, userRecord.enforcedAdmin) && this.isManageUsers == userRecord.isManageUsers;
    }

    public final int hashCode() {
        UserInfo userInfo = this.info;
        int iHashCode = (userInfo == null ? 0 : userInfo.hashCode()) * 31;
        Bitmap bitmap = this.picture;
        int iM = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31, this.isGuest), 31, this.isCurrent), 31, this.isAddUser), 31, this.isRestricted), 31, this.isSwitchToEnabled), 31, this.isAddSupervisedUser), 31, this.isSignOut);
        RestrictedLockUtils.EnforcedAdmin enforcedAdmin = this.enforcedAdmin;
        return Boolean.hashCode(this.isManageUsers) + ((iM + (enforcedAdmin != null ? enforcedAdmin.hashCode() : 0)) * 31);
    }

    public final String toString() {
        UserInfo userInfo = this.info;
        Bitmap bitmap = this.picture;
        StringBuilder sb = new StringBuilder("UserRecord(info=");
        sb.append(userInfo);
        sb.append(", picture=");
        sb.append(bitmap);
        sb.append(", isGuest=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isCurrent=", ", isAddUser=", sb, this.isGuest, this.isCurrent);
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isRestricted=", ", isSwitchToEnabled=", sb, this.isAddUser, this.isRestricted);
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isAddSupervisedUser=", ", isSignOut=", sb, this.isSwitchToEnabled, this.isAddSupervisedUser);
        sb.append(this.isSignOut);
        sb.append(", enforcedAdmin=");
        sb.append(this.enforcedAdmin);
        sb.append(", isManageUsers=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.isManageUsers, ")");
    }
}
