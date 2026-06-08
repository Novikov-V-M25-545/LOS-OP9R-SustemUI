package com.android.systemui.statusbar.layout;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Trace;
import android.util.LruCache;
import android.view.Display;
import android.view.DisplayCutout;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.Dumpable;
import com.android.systemui.SysUICutoutInformation;
import com.android.systemui.SysUICutoutProvider;
import com.android.systemui.SysUICutoutProviderImpl;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.leak.RotationUtils;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarContentInsetsProviderImpl implements StatusBarContentInsetsProvider, ConfigurationController.ConfigurationListener, Dumpable {
    public String commandName;
    public CommandRegistry commandRegistry;
    public ConfigurationController configurationController;
    public Context context;
    public DumpManager dumpManager;
    public String dumpableName;
    public LruCache insetsCache;
    public Lazy isPrivacyDotEnabled$delegate;
    public CopyOnWriteArraySet listeners;
    public Map marginBottomOverrides;
    public SysUICutoutProvider sysUICutoutProvider;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CacheKey {
        public DisplayCutout displayCutout;
        public Rect displaySize;
        public int rotation;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CacheKey)) {
                return false;
            }
            CacheKey cacheKey = (CacheKey) obj;
            return this.rotation == cacheKey.rotation && Intrinsics.areEqual(this.displaySize, cacheKey.displaySize) && Intrinsics.areEqual(this.displayCutout, cacheKey.displayCutout);
        }

        public final int hashCode() {
            int iHashCode = (this.displaySize.hashCode() + (Integer.hashCode(this.rotation) * 31)) * 31;
            DisplayCutout displayCutout = this.displayCutout;
            return iHashCode + (displayCutout == null ? 0 : displayCutout.hashCode());
        }

        public final String toString() {
            return "CacheKey(rotation=" + this.rotation + ", displaySize=" + this.displaySize + ", displayCutout=" + this.displayCutout + ")";
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.listeners.add((StatusBarContentInsetsChangedListener) obj);
    }

    public final boolean currentRotationHasCornerCutout() {
        Display display = this.context.getDisplay();
        if (display == null) {
            throw new IllegalStateException("Required value was null.");
        }
        DisplayCutout cutout = display.getCutout();
        if (cutout == null) {
            return false;
        }
        Rect boundingRectTop = cutout.getBoundingRectTop();
        Point point = new Point();
        Display display2 = this.context.getDisplay();
        if (display2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        display2.getRealSize(point);
        return boundingRectTop.left <= 0 || boundingRectTop.right >= point.x;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        for (Map.Entry entry : this.insetsCache.snapshot().entrySet()) {
            printWriter.println(((CacheKey) entry.getKey()) + " -> " + ((Rect) entry.getValue()));
        }
        printWriter.println(this.insetsCache);
        printWriter.println("Bottom margin overrides: " + this.marginBottomOverrides);
    }

    public final Rect getAndSetCalculatedAreaForRotation(int i, SysUICutoutInformation sysUICutoutInformation, Resources resources, CacheKey cacheKey) {
        int iMax;
        int i2;
        int dimensionPixelSize;
        Lazy lazy = this.isPrivacyDotEnabled$delegate;
        ConfigurationController configurationController = this.configurationController;
        int exactRotation = RotationUtils.getExactRotation(this.context);
        int dimensionPixelSize2 = (this.context.getDisplayId() == 0 || !StatusBarConnectedDisplays.FLAG.isTrue()) ? resources.getDimensionPixelSize(R.dimen.rounded_corner_content_padding) : resources.getDimensionPixelSize(R.dimen.status_bar_padding_without_rounded_corners);
        int dimensionPixelSize3 = ((Boolean) lazy.getValue()).booleanValue() ? resources.getDimensionPixelSize(R.dimen.ongoing_appops_dot_min_padding) : 0;
        int dimensionPixelSize4 = ((Boolean) lazy.getValue()).booleanValue() ? resources.getDimensionPixelSize(R.dimen.ongoing_appops_dot_diameter) : 0;
        if (configurationController.isLayoutRtl()) {
            int iMax2 = Math.max(dimensionPixelSize3, dimensionPixelSize2);
            iMax = dimensionPixelSize2;
            dimensionPixelSize2 = iMax2;
        } else {
            iMax = Math.max(dimensionPixelSize3, dimensionPixelSize2);
        }
        Integer num = (Integer) this.marginBottomOverrides.get(Integer.valueOf(i));
        if (num != null) {
            dimensionPixelSize = num.intValue();
        } else {
            if (i == 0) {
                i2 = R.dimen.status_bar_bottom_aligned_margin_rotation_0;
            } else if (i == 1) {
                i2 = R.dimen.status_bar_bottom_aligned_margin_rotation_90;
            } else if (i == 2) {
                i2 = R.dimen.status_bar_bottom_aligned_margin_rotation_180;
            } else {
                if (i != 3) {
                    throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unknown rotation: "));
                }
                i2 = R.dimen.status_bar_bottom_aligned_margin_rotation_270;
            }
            dimensionPixelSize = resources.getDimensionPixelSize(i2);
        }
        Rect rectCalculateInsetsForRotationWithRotatedResources = StatusBarContentInsetsProviderKt.calculateInsetsForRotationWithRotatedResources(exactRotation, i, sysUICutoutInformation, this.context.getResources().getConfiguration().windowConfiguration.getMaxBounds(), SystemBarUtils.getStatusBarHeightForRotation(this.context, i), dimensionPixelSize2, iMax, configurationController.isLayoutRtl(), dimensionPixelSize4, dimensionPixelSize, resources.getDimensionPixelSize(R.dimen.status_bar_icon_size_sp));
        this.insetsCache.put(cacheKey, rectCalculateInsetsForRotationWithRotatedResources);
        return rectCalculateInsetsForRotationWithRotatedResources;
    }

    public final Rect getBoundingRectForPrivacyChipForRotation(int i, DisplayCutout displayCutout) {
        Rect statusBarContentAreaForRotation = (Rect) this.insetsCache.get(getCacheKey(i, displayCutout));
        if (statusBarContentAreaForRotation == null) {
            statusBarContentAreaForRotation = getStatusBarContentAreaForRotation(i);
        }
        Resources resourcesForRotation = RotationUtils.getResourcesForRotation(i, this.context);
        return StatusBarContentInsetsProviderKt.getPrivacyChipBoundingRectForInsets(statusBarContentAreaForRotation, resourcesForRotation.getDimensionPixelSize(R.dimen.ongoing_appops_dot_diameter), resourcesForRotation.getDimensionPixelSize(R.dimen.ongoing_appops_chip_max_width), this.configurationController.isLayoutRtl());
    }

    public final CacheKey getCacheKey(int i, DisplayCutout displayCutout) {
        Rect rect = new Rect(this.context.getResources().getConfiguration().windowConfiguration.getMaxBounds());
        CacheKey cacheKey = new CacheKey();
        cacheKey.rotation = i;
        cacheKey.displaySize = rect;
        cacheKey.displayCutout = displayCutout;
        VarHandle.storeStoreFence();
        return cacheKey;
    }

    public final Rect getStatusBarContentAreaForRotation(int i) {
        SysUICutoutInformation sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation = ((SysUICutoutProviderImpl) this.sysUICutoutProvider).cutoutInfoForCurrentDisplayAndRotation();
        CacheKey cacheKey = getCacheKey(i, sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation != null ? sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation.cutout : null);
        Rect rect = (Rect) this.insetsCache.get(cacheKey);
        return rect == null ? getAndSetCalculatedAreaForRotation(i, sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation, RotationUtils.getResourcesForRotation(i, this.context), cacheKey) : rect;
    }

    public final Insets getStatusBarContentInsetsForCurrentRotation() {
        int exactRotation = RotationUtils.getExactRotation(this.context);
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "StatusBarContentInsetsProvider.getStatusBarContentInsetsForRotation");
        }
        try {
            SysUICutoutInformation sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation = ((SysUICutoutProviderImpl) this.sysUICutoutProvider).cutoutInfoForCurrentDisplayAndRotation();
            CacheKey cacheKey = getCacheKey(exactRotation, sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation != null ? sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation.cutout : null);
            Rect maxBounds = this.context.getResources().getConfiguration().windowConfiguration.getMaxBounds();
            Point point = new Point(maxBounds.width(), maxBounds.height());
            int exactRotation2 = RotationUtils.getExactRotation(this.context);
            if (exactRotation2 != 0 && exactRotation2 != 2) {
                int i = point.y;
                point.y = point.x;
                point.x = i;
            }
            int i2 = (exactRotation == 0 || exactRotation == 2) ? point.x : point.y;
            Rect andSetCalculatedAreaForRotation = (Rect) this.insetsCache.get(cacheKey);
            if (andSetCalculatedAreaForRotation == null) {
                andSetCalculatedAreaForRotation = getAndSetCalculatedAreaForRotation(exactRotation, sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation, RotationUtils.getResourcesForRotation(exactRotation, this.context), cacheKey);
            }
            Insets insetsOf = Insets.of(andSetCalculatedAreaForRotation.left, andSetCalculatedAreaForRotation.top, i2 - andSetCalculatedAreaForRotation.right, 0);
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            return insetsOf;
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final void notifyInsetsChanged() {
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((StatusBarContentInsetsChangedListener) it.next()).onStatusBarContentInsetsChanged();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        this.insetsCache.evictAll();
        notifyInsetsChanged();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onMaxBoundsChanged() {
        notifyInsetsChanged();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        this.insetsCache.evictAll();
        notifyInsetsChanged();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.listeners.remove((StatusBarContentInsetsChangedListener) obj);
    }

    public final void start() {
        this.configurationController.addCallback(this);
        this.dumpManager.registerNormalDumpable(this.dumpableName, this);
        CommandRegistry commandRegistry = this.commandRegistry;
        String str = this.commandName;
        StatusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0 statusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0 = new StatusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0(1);
        statusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand(str, statusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0);
    }
}
