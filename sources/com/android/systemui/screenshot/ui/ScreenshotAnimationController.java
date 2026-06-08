package com.android.systemui.screenshot.ui;

import android.animation.Animator;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.window.DesktopExperienceFlags;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotAnimationController {
    public static final DesktopExperienceFlags.DesktopExperienceFlag SCREENSHOT_DISMISSAL_SPRING = new DesktopExperienceFlags.DesktopExperienceFlag(ScreenshotAnimationController$Companion$SCREENSHOT_DISMISSAL_SPRING$1.INSTANCE, true, "com.android.systemui.screenshot_dismissal_spring");
    public View actionContainer;
    public Animator animator;
    public SpringAnimation dismissalSpring;
    public List fadeUI;
    public Interpolator fastOutSlowIn;
    public View flashView;
    public ImageView screenshotPreview;
    public ImageView scrollTransitionPreview;
    public ImageView scrollingScrim;
    public List staticUI;
    public ScreenshotShelfView view;
    public ScreenshotViewModel viewModel;

    public final float getAdjustedVelocity(Float f) {
        ScreenshotShelfView screenshotShelfView = this.view;
        if (f != null && Math.abs(f.floatValue()) >= 0.005f) {
            return Math.max(1.5f, Math.abs(f.floatValue())) * Math.signum(f.floatValue());
        }
        if (!SCREENSHOT_DISMISSAL_SPRING.isTrue()) {
            return screenshotShelfView.getResources().getConfiguration().getLayoutDirection() == 0 ? -1.5f : 1.5f;
        }
        Rect rect = new Rect();
        screenshotShelfView.getBoundsOnScreen(rect);
        return ((float) rect.centerX()) < ((float) screenshotShelfView.getResources().getDisplayMetrics().widthPixels) / 2.0f ? -1.5f : 1.5f;
    }
}
