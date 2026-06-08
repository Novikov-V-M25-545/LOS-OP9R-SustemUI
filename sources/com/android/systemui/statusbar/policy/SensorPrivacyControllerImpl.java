package com.android.systemui.statusbar.policy;

import android.hardware.SensorPrivacyManager;
import android.os.Handler;
import com.android.systemui.statusbar.phone.PhoneStatusBarPolicy;
import com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$6$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensorPrivacyControllerImpl implements SensorPrivacyManager.OnAllSensorPrivacyChangedListener, CallbackController {
    public List mListeners;
    public Object mLock;
    public boolean mSensorPrivacyEnabled;

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        PhoneStatusBarPolicy.AnonymousClass6 anonymousClass6 = (PhoneStatusBarPolicy.AnonymousClass6) obj;
        synchronized (this.mLock) {
            this.mListeners.add(anonymousClass6);
            boolean z = this.mSensorPrivacyEnabled;
            Handler handler = anonymousClass6.this$0.mHandler;
            PhoneStatusBarPolicy$6$$ExternalSyntheticLambda0 phoneStatusBarPolicy$6$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$6$$ExternalSyntheticLambda0();
            phoneStatusBarPolicy$6$$ExternalSyntheticLambda0.f$0 = anonymousClass6;
            phoneStatusBarPolicy$6$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            handler.post(phoneStatusBarPolicy$6$$ExternalSyntheticLambda0);
        }
    }

    public final void onAllSensorPrivacyChanged(boolean z) {
        synchronized (this.mLock) {
            try {
                this.mSensorPrivacyEnabled = z;
                for (PhoneStatusBarPolicy.AnonymousClass6 anonymousClass6 : this.mListeners) {
                    boolean z2 = this.mSensorPrivacyEnabled;
                    Handler handler = anonymousClass6.this$0.mHandler;
                    PhoneStatusBarPolicy$6$$ExternalSyntheticLambda0 phoneStatusBarPolicy$6$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$6$$ExternalSyntheticLambda0();
                    phoneStatusBarPolicy$6$$ExternalSyntheticLambda0.f$0 = anonymousClass6;
                    phoneStatusBarPolicy$6$$ExternalSyntheticLambda0.f$1 = z2;
                    VarHandle.storeStoreFence();
                    handler.post(phoneStatusBarPolicy$6$$ExternalSyntheticLambda0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        PhoneStatusBarPolicy.AnonymousClass6 anonymousClass6 = (PhoneStatusBarPolicy.AnonymousClass6) obj;
        synchronized (this.mLock) {
            this.mListeners.remove(anonymousClass6);
        }
    }
}
