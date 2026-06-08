package com.android.systemui.dreams.complication;

import android.util.Log;
import androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda1;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.complication.Complication;
import com.android.systemui.complication.ComplicationLayoutEngine;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HideComplicationTouchHandler implements TouchHandler {
    public static final boolean DEBUG = Log.isLoggable("HideComplicationHandler", 3);
    public final FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda1 mHiddenCallback;
    public AnonymousClass1 mHideComplications;
    public DreamOverlayStateController mOverlayStateController;
    public AnonymousClass1 mRestoreComplications;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public Complication.VisibilityController mVisibilityController;

    /* JADX INFO: renamed from: com.android.systemui.dreams.complication.HideComplicationTouchHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ HideComplicationTouchHandler this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    Log.d("HideComplicationHandler", "Restoring complications...");
                    CrossFadeHelper.fadeIn(((ComplicationLayoutEngine) this.this$0.mVisibilityController).mLayout, r4.mFadeInDuration);
                    break;
                default:
                    if (!this.this$0.mOverlayStateController.containsState(8)) {
                        Log.d("HideComplicationHandler", "Hiding complications...");
                        CrossFadeHelper.fadeOut(((ComplicationLayoutEngine) this.this$0.mVisibilityController).mLayout, r0.mFadeOutDuration, (Runnable) null);
                        this.this$0.getClass();
                        break;
                    }
                    break;
            }
        }
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void onSessionStart(TouchMonitor.TouchSessionImpl touchSessionImpl) {
        boolean z = DEBUG;
        if (z) {
            Log.d("HideComplicationHandler", "onSessionStart");
        }
        boolean zIsBouncerShowing = this.mStatusBarKeyguardViewManager.isBouncerShowing();
        if (z) {
            Log.d("HideComplicationHandler", "not fading. Active session count: " + touchSessionImpl.mTouchMonitor.mActiveTouchSessions.size() + ". Bouncer showing: " + zIsBouncerShowing);
        }
        touchSessionImpl.pop();
    }
}
