package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import android.content.pm.UserInfo;
import android.graphics.drawable.Drawable;
import android.os.UserManager;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.wm.shell.R;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CredentialViewModelKt {
    public static final Drawable access$asLockIcon(int i, Context context) {
        int i2;
        UserInfo userInfo;
        UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
        if (userManager != null ? userManager.isManagedProfile(i) : false) {
            i2 = R.drawable.auth_dialog_enterprise;
        } else {
            UserManager userManager2 = (UserManager) context.getSystemService(UserManager.class);
            i2 = Intrinsics.areEqual((userManager2 == null || (userInfo = userManager2.getUserInfo(i)) == null) ? null : userInfo.userType, "android.os.usertype.profile.SUPERVISING") ? R.drawable.ic_account_child_invert : R.drawable.auth_dialog_lock;
        }
        return context.getResources().getDrawable(i2, context.getTheme());
    }

    public static final String asBadCredentialErrorMessage(Context context, ClassReference classReference) {
        return context.getString(classReference.equals(Reflection.getOrCreateKotlinClass(BiometricPromptRequest.Credential.Pin.class)) ? R.string.biometric_dialog_wrong_pin : (!classReference.equals(Reflection.getOrCreateKotlinClass(BiometricPromptRequest.Credential.Password.class)) && classReference.equals(Reflection.getOrCreateKotlinClass(BiometricPromptRequest.Credential.Pattern.class))) ? R.string.biometric_dialog_wrong_pattern : R.string.biometric_dialog_wrong_password);
    }
}
