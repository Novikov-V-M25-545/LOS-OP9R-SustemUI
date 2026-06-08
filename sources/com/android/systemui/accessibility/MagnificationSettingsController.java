package com.android.systemui.accessibility;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.Range;
import android.view.WindowManager;
import android.view.accessibility.IMagnificationConnectionCallback;
import com.android.internal.accessibility.common.MagnificationConstants;
import com.android.internal.graphics.SfVsyncFrameCallbackProvider;
import com.android.systemui.accessibility.AccessibilityLogger;
import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class MagnificationSettingsController implements ComponentCallbacks {
    public static final Range A11Y_ACTION_SCALE_RANGE = new Range(Float.valueOf(1.0f), Float.valueOf(MagnificationConstants.SCALE_MAX_VALUE));
    public final Configuration mConfiguration;
    public final Context mContext;
    public final int mDisplayId;
    public final Callback mSettingsControllerCallback;
    public final WindowMagnificationSettings mWindowMagnificationSettings;
    final WindowMagnificationSettingsCallback mWindowMagnificationSettingsCallback;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.MagnificationSettingsController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements WindowMagnificationSettingsCallback {
        public /* synthetic */ MagnificationSettingsController this$0;

        public final void onMagnifierScale(float f, boolean z) {
            IMagnificationConnectionCallback iMagnificationConnectionCallback;
            MagnificationSettingsController magnificationSettingsController = this.this$0;
            Callback callback = magnificationSettingsController.mSettingsControllerCallback;
            int i = magnificationSettingsController.mDisplayId;
            float fFloatValue = ((Float) MagnificationSettingsController.A11Y_ACTION_SCALE_RANGE.clamp(Float.valueOf(f))).floatValue();
            MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
            MagnificationConnectionImpl magnificationConnectionImpl = anonymousClass3.this$0.mMagnificationConnectionImpl;
            if (magnificationConnectionImpl != null && (iMagnificationConnectionCallback = magnificationConnectionImpl.mConnectionCallback) != null) {
                try {
                    iMagnificationConnectionCallback.onPerformScaleAction(i, fFloatValue, z);
                } catch (RemoteException e) {
                    Log.e("WindowMagnificationConnectionImpl", "Failed to inform performing scale action", e);
                }
            }
            AccessibilityLogger accessibilityLogger = anonymousClass3.this$0.mA11yLogger;
            AccessibilityLogger.MagnificationSettingsEvent magnificationSettingsEvent = AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_ZOOM_SLIDER_CHANGED;
            synchronized (accessibilityLogger.clock) {
                try {
                    ((SystemClockImpl) accessibilityLogger.clock).getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    boolean z2 = magnificationSettingsEvent.equals(accessibilityLogger.lastEventThrottled) && jElapsedRealtime - accessibilityLogger.lastTimeThrottledMs < ((long) 2000);
                    accessibilityLogger.lastEventThrottled = magnificationSettingsEvent;
                    accessibilityLogger.lastTimeThrottledMs = jElapsedRealtime;
                    if (z2) {
                        return;
                    }
                    accessibilityLogger.uiEventLogger.log(magnificationSettingsEvent);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void onSettingsPanelVisibilityChanged(boolean z) {
            MagnificationSettingsController magnificationSettingsController = this.this$0;
            Callback callback = magnificationSettingsController.mSettingsControllerCallback;
            int i = magnificationSettingsController.mDisplayId;
            MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
            MagnificationImpl.AnonymousClass1 anonymousClass1 = anonymousClass3.this$0.mHandler;
            MagnificationImpl$4$$ExternalSyntheticLambda0 magnificationImpl$4$$ExternalSyntheticLambda0 = new MagnificationImpl$4$$ExternalSyntheticLambda0(0);
            magnificationImpl$4$$ExternalSyntheticLambda0.f$0 = anonymousClass3;
            magnificationImpl$4$$ExternalSyntheticLambda0.f$1 = i;
            magnificationImpl$4$$ExternalSyntheticLambda0.f$2 = z;
            VarHandle.storeStoreFence();
            anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
    }

    public MagnificationSettingsController(Context context, SfVsyncFrameCallbackProvider sfVsyncFrameCallbackProvider, Callback callback, SecureSettings secureSettings, WindowManagerProvider windowManagerProvider, WindowMagnificationSettings windowMagnificationSettings) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWindowMagnificationSettingsCallback = anonymousClass1;
        Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2024, null);
        this.mContext = contextCreateWindowContext;
        contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
        this.mDisplayId = contextCreateWindowContext.getDisplayId();
        this.mConfiguration = new Configuration(contextCreateWindowContext.getResources().getConfiguration());
        this.mSettingsControllerCallback = callback;
        if (windowMagnificationSettings != null) {
            this.mWindowMagnificationSettings = windowMagnificationSettings;
        } else {
            ((WindowManagerProviderImpl) windowManagerProvider).getClass();
            this.mWindowMagnificationSettings = new WindowMagnificationSettings(contextCreateWindowContext, anonymousClass1, sfVsyncFrameCallbackProvider, secureSettings, WindowManagerUtils.getWindowManager(contextCreateWindowContext));
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int iDiff = configuration.diff(this.mConfiguration);
        this.mConfiguration.setTo(configuration);
        onConfigurationChanged(iDiff);
    }

    public void onConfigurationChanged(int i) {
        WindowMagnificationSettings windowMagnificationSettings = this.mWindowMagnificationSettings;
        windowMagnificationSettings.getClass();
        if ((i & 512) != 0 || (Integer.MIN_VALUE & i) != 0 || (1073741824 & i) != 0 || (i & 4) != 0 || (i & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0 || (268435456 & i) != 0) {
            windowMagnificationSettings.mParams.accessibilityTitle = windowMagnificationSettings.mContext.getString(android.R.string.android_upgrading_notification_title);
            boolean z = windowMagnificationSettings.mIsVisible;
            windowMagnificationSettings.hideSettingPanel(false);
            windowMagnificationSettings.inflateView();
            if (z) {
                windowMagnificationSettings.showSettingPanel(false);
                return;
            }
            return;
        }
        if ((i & 128) == 0 && (i & LineageHardwareManager.FEATURE_VIBRATOR) == 0) {
            return;
        }
        windowMagnificationSettings.updatePanelSize(windowMagnificationSettings.mContext);
        windowMagnificationSettings.mDraggableWindowBounds.set(windowMagnificationSettings.getDraggableWindowBounds$1());
        WindowManager.LayoutParams layoutParams = windowMagnificationSettings.mParams;
        Rect rect = windowMagnificationSettings.mDraggableWindowBounds;
        layoutParams.x = rect.right;
        layoutParams.y = rect.bottom;
        windowMagnificationSettings.updateButtonViewLayoutIfNeeded();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
