package com.android.systemui.security.data.model;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.internal.net.VpnConfig;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import com.android.systemui.supervision.data.model.SupervisionModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SecurityModel {
    public static final Companion Companion = new Companion();
    public Drawable deviceAdminIcon;
    public String deviceOwnerOrganizationName;
    public boolean hasCACertInCurrentUser;
    public boolean hasCACertInWorkProfile;
    public boolean hasWorkProfile;
    public boolean isDeviceManaged;
    public boolean isNetworkLoggingEnabled;
    public boolean isParentalControlsEnabled;
    public boolean isProfileOwnerOfOrganizationOwnedDevice;
    public boolean isVpnBranded;
    public boolean isWorkProfileOn;
    public String primaryVpnName;
    public String workProfileOrganizationName;
    public String workProfileVpnName;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static Object create(SecurityController securityController, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            return BuildersKt.withContext(coroutineDispatcher, new SecurityModel$Companion$create$2(securityController, null), continuation);
        }

        public final SecurityModel create(SecurityController securityController) {
            Drawable drawable;
            VpnConfig vpnConfig;
            SecurityControllerImpl securityControllerImpl = (SecurityControllerImpl) securityController;
            if (securityControllerImpl.isParentalControlsEnabled()) {
                SupervisionModel supervisionModel = securityControllerImpl.mSupervisionModel;
                drawable = supervisionModel != null ? supervisionModel.icon : securityControllerImpl.mContext.getDrawable(R.drawable.ic_supervision);
            } else {
                drawable = null;
            }
            boolean zIsDeviceManaged = securityControllerImpl.mDevicePolicyManager.isDeviceManaged();
            boolean z = securityControllerImpl.getWorkProfileUserId(securityControllerImpl.mCurrentUserId) != -10000;
            UserHandle userHandleOf = UserHandle.of(securityControllerImpl.getWorkProfileUserId(securityControllerImpl.mCurrentUserId));
            boolean z2 = (userHandleOf == null || securityControllerImpl.mUserManager.isQuietModeEnabled(userHandleOf)) ? false : true;
            boolean zIsOrganizationOwnedDeviceWithManagedProfile = securityControllerImpl.mDevicePolicyManager.isOrganizationOwnedDeviceWithManagedProfile();
            CharSequence deviceOwnerOrganizationName = securityControllerImpl.mDevicePolicyManager.getDeviceOwnerOrganizationName();
            String string = deviceOwnerOrganizationName != null ? deviceOwnerOrganizationName.toString() : null;
            int workProfileUserId = securityControllerImpl.getWorkProfileUserId(securityControllerImpl.mCurrentUserId);
            CharSequence organizationNameForUser = workProfileUserId == -10000 ? null : securityControllerImpl.mDevicePolicyManager.getOrganizationNameForUser(workProfileUserId);
            String string2 = organizationNameForUser != null ? organizationNameForUser.toString() : null;
            boolean zIsNetworkLoggingEnabled = securityControllerImpl.mDevicePolicyManager.isNetworkLoggingEnabled(null);
            boolean zIsVpnBranded = securityControllerImpl.isVpnBranded();
            String primaryVpnName = securityControllerImpl.getPrimaryVpnName();
            int workProfileUserId2 = securityControllerImpl.getWorkProfileUserId(securityControllerImpl.mVpnUserId);
            String nameForVpnConfig = (workProfileUserId2 == -10000 || (vpnConfig = (VpnConfig) securityControllerImpl.mCurrentVpns.get(workProfileUserId2)) == null) ? null : securityControllerImpl.getNameForVpnConfig(vpnConfig, UserHandle.of(workProfileUserId2));
            Boolean bool = (Boolean) securityControllerImpl.mHasCACerts.get(Integer.valueOf(securityControllerImpl.mCurrentUserId));
            boolean z3 = bool != null && bool.booleanValue();
            boolean zHasCACertInWorkProfile = securityControllerImpl.hasCACertInWorkProfile();
            boolean zIsParentalControlsEnabled = securityControllerImpl.isParentalControlsEnabled();
            SecurityModel securityModel = new SecurityModel();
            securityModel.isDeviceManaged = zIsDeviceManaged;
            securityModel.hasWorkProfile = z;
            securityModel.isWorkProfileOn = z2;
            securityModel.isProfileOwnerOfOrganizationOwnedDevice = zIsOrganizationOwnedDeviceWithManagedProfile;
            securityModel.deviceOwnerOrganizationName = string;
            securityModel.workProfileOrganizationName = string2;
            securityModel.isNetworkLoggingEnabled = zIsNetworkLoggingEnabled;
            securityModel.isVpnBranded = zIsVpnBranded;
            securityModel.primaryVpnName = primaryVpnName;
            securityModel.workProfileVpnName = nameForVpnConfig;
            securityModel.hasCACertInCurrentUser = z3;
            securityModel.hasCACertInWorkProfile = zHasCACertInWorkProfile;
            securityModel.isParentalControlsEnabled = zIsParentalControlsEnabled;
            securityModel.deviceAdminIcon = drawable;
            VarHandle.storeStoreFence();
            return securityModel;
        }
    }

    public static final SecurityModel create(SecurityController securityController) {
        return Companion.create(securityController);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SecurityModel)) {
            return false;
        }
        SecurityModel securityModel = (SecurityModel) obj;
        return this.isDeviceManaged == securityModel.isDeviceManaged && this.hasWorkProfile == securityModel.hasWorkProfile && this.isWorkProfileOn == securityModel.isWorkProfileOn && this.isProfileOwnerOfOrganizationOwnedDevice == securityModel.isProfileOwnerOfOrganizationOwnedDevice && Intrinsics.areEqual(this.deviceOwnerOrganizationName, securityModel.deviceOwnerOrganizationName) && Intrinsics.areEqual(this.workProfileOrganizationName, securityModel.workProfileOrganizationName) && this.isNetworkLoggingEnabled == securityModel.isNetworkLoggingEnabled && this.isVpnBranded == securityModel.isVpnBranded && Intrinsics.areEqual(this.primaryVpnName, securityModel.primaryVpnName) && Intrinsics.areEqual(this.workProfileVpnName, securityModel.workProfileVpnName) && this.hasCACertInCurrentUser == securityModel.hasCACertInCurrentUser && this.hasCACertInWorkProfile == securityModel.hasCACertInWorkProfile && this.isParentalControlsEnabled == securityModel.isParentalControlsEnabled && Intrinsics.areEqual(this.deviceAdminIcon, securityModel.deviceAdminIcon);
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isDeviceManaged) * 31, 31, this.hasWorkProfile), 31, this.isWorkProfileOn), 31, this.isProfileOwnerOfOrganizationOwnedDevice);
        String str = this.deviceOwnerOrganizationName;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.workProfileOrganizationName;
        int iM2 = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isNetworkLoggingEnabled), 31, this.isVpnBranded);
        String str3 = this.primaryVpnName;
        int iHashCode2 = (iM2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.workProfileVpnName;
        int iM3 = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.hasCACertInCurrentUser), 31, this.hasCACertInWorkProfile), 31, this.isParentalControlsEnabled);
        Drawable drawable = this.deviceAdminIcon;
        return iM3 + (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        boolean z = this.isDeviceManaged;
        boolean z2 = this.hasWorkProfile;
        boolean z3 = this.isWorkProfileOn;
        boolean z4 = this.isProfileOwnerOfOrganizationOwnedDevice;
        String str = this.deviceOwnerOrganizationName;
        String str2 = this.workProfileOrganizationName;
        boolean z5 = this.isNetworkLoggingEnabled;
        boolean z6 = this.isVpnBranded;
        String str3 = this.primaryVpnName;
        String str4 = this.workProfileVpnName;
        boolean z7 = this.hasCACertInCurrentUser;
        boolean z8 = this.hasCACertInWorkProfile;
        boolean z9 = this.isParentalControlsEnabled;
        Drawable drawable = this.deviceAdminIcon;
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("SecurityModel(isDeviceManaged=", ", hasWorkProfile=", ", isWorkProfileOn=", z, z2);
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isProfileOwnerOfOrganizationOwnedDevice=", ", deviceOwnerOrganizationName=", sbM, z3, z4);
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, str, ", workProfileOrganizationName=", str2, ", isNetworkLoggingEnabled=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isVpnBranded=", ", primaryVpnName=", sbM, z5, z6);
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, str3, ", workProfileVpnName=", str4, ", hasCACertInCurrentUser=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", hasCACertInWorkProfile=", ", isParentalControlsEnabled=", sbM, z7, z8);
        sbM.append(z9);
        sbM.append(", deviceAdminIcon=");
        sbM.append(drawable);
        sbM.append(")");
        return sbM.toString();
    }
}
