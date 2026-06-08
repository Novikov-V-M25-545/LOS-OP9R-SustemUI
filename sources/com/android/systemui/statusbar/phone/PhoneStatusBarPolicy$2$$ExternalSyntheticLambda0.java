package com.android.systemui.statusbar.phone;

import android.app.ActivityTaskManager;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.statusbar.phone.PhoneStatusBarPolicy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PhoneStatusBarPolicy.AnonymousClass2 f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                PhoneStatusBarPolicy.AnonymousClass2 anonymousClass2 = this.f$0;
                int i2 = this.f$1;
                PhoneStatusBarPolicy.this.registerBlockedStatusChangedCallbackForLastResumedActivityUid();
                Executor executor = PhoneStatusBarPolicy.this.mUiBgExecutor;
                PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0 phoneStatusBarPolicy$2$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0(i);
                phoneStatusBarPolicy$2$$ExternalSyntheticLambda0.f$0 = anonymousClass2;
                phoneStatusBarPolicy$2$$ExternalSyntheticLambda0.f$1 = i2;
                VarHandle.storeStoreFence();
                executor.execute(phoneStatusBarPolicy$2$$ExternalSyntheticLambda0);
                break;
            default:
                PhoneStatusBarPolicy.AnonymousClass2 anonymousClass22 = this.f$0;
                int i3 = this.f$1;
                anonymousClass22.getClass();
                try {
                    int lastResumedActivityUid = ActivityTaskManager.getService().getLastResumedActivityUid();
                    if (lastResumedActivityUid != -1) {
                        Executor executor2 = PhoneStatusBarPolicy.this.mMainExecutor;
                        PhoneStatusBarPolicy$$ExternalSyntheticLambda2 phoneStatusBarPolicy$$ExternalSyntheticLambda2 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda2(i);
                        phoneStatusBarPolicy$$ExternalSyntheticLambda2.f$0 = anonymousClass22;
                        phoneStatusBarPolicy$$ExternalSyntheticLambda2.f$1 = lastResumedActivityUid;
                        phoneStatusBarPolicy$$ExternalSyntheticLambda2.f$2 = i3;
                        VarHandle.storeStoreFence();
                        executor2.execute(phoneStatusBarPolicy$$ExternalSyntheticLambda2);
                    }
                } catch (RemoteException e) {
                    Log.w("PhoneStatusBarPolicy", "onBlockedStatusChanged", e);
                }
                break;
        }
    }
}
