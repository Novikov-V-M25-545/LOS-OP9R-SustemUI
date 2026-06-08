package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.privacy.PrivacyItemController;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyItemController$optionsCallback$1 implements PrivacyConfig.Callback {
    public /* synthetic */ PrivacyItemController this$0;

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagMediaProjectionChanged() {
        Iterator it = this.this$0.callbacks.iterator();
        while (it.hasNext()) {
        }
    }

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagMicCameraChanged(boolean z) {
        Iterator it = this.this$0.callbacks.iterator();
        while (it.hasNext()) {
            PrivacyItemController.Callback callback = (PrivacyItemController.Callback) ((WeakReference) it.next()).get();
            if (callback != null) {
                callback.onFlagMicCameraChanged(z);
            }
        }
    }
}
