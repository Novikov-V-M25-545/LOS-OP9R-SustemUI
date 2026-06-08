package com.android.settingslib.media;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SuggestedDeviceManager$onSuggestedStateOverrideExpiredRunnable$1 implements Runnable {
    public /* synthetic */ SuggestedDeviceManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SuggestedDeviceManager suggestedDeviceManager = this.this$0;
        synchronized (suggestedDeviceManager.lock) {
            try {
                SuggestedDeviceState suggestedDeviceState = suggestedDeviceManager.suggestedStateOverride;
                if (suggestedDeviceState != null && suggestedDeviceState.connectionState == 3) {
                    suggestedDeviceManager.hideSuggestedDeviceState = true;
                }
                suggestedDeviceManager.suggestedStateOverride = null;
                suggestedDeviceManager.updateSuggestedDeviceStateLocked(suggestedDeviceManager.topSuggestion, suggestedDeviceManager.mediaDevices);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.this$0.dispatchOnSuggestedDeviceUpdated();
    }
}
