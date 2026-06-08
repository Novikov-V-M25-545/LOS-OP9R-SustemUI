package com.android.systemui.accessibility.floatingmenu;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.accessibility.dialog.AccessibilityTargetHelper;
import com.android.settingslib.bluetooth.HearingAidDeviceManager;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuInfoRepository {
    public static final boolean DEBUG;
    public MenuInfoRepository$$ExternalSyntheticLambda0 mA11yServicesStateChangeListener;
    public AccessibilityManager mAccessibilityManager;
    ComponentCallbacks mComponentCallbacks;
    public Configuration mConfiguration;
    public Context mContext;
    public Context mCurrentUserContext;
    public HearingAidDeviceManager mHearingAidDeviceManager;
    public MenuInfoRepository$$ExternalSyntheticLambda1 mHearingDeviceStatusListener;
    ContentObserver mMenuFadeOutContentObserver;
    ContentObserver mMenuSizeContentObserver;
    ContentObserver mMenuTargetFeaturesContentObserver;
    public Position mPercentagePosition;
    public SecureSettings mSecureSettings;
    public MenuViewModel mSettingsContentsCallback;

    static {
        DEBUG = Log.isLoggable("MenuInfoRepository", 3) || Build.IS_DEBUGGABLE;
    }

    public final MenuFadeEffectInfo getMenuFadeEffectInfo() {
        SecureSettings secureSettings = this.mSecureSettings;
        boolean z = secureSettings.getIntForUser(1, "accessibility_floating_menu_fade_enabled", -2) == 1;
        String stringForUser = ((SecureSettingsImpl) secureSettings).getStringForUser(-2, "accessibility_floating_menu_opacity");
        float f = 0.55f;
        if (stringForUser != null) {
            try {
                f = Float.parseFloat(stringForUser);
            } catch (NumberFormatException unused) {
            }
        }
        MenuFadeEffectInfo menuFadeEffectInfo = new MenuFadeEffectInfo();
        menuFadeEffectInfo.isFadeEffectEnabled = z;
        menuFadeEffectInfo.opacity = f;
        VarHandle.storeStoreFence();
        return menuFadeEffectInfo;
    }

    public final void onTargetFeaturesChanged() {
        this.mSettingsContentsCallback.mTargetFeaturesData.setValue(AccessibilityTargetHelper.getTargets(this.mContext, 1));
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.floatingmenu.MenuInfoRepository$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements ComponentCallbacks {
        public /* synthetic */ MenuInfoRepository this$0;

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            int iDiff = configuration.diff(this.this$0.mConfiguration);
            if (MenuInfoRepository.DEBUG) {
                Log.d("MenuInfoRepository", "onConfigurationChanged = " + Configuration.configurationDiffToString(iDiff));
            }
            if ((iDiff & 4) != 0) {
                this.this$0.onTargetFeaturesChanged();
            }
            this.this$0.mConfiguration.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }
    }
}
