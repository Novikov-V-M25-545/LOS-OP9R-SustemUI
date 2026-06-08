package com.android.systemui.statusbar.phone;

import android.util.Log;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarKeyguardViewManager$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarKeyguardViewManager f$0;

    public /* synthetic */ StatusBarKeyguardViewManager$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                if (!zBooleanValue) {
                    Log.d("StatusBarKeyguardViewManager", "canShowAlternateBouncer turned false, maybe try hiding the alternate bouncer if it is already visible");
                    AlternateBouncerInteractor alternateBouncerInteractor = statusBarKeyguardViewManager.mAlternateBouncerInteractor;
                    if (alternateBouncerInteractor.isVisibleState() && !((Boolean) alternateBouncerInteractor.canShowAlternateBouncer.$$delegate_0.getValue()).booleanValue()) {
                        alternateBouncerInteractor.hide();
                        break;
                    }
                }
                break;
            case 1:
                statusBarKeyguardViewManager.notifySecureLockDeviceEnabledChange(zBooleanValue);
                break;
            case 2:
                statusBarKeyguardViewManager.onFullyUnlockedAndReadyToDismissInSecureLockDevice(zBooleanValue);
                break;
            default:
                statusBarKeyguardViewManager.notifySecureLockDeviceBiometricAuthVisibilityChange(zBooleanValue);
                break;
        }
    }
}
