package com.android.systemui.clipboardoverlay;

import android.app.KeyguardManager;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.UserHandle;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.clipboardoverlay.ClipboardListener;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.user.utils.UserScopedService;
import com.android.systemui.user.utils.UserScopedServiceImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ClipboardListener_Factory implements Provider {
    public static ClipboardListener newInstance(Context context, Provider provider, ClipboardToast clipboardToast, UserTracker userTracker, UserScopedServiceImpl userScopedServiceImpl, UserScopedService userScopedService, UiEventLogger uiEventLogger, Executor executor, ClipboardOverlaySuppressionControllerImpl clipboardOverlaySuppressionControllerImpl) {
        ClipboardListener clipboardListener = new ClipboardListener();
        ClipboardListener.AnonymousClass1 anonymousClass1 = new ClipboardListener.AnonymousClass1();
        anonymousClass1.this$0 = clipboardListener;
        VarHandle.storeStoreFence();
        clipboardListener.mCallback = anonymousClass1;
        clipboardListener.mContext = context;
        clipboardListener.mOverlayProvider = provider;
        clipboardListener.mClipboardToast = clipboardToast;
        clipboardListener.mClipboardManagerProvider = userScopedServiceImpl;
        clipboardListener.mKeyguardManagerProvider = userScopedService;
        clipboardListener.mUiEventLogger = uiEventLogger;
        clipboardListener.mUserTracker = userTracker;
        UserHandle userHandle = ((UserTrackerImpl) userTracker).getUserHandle();
        clipboardListener.mClipboardManagerForUser = (ClipboardManager) userScopedServiceImpl.forUser(userHandle);
        clipboardListener.mKeyguardManagerForUser = (KeyguardManager) ((UserScopedServiceImpl) userScopedService).forUser(userHandle);
        VarHandle.storeStoreFence();
        return clipboardListener;
    }
}
