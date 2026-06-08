package com.android.systemui.screenshot.ui;

import android.util.DisplayMetrics;
import android.view.VelocityTracker;
import com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$$ExternalSyntheticLambda0;
import com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SwipeGestureListener {
    public DisplayMetrics displayMetrics;
    public ScreenshotShelfViewBinder$$ExternalSyntheticLambda1 onCancel;
    public ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 onDismiss;
    public long previousTime;
    public float previousX;
    public float startX;
    public VelocityTracker velocityTracker;
    public ScreenshotShelfView view;
}
