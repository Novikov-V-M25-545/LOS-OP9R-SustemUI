package com.android.systemui.mediaprojection.devicepolicy;

import android.os.UserHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenCaptureDevicePolicyResolver f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ScreenCaptureDevicePolicyResolver screenCaptureDevicePolicyResolver = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(screenCaptureDevicePolicyResolver.devicePolicyManager.getScreenCaptureDisabled(null, screenCaptureDevicePolicyResolver.personalProfileUserHandle.getIdentifier()));
            case 1:
                UserHandle userHandle = screenCaptureDevicePolicyResolver.workProfileUserHandle;
                return Boolean.valueOf(userHandle != null ? screenCaptureDevicePolicyResolver.devicePolicyManager.getScreenCaptureDisabled(null, userHandle.getIdentifier()) : false);
            default:
                UserHandle userHandle2 = screenCaptureDevicePolicyResolver.workProfileUserHandle;
                return Boolean.valueOf(userHandle2 != null ? screenCaptureDevicePolicyResolver.userManager.hasUserRestrictionForUser("no_sharing_into_profile", userHandle2) : false);
        }
    }
}
