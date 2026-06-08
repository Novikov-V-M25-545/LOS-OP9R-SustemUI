package com.android.systemui.dreams.callbacks;

import android.util.Log;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.systemui.DejankUtils;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController$RankedListener;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamStatusBarStateCallback implements Monitor.Callback {
    public StatusBarStateControllerImpl mStateController;

    @Override // com.android.systemui.shared.condition.Monitor.Callback
    public final void onConditionsChanged(boolean z) {
        if (Log.isLoggable("DreamStatusBarCallback", 3)) {
            MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("onConditionChanged:", "DreamStatusBarCallback", z);
        }
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.mStateController;
        statusBarStateControllerImpl.getClass();
        Log.d("SbStateController", "setIsDreaming:" + z);
        if (statusBarStateControllerImpl.mIsDreaming == z) {
            return;
        }
        statusBarStateControllerImpl.mIsDreaming = z;
        synchronized (statusBarStateControllerImpl.mListeners) {
            try {
                DejankUtils.startDetectingBlockingIpcs("StatusBarStateControllerImpl#setIsDreaming");
                ArrayList arrayList = new ArrayList(statusBarStateControllerImpl.mListeners);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((SysuiStatusBarStateController$RankedListener) obj).mListener.onDreamingChanged(z);
                }
                DejankUtils.stopDetectingBlockingIpcs("StatusBarStateControllerImpl#setIsDreaming");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
