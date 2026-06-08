package com.android.systemui.shared.regionsampling;

import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.Display;
import android.view.View;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RegionSampler implements WallpaperManager.LocalWallpaperColorConsumer {
    public final Executor bgExecutor;
    public int darkForegroundColor;
    public final Point displaySize;
    public WallpaperColors initialSampling;
    public final boolean isLockscreen;
    public final RegionSampler$layoutChangedListener$1 layoutChangedListener;
    public int lightForegroundColor;
    public final Executor mainExecutor;
    public RegionDarkness regionDarkness;
    public final boolean regionSamplingEnabled;
    public final View sampledView;
    public final Rect samplingBounds;
    public final int[] tmpScreenLocation;
    public final Function0 updateForegroundColor;
    public final WallpaperManager wallpaperManager;

    /* JADX INFO: renamed from: com.android.systemui.shared.regionsampling.RegionSampler$startRegionSampler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ RectF $sampledRegionWithOffset;
        public /* synthetic */ RegionSampler this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    RegionSampler regionSampler = this.this$0;
                    WallpaperManager wallpaperManager = regionSampler.wallpaperManager;
                    int i = 1;
                    regionSampler.initialSampling = wallpaperManager != null ? wallpaperManager.getWallpaperColors(regionSampler.isLockscreen ? 2 : 1) : null;
                    RegionSampler regionSampler2 = this.this$0;
                    Executor executor = regionSampler2.mainExecutor;
                    if (executor != null) {
                        RectF rectF = this.$sampledRegionWithOffset;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                        anonymousClass1.this$0 = regionSampler2;
                        anonymousClass1.$sampledRegionWithOffset = rectF;
                        VarHandle.storeStoreFence();
                        executor.execute(anonymousClass1);
                    }
                    break;
                default:
                    RegionSampler regionSampler3 = this.this$0;
                    regionSampler3.onColorsChanged(this.$sampledRegionWithOffset, regionSampler3.initialSampling);
                    break;
            }
        }
    }

    public RegionSampler(View view, Executor executor, Executor executor2, boolean z, Function0 function0) {
        Context context;
        Display display;
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(view.getContext());
        this.sampledView = view;
        this.mainExecutor = executor;
        this.bgExecutor = executor2;
        this.regionSamplingEnabled = z;
        this.isLockscreen = true;
        this.wallpaperManager = wallpaperManager;
        this.updateForegroundColor = function0;
        this.regionDarkness = RegionDarkness.DEFAULT;
        this.samplingBounds = new Rect();
        this.tmpScreenLocation = new int[2];
        this.lightForegroundColor = -1;
        this.darkForegroundColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        Point point = new Point();
        this.displaySize = point;
        RegionSampler$layoutChangedListener$1 regionSampler$layoutChangedListener$1 = new RegionSampler$layoutChangedListener$1();
        regionSampler$layoutChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.layoutChangedListener = regionSampler$layoutChangedListener$1;
        if (view == null || (context = view.getContext()) == null || (display = context.getDisplay()) == null) {
            return;
        }
        display.getSize(point);
    }

    public final RectF calculateScreenLocation(View view) {
        int[] iArr = this.tmpScreenLocation;
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        Rect rect = this.samplingBounds;
        rect.left = i;
        rect.top = i2;
        rect.right = view.getWidth() + i;
        this.samplingBounds.bottom = view.getHeight() + i2;
        Rect rect2 = this.samplingBounds;
        int i3 = rect2.right;
        Point point = this.displaySize;
        int i4 = point.x;
        if (i3 > i4) {
            rect2.right = i4;
        }
        int i5 = rect2.bottom;
        int i6 = point.y;
        if (i5 > i6) {
            rect2.bottom = i6;
        }
        return new RectF(this.samplingBounds);
    }

    public final RectF convertBounds(RectF rectF) {
        Point point = this.displaySize;
        int i = point.x;
        int i2 = point.y;
        RectF rectF2 = new RectF();
        float f = i;
        float f2 = 0;
        float f3 = 1;
        rectF2.left = ((rectF.left / f) + f2) / f3;
        rectF2.right = ((rectF.right / f) + f2) / f3;
        float f4 = i2;
        rectF2.top = rectF.top / f4;
        rectF2.bottom = rectF.bottom / f4;
        return rectF2;
    }

    public final void dump(PrintWriter printWriter) {
        printWriter.println("[RegionSampler]");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "regionSamplingEnabled: ", this.regionSamplingEnabled);
        printWriter.println("regionDarkness: " + this.regionDarkness);
        FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "lightForegroundColor: ", Integer.toHexString(this.lightForegroundColor));
        FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "darkForegroundColor: ", Integer.toHexString(this.darkForegroundColor));
        printWriter.println("passed-in sampledView: " + this.sampledView);
        printWriter.println("calculated samplingBounds: " + this.samplingBounds);
        printWriter.println("sampledView width: " + this.sampledView.getWidth() + ", sampledView height: " + this.sampledView.getHeight());
        Point point = this.displaySize;
        printWriter.println("screen width: " + point.x + ", screen height: " + point.y);
        RectF rectFConvertBounds = convertBounds(calculateScreenLocation(this.sampledView));
        StringBuilder sb = new StringBuilder("sampledRegionWithOffset: ");
        sb.append(rectFConvertBounds);
        printWriter.println(sb.toString());
        String str = this.isLockscreen ? BcSmartspaceDataPlugin.UI_SURFACE_LOCK_SCREEN_AOD : "homescreen";
        printWriter.println("initialSampling for " + str + ": " + this.initialSampling);
    }

    public final void onColorsChanged(RectF rectF, WallpaperColors wallpaperColors) {
        boolean z = false;
        if (wallpaperColors != null && (wallpaperColors.getColorHints() & 1) == 1) {
            z = true;
        }
        this.regionDarkness = !z ? RegionDarkness.DARK : RegionDarkness.LIGHT;
        this.updateForegroundColor.invoke();
    }

    public final void startRegionSampler() {
        if (this.regionSamplingEnabled) {
            this.sampledView.addOnLayoutChangeListener(this.layoutChangedListener);
            RectF rectFCalculateScreenLocation = calculateScreenLocation(this.sampledView);
            if (rectFCalculateScreenLocation.isEmpty()) {
                return;
            }
            RectF rectFConvertBounds = convertBounds(rectFCalculateScreenLocation);
            if (rectFConvertBounds.left < 0.0d || rectFConvertBounds.right > 1.0d || rectFConvertBounds.top < 0.0d || rectFConvertBounds.bottom > 1.0d) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(rectFConvertBounds);
            WallpaperManager wallpaperManager = this.wallpaperManager;
            if (wallpaperManager != null) {
                wallpaperManager.addOnColorsChangedListener(this, arrayList, this.isLockscreen ? 2 : 1);
            }
            Executor executor = this.bgExecutor;
            if (executor != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.this$0 = this;
                anonymousClass1.$sampledRegionWithOffset = rectFConvertBounds;
                VarHandle.storeStoreFence();
                executor.execute(anonymousClass1);
            }
        }
    }

    public final void stopRegionSampler() {
        WallpaperManager wallpaperManager = this.wallpaperManager;
        if (wallpaperManager != null) {
            wallpaperManager.removeOnColorsChangedListener(this);
        }
        this.sampledView.removeOnLayoutChangeListener(this.layoutChangedListener);
    }

    public static /* synthetic */ void getDisplaySize$annotations() {
    }
}
