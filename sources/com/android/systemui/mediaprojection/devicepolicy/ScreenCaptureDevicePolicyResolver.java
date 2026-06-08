package com.android.systemui.mediaprojection.devicepolicy;

import android.app.admin.DevicePolicyManager;
import android.os.UserHandle;
import android.os.UserManager;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureDevicePolicyResolver {
    public final DevicePolicyManager devicePolicyManager;
    public final Lazy disallowSharingIntoManagedProfile$delegate;
    public final Lazy personalProfileScreenCaptureDisabled$delegate;
    public final UserHandle personalProfileUserHandle;
    public final UserManager userManager;
    public final Lazy workProfileScreenCaptureDisabled$delegate;
    public final UserHandle workProfileUserHandle;

    public ScreenCaptureDevicePolicyResolver(DevicePolicyManager devicePolicyManager, UserManager userManager, UserHandle userHandle, UserHandle userHandle2) {
        this.devicePolicyManager = devicePolicyManager;
        this.userManager = userManager;
        this.personalProfileUserHandle = userHandle;
        this.workProfileUserHandle = userHandle2;
        ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0 screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0 = new ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0(0);
        screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.personalProfileScreenCaptureDisabled$delegate = LazyKt__LazyJVMKt.lazy(screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0);
        ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0 screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda02 = new ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0(1);
        screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.workProfileScreenCaptureDisabled$delegate = LazyKt__LazyJVMKt.lazy(screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda02);
        ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0 screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda03 = new ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0(2);
        screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.disallowSharingIntoManagedProfile$delegate = LazyKt__LazyJVMKt.lazy(screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda03);
    }

    public final boolean isScreenCaptureAllowed(UserHandle userHandle, UserHandle userHandle2) {
        boolean zAreEqual = Intrinsics.areEqual(userHandle2, this.workProfileUserHandle);
        Lazy lazy = this.workProfileScreenCaptureDisabled$delegate;
        if (zAreEqual && ((Boolean) lazy.getValue()).booleanValue()) {
            return false;
        }
        Lazy lazy2 = this.personalProfileScreenCaptureDisabled$delegate;
        if (((Boolean) lazy2.getValue()).booleanValue()) {
            return false;
        }
        return Intrinsics.areEqual(userHandle, this.workProfileUserHandle) ? !((Boolean) lazy.getValue()).booleanValue() : ((Intrinsics.areEqual(userHandle2, this.workProfileUserHandle) && ((Boolean) this.disallowSharingIntoManagedProfile$delegate.getValue()).booleanValue()) || ((Boolean) lazy2.getValue()).booleanValue()) ? false : true;
    }

    public final boolean isScreenCaptureCompletelyDisabled(UserHandle userHandle) {
        UserHandle userHandle2 = this.workProfileUserHandle;
        return (userHandle2 == null || !isScreenCaptureAllowed(userHandle2, userHandle)) && !isScreenCaptureAllowed(this.personalProfileUserHandle, userHandle);
    }
}
