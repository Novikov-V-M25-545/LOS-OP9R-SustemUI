package com.android.wm.shell.back;

import android.graphics.Color;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import com.android.internal.graphics.ColorUtils;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda17;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BackAnimationBackground {
    public boolean mBackgroundIsDark;
    public SurfaceControl mBackgroundSurface;
    public EdgeBackGestureHandler$$ExternalSyntheticLambda17 mCustomizer;
    public boolean mIsRequestingStatusBarAppearance;
    public RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    public Rect mStartBounds;
    public int mStatusbarHeight;

    public final void customizeStatusBarAppearance(int i) {
        if (this.mCustomizer == null || this.mStartBounds.isEmpty()) {
            return;
        }
        boolean z = i > this.mStatusbarHeight / 2;
        if (z == this.mIsRequestingStatusBarAppearance) {
            return;
        }
        this.mIsRequestingStatusBarAppearance = z;
        if (z) {
            this.mCustomizer.customizeStatusBarAppearance(new AppearanceRegion(this.mBackgroundIsDark ? 0 : 8, this.mStartBounds));
        } else {
            this.mCustomizer.customizeStatusBarAppearance(null);
        }
    }

    public final void ensureBackground(Rect rect, int i, SurfaceControl.Transaction transaction, int i2, Rect rect2, float f, int i3) {
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.mRootTaskDisplayAreaOrganizer;
        if (this.mBackgroundSurface != null) {
            return;
        }
        this.mBackgroundIsDark = ColorUtils.calculateLuminance(i) < 0.5d;
        float[] fArr = {Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f};
        SurfaceControl.Builder colorLayer = new SurfaceControl.Builder().setName("back-animation-background").setCallsite("BackAnimationBackground").setColorLayer();
        if (DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue()) {
            rootTaskDisplayAreaOrganizer.attachToDisplayArea(i3, colorLayer);
        } else {
            rootTaskDisplayAreaOrganizer.attachToDisplayArea(0, colorLayer);
        }
        SurfaceControl surfaceControlBuild = colorLayer.build();
        this.mBackgroundSurface = surfaceControlBuild;
        transaction.setColor(surfaceControlBuild, fArr).setLayer(this.mBackgroundSurface, -1).show(this.mBackgroundSurface);
        if (rect2 != null && !rect2.isEmpty()) {
            transaction.setCrop(this.mBackgroundSurface, rect2).setCornerRadius(this.mBackgroundSurface, f);
        }
        this.mStartBounds = rect;
        this.mIsRequestingStatusBarAppearance = false;
        this.mStatusbarHeight = i2;
    }
}
