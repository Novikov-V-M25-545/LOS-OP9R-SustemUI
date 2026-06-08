package com.android.systemui.clipboardoverlay;

import android.app.KeyguardManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.UserHandle;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.user.utils.UserScopedService;
import com.android.systemui.user.utils.UserScopedServiceImpl;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClipboardListener implements CoreStartable, ClipboardManager.OnPrimaryClipChangedListener {
    static final String EXTRA_SUPPRESS_OVERLAY = "com.android.systemui.SUPPRESS_CLIPBOARD_OVERLAY";
    static final String SHELL_PACKAGE = "com.android.shell";
    public UserTracker.Callback mCallback;
    public ClipboardManager mClipboardManagerForUser;
    public UserScopedServiceImpl mClipboardManagerProvider;
    public ClipboardOverlayController mClipboardOverlay;
    public ClipboardToast mClipboardToast;
    public Context mContext;
    public KeyguardManager mKeyguardManagerForUser;
    public UserScopedService mKeyguardManagerProvider;
    public Provider mOverlayProvider;
    public UiEventLogger mUiEventLogger;
    public UserTracker mUserTracker;

    /* JADX INFO: renamed from: com.android.systemui.clipboardoverlay.ClipboardListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ ClipboardListener this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            ClipboardListener clipboardListener = this.this$0;
            clipboardListener.mClipboardManagerForUser.removePrimaryClipChangedListener(clipboardListener);
            UserHandle userHandle = ((UserTrackerImpl) clipboardListener.mUserTracker).getUserHandle();
            clipboardListener.mClipboardManagerForUser = (ClipboardManager) clipboardListener.mClipboardManagerProvider.forUser(userHandle);
            clipboardListener.mKeyguardManagerForUser = (KeyguardManager) ((UserScopedServiceImpl) clipboardListener.mKeyguardManagerProvider).forUser(userHandle);
            clipboardListener.mClipboardManagerForUser.addPrimaryClipChangedListener(clipboardListener);
        }
    }

    public static boolean shouldSuppressOverlay(ClipData clipData, String str, boolean z) {
        if ((!z && !SHELL_PACKAGE.equals(str)) || clipData == null || clipData.getDescription().getExtras() == null) {
            return false;
        }
        return clipData.getDescription().getExtras().getBoolean(EXTRA_SUPPRESS_OVERLAY, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0102  */
    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onPrimaryClipChanged() {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.clipboardoverlay.ClipboardListener.onPrimaryClipChanged():void");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mClipboardManagerForUser.addPrimaryClipChangedListener(this);
    }
}
