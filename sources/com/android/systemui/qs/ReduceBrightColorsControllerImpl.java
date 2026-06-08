package com.android.systemui.qs;

import android.content.Context;
import android.hardware.display.ColorDisplayManager;
import com.android.systemui.qs.ReduceBrightColorsController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.settings.SecureSettings;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReduceBrightColorsControllerImpl implements ReduceBrightColorsController {
    public AnonymousClass1 mContentObserver;
    public UserTracker.Callback mCurrentUserTrackerCallback;
    public ArrayList mListeners;
    public ColorDisplayManager mManager;
    public SecureSettings mSecureSettings;
    public UserTracker mUserTracker;

    /* JADX INFO: renamed from: com.android.systemui.qs.ReduceBrightColorsControllerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ ReduceBrightColorsControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            synchronized (this.this$0.mListeners) {
                try {
                    if (this.this$0.mListeners.size() > 0) {
                        ReduceBrightColorsControllerImpl reduceBrightColorsControllerImpl = this.this$0;
                        reduceBrightColorsControllerImpl.mSecureSettings.unregisterContentObserverAsync(reduceBrightColorsControllerImpl.mContentObserver);
                        ReduceBrightColorsControllerImpl reduceBrightColorsControllerImpl2 = this.this$0;
                        reduceBrightColorsControllerImpl2.mSecureSettings.registerContentObserverForUserAsync(reduceBrightColorsControllerImpl2.mContentObserver, i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        ReduceBrightColorsController.Listener listener = (ReduceBrightColorsController.Listener) obj;
        synchronized (this.mListeners) {
            try {
                if (!this.mListeners.contains(listener)) {
                    this.mListeners.add(listener);
                    if (this.mListeners.size() == 1) {
                        this.mSecureSettings.registerContentObserverForUserAsync(this.mContentObserver, ((UserTrackerImpl) this.mUserTracker).getUserId());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        ReduceBrightColorsController.Listener listener = (ReduceBrightColorsController.Listener) obj;
        synchronized (this.mListeners) {
            try {
                if (this.mListeners.remove(listener) && this.mListeners.size() == 0) {
                    this.mSecureSettings.unregisterContentObserverAsync(this.mContentObserver);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
