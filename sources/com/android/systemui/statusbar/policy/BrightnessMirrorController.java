package com.android.systemui.statusbar.policy;

import android.util.ArraySet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.settings.brightness.BrightnessMirrorHandler$brightnessMirrorListener$1;
import com.android.systemui.settings.brightness.BrightnessSliderController;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda1;
import com.android.wm.shell.R;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BrightnessMirrorController implements CallbackController {
    public FrameLayout mBrightnessMirror;
    public int mBrightnessMirrorBackgroundPadding;
    public ArraySet mBrightnessMirrorListeners;
    public NotificationShadeDepthController mDepthController;
    public int[] mInt2Cache;
    public int mLastBrightnessSliderWidth;
    public ShadeViewController mNotificationPanel;
    public NotificationShadeWindowView mStatusBarWindow;
    public BrightnessSliderController mToggleSliderController;
    public BrightnessSliderController.BrightnessSliderControllerFactory mToggleSliderFactory;
    public CentralSurfacesImpl$$ExternalSyntheticLambda1 mVisibilityCallback;

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        BrightnessMirrorHandler$brightnessMirrorListener$1 brightnessMirrorHandler$brightnessMirrorListener$1 = (BrightnessMirrorHandler$brightnessMirrorListener$1) obj;
        Objects.requireNonNull(brightnessMirrorHandler$brightnessMirrorListener$1);
        this.mBrightnessMirrorListeners.add(brightnessMirrorHandler$brightnessMirrorListener$1);
    }

    public final void reinflate$1() {
        NotificationShadeWindowView notificationShadeWindowView = this.mStatusBarWindow;
        int iIndexOfChild = notificationShadeWindowView.indexOfChild(this.mBrightnessMirror);
        notificationShadeWindowView.removeView(this.mBrightnessMirror);
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(notificationShadeWindowView.getContext()).inflate(R.layout.brightness_mirror_container, (ViewGroup) notificationShadeWindowView, false);
        this.mBrightnessMirror = frameLayout;
        BrightnessSliderController brightnessSliderControllerCreate = this.mToggleSliderFactory.create(frameLayout.getContext(), this.mBrightnessMirror);
        brightnessSliderControllerCreate.init();
        this.mBrightnessMirror.addView(brightnessSliderControllerCreate.mView, -1, -2);
        this.mToggleSliderController = brightnessSliderControllerCreate;
        notificationShadeWindowView.addView(this.mBrightnessMirror, iIndexOfChild);
        updateResources();
        for (int i = 0; i < this.mBrightnessMirrorListeners.size(); i++) {
            ((BrightnessMirrorHandler$brightnessMirrorListener$1) this.mBrightnessMirrorListeners.valueAt(i)).this$0.updateBrightnessMirror();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mBrightnessMirrorListeners.remove((BrightnessMirrorHandler$brightnessMirrorListener$1) obj);
    }

    public final void updateResources() {
        int dimensionPixelSize = this.mBrightnessMirror.getResources().getDimensionPixelSize(R.dimen.rounded_slider_background_padding);
        this.mBrightnessMirrorBackgroundPadding = dimensionPixelSize;
        this.mBrightnessMirror.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }
}
