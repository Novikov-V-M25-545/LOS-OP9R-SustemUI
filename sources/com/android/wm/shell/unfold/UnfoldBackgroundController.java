package com.android.wm.shell.unfold;

import android.content.Context;
import android.graphics.Color;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldBackgroundController {
    public float[] mBackgroundColor;
    public float[] mBackgroundColorSet;
    public SurfaceControl mBackgroundLayer;
    public float[] mSplitScreenBackgroundColor;
    public boolean mSplitScreenVisible;

    public static float[] getRGBColorFromId(int i, Context context) {
        int color = context.getResources().getColor(i);
        return new float[]{Color.red(color) / 255.0f, Color.green(color) / 255.0f, Color.blue(color) / 255.0f};
    }

    public final void ensureBackground(SurfaceControl.Transaction transaction) {
        float[] fArr = this.mSplitScreenVisible ? this.mSplitScreenBackgroundColor : this.mBackgroundColor;
        SurfaceControl surfaceControl = this.mBackgroundLayer;
        if (surfaceControl != null) {
            if (this.mBackgroundColorSet != fArr) {
                transaction.setColor(surfaceControl, fArr);
                this.mBackgroundColorSet = fArr;
                return;
            }
            return;
        }
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("app-unfold-background").setCallsite("AppUnfoldTransitionController").setColorLayer().build();
        this.mBackgroundLayer = surfaceControlBuild;
        transaction.setColor(surfaceControlBuild, fArr).show(this.mBackgroundLayer).setLayer(this.mBackgroundLayer, -1);
        this.mBackgroundColorSet = fArr;
    }
}
