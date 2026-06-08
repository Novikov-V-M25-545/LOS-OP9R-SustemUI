package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.LocaleList;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConfigurationControllerImpl implements ConfigurationController, StatusBarConfigurationController {
    public Context context;
    public int density;
    public float fontScale;
    public int fontWeightAdjustment;
    public boolean inCarMode;
    public Configuration lastConfig;
    public int layoutDirection;
    public List listeners;
    public LocaleList localeList;
    public Rect maxBounds;
    public int orientation;
    public int smallestScreenWidth;
    public int uiMode;

    @Override // com.android.systemui.statusbar.phone.ConfigurationForwarder
    public final void dispatchOnMovedToDisplay(int i, Configuration configuration) {
        ArrayList arrayList;
        synchronized (this.listeners) {
            arrayList = new ArrayList(this.listeners);
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ConfigurationController.ConfigurationListener configurationListener = (ConfigurationController.ConfigurationListener) obj;
            if (this.listeners.contains(configurationListener)) {
                configurationListener.onMovedToDisplay(i, configuration);
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final String getNightModeName() {
        int i = this.uiMode & 48;
        return i != 0 ? i != 16 ? i != 32 ? "err" : "night" : "day" : "undefined";
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final boolean isLayoutRtl() {
        return this.layoutDirection == 1;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final void notifyThemeChanged() {
        ArrayList arrayList;
        synchronized (this.listeners) {
            arrayList = new ArrayList(this.listeners);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ConfigurationController.ConfigurationListener configurationListener = (ConfigurationController.ConfigurationListener) obj;
            if (this.listeners.contains(configurationListener)) {
                configurationListener.onThemeChanged();
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.ConfigurationForwarder
    public final void onConfigurationChanged(Configuration configuration) {
        ArrayList arrayList;
        synchronized (this.listeners) {
            arrayList = new ArrayList(this.listeners);
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ConfigurationController.ConfigurationListener configurationListener = (ConfigurationController.ConfigurationListener) obj;
            if (this.listeners.contains(configurationListener)) {
                configurationListener.onConfigChanged(configuration);
            }
        }
        float f = configuration.fontScale;
        int i3 = configuration.densityDpi;
        int i4 = configuration.uiMode & 48;
        int i5 = configuration.fontWeightAdjustment;
        boolean z = i4 != this.uiMode;
        if (i3 != this.density || f != this.fontScale || ((this.inCarMode && z) || i5 != this.fontWeightAdjustment)) {
            int size2 = arrayList.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList.get(i6);
                i6++;
                ConfigurationController.ConfigurationListener configurationListener2 = (ConfigurationController.ConfigurationListener) obj2;
                if (this.listeners.contains(configurationListener2)) {
                    configurationListener2.onDensityOrFontScaleChanged();
                }
            }
            this.density = i3;
            this.fontScale = f;
            this.fontWeightAdjustment = i5;
        }
        int i7 = configuration.smallestScreenWidthDp;
        if (i7 != this.smallestScreenWidth) {
            this.smallestScreenWidth = i7;
            int size3 = arrayList.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList.get(i8);
                i8++;
                ConfigurationController.ConfigurationListener configurationListener3 = (ConfigurationController.ConfigurationListener) obj3;
                if (this.listeners.contains(configurationListener3)) {
                    configurationListener3.onSmallestScreenWidthChanged();
                }
            }
        }
        Rect maxBounds = configuration.windowConfiguration.getMaxBounds();
        if (!Intrinsics.areEqual(maxBounds, this.maxBounds)) {
            this.maxBounds.set(maxBounds);
            int size4 = arrayList.size();
            int i9 = 0;
            while (i9 < size4) {
                Object obj4 = arrayList.get(i9);
                i9++;
                ConfigurationController.ConfigurationListener configurationListener4 = (ConfigurationController.ConfigurationListener) obj4;
                if (this.listeners.contains(configurationListener4)) {
                    configurationListener4.onMaxBoundsChanged();
                }
            }
        }
        LocaleList locales = configuration.getLocales();
        if (!Intrinsics.areEqual(locales, this.localeList)) {
            this.localeList = locales;
            int size5 = arrayList.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj5 = arrayList.get(i10);
                i10++;
                ConfigurationController.ConfigurationListener configurationListener5 = (ConfigurationController.ConfigurationListener) obj5;
                if (this.listeners.contains(configurationListener5)) {
                    configurationListener5.onLocaleListChanged();
                }
            }
        }
        if (z) {
            this.context.getTheme().applyStyle(this.context.getThemeResId(), true);
            this.uiMode = i4;
            int size6 = arrayList.size();
            int i11 = 0;
            while (i11 < size6) {
                Object obj6 = arrayList.get(i11);
                i11++;
                ConfigurationController.ConfigurationListener configurationListener6 = (ConfigurationController.ConfigurationListener) obj6;
                if (this.listeners.contains(configurationListener6)) {
                    configurationListener6.onUiModeChanged();
                }
            }
        }
        if (this.layoutDirection != configuration.getLayoutDirection()) {
            this.layoutDirection = configuration.getLayoutDirection();
            int size7 = arrayList.size();
            int i12 = 0;
            while (i12 < size7) {
                Object obj7 = arrayList.get(i12);
                i12++;
                ConfigurationController.ConfigurationListener configurationListener7 = (ConfigurationController.ConfigurationListener) obj7;
                if (this.listeners.contains(configurationListener7)) {
                    configurationListener7.onLayoutDirectionChanged(this.layoutDirection == 1);
                }
            }
        }
        if ((this.lastConfig.updateFrom(configuration) & ConstraintSet.Layout.UNSET_GONE_MARGIN) != 0) {
            int size8 = arrayList.size();
            int i13 = 0;
            while (i13 < size8) {
                Object obj8 = arrayList.get(i13);
                i13++;
                ConfigurationController.ConfigurationListener configurationListener8 = (ConfigurationController.ConfigurationListener) obj8;
                if (this.listeners.contains(configurationListener8)) {
                    configurationListener8.onThemeChanged();
                }
            }
        }
        int i14 = configuration.orientation;
        if (this.orientation != i14) {
            this.orientation = i14;
            int size9 = arrayList.size();
            while (i < size9) {
                Object obj9 = arrayList.get(i);
                i++;
                ConfigurationController.ConfigurationListener configurationListener9 = (ConfigurationController.ConfigurationListener) obj9;
                if (this.listeners.contains(configurationListener9)) {
                    configurationListener9.onOrientationChanged(this.orientation);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(ConfigurationController.ConfigurationListener configurationListener) {
        synchronized (this.listeners) {
            this.listeners.add(configurationListener);
        }
        configurationListener.onDensityOrFontScaleChanged();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(ConfigurationController.ConfigurationListener configurationListener) {
        synchronized (this.listeners) {
            this.listeners.remove(configurationListener);
        }
    }
}
