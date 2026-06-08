package com.android.systemui.statusbar.phone;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.UserHandle;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.PhoneStatusBarPolicy;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.R;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhoneStatusBarPolicy$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ PhoneStatusBarPolicy$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String profileAccessibilityString;
        boolean z = false;
        switch (this.$r8$classId) {
            case 0:
                PhoneStatusBarPolicy phoneStatusBarPolicy = (PhoneStatusBarPolicy) this.f$0;
                int i = this.f$1;
                int i2 = this.f$2;
                String str = phoneStatusBarPolicy.mSlotManagedProfile;
                StatusBarIconController statusBarIconController = phoneStatusBarPolicy.mIconController;
                if (i != 0) {
                    KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) phoneStatusBarPolicy.mKeyguardStateController;
                    if (!keyguardStateControllerImpl.mShowing || keyguardStateControllerImpl.mOccluded) {
                        try {
                            profileAccessibilityString = phoneStatusBarPolicy.mUserManager.getProfileAccessibilityString(i2);
                        } catch (Resources.NotFoundException unused) {
                            InvocationLightsView$$ExternalSyntheticOutline0.m(i2, "Accessibility string not found for userId:", "PhoneStatusBarPolicy");
                            profileAccessibilityString = "";
                        }
                        ((StatusBarIconControllerImpl) statusBarIconController).setIcon(profileAccessibilityString, str, i);
                        z = true;
                    }
                }
                if (phoneStatusBarPolicy.mProfileIconVisible != z) {
                    ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, z);
                    phoneStatusBarPolicy.mProfileIconVisible = z;
                }
                break;
            default:
                PhoneStatusBarPolicy.AnonymousClass2 anonymousClass2 = (PhoneStatusBarPolicy.AnonymousClass2) this.f$0;
                int i3 = this.f$1;
                int i4 = this.f$2;
                Iterator it = PhoneStatusBarPolicy.this.mContext.getPackageManager().queryIntentActivitiesAsUser(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME").addCategory("android.intent.category.DEFAULT"), PackageManager.ResolveInfoFlags.of(0L), UserHandle.getUserId(i3)).iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (i3 == ((ResolveInfo) it.next()).activityInfo.applicationInfo.uid) {
                        }
                    } else if (i4 != 0) {
                        PhoneStatusBarPolicy phoneStatusBarPolicy2 = PhoneStatusBarPolicy.this;
                        KeyguardStateControllerImpl keyguardStateControllerImpl2 = (KeyguardStateControllerImpl) phoneStatusBarPolicy2.mKeyguardStateController;
                        if (!keyguardStateControllerImpl2.mShowing || keyguardStateControllerImpl2.mOccluded) {
                            ((StatusBarIconControllerImpl) phoneStatusBarPolicy2.mIconController).setIcon(null, phoneStatusBarPolicy2.mSlotFirewall, R.drawable.stat_sys_firewall);
                            z = true;
                        }
                    }
                }
                PhoneStatusBarPolicy phoneStatusBarPolicy3 = PhoneStatusBarPolicy.this;
                if (phoneStatusBarPolicy3.mFirewallVisible != z) {
                    ((StatusBarIconControllerImpl) phoneStatusBarPolicy3.mIconController).setIconVisibility(phoneStatusBarPolicy3.mSlotFirewall, z);
                    PhoneStatusBarPolicy.this.mFirewallVisible = z;
                }
                break;
        }
    }
}
