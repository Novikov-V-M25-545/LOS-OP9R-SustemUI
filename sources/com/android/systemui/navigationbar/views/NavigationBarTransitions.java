package com.android.systemui.navigationbar.views;

import android.util.SparseArray;
import android.view.View;
import com.android.systemui.navigationbar.views.buttons.ButtonDispatcher;
import com.android.systemui.navigationbar.views.buttons.ButtonInterface;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.shared.navigationbar.KeyButtonRipple;
import com.android.systemui.shared.rotation.FloatingRotationButton;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.android.systemui.statusbar.phone.LightBarTransitionsController;
import com.android.systemui.util.Utils;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NavigationBarTransitions extends BarTransitions implements LightBarTransitionsController.DarkIntensityApplier {
    public boolean mAllowAutoDimWallpaperNotVisible;
    public boolean mAutoDim;
    public List mDarkIntensityListeners;
    public DisplayTracker mDisplayTracker;
    public LightBarTransitionsController mLightTransitionsController;
    public boolean mLightsOut;
    public List mListeners;
    public int mNavBarMode;
    public View mNavButtons;
    public NavigationBarView mView;
    public boolean mWallpaperVisible;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface DarkIntensityListener {
        void onDarkIntensity(float f);
    }

    @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
    public final void applyDarkIntensity(float f) {
        NavigationBarView navigationBarView = this.mView;
        SparseArray sparseArray = navigationBarView.mButtonDispatchers;
        int size = sparseArray.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            ButtonDispatcher buttonDispatcher = (ButtonDispatcher) sparseArray.valueAt(size);
            buttonDispatcher.mDarkIntensity = Float.valueOf(f);
            int size2 = buttonDispatcher.mViews.size();
            for (int i = 0; i < size2; i++) {
                if (buttonDispatcher.mViews.get(i) instanceof ButtonInterface) {
                    ((ButtonInterface) buttonDispatcher.mViews.get(i)).setDarkIntensity(f);
                }
            }
            size--;
        }
        FloatingRotationButton floatingRotationButton = navigationBarView.mRotationButtonController.mRotationButton;
        if (floatingRotationButton != null) {
            KeyButtonRipple keyButtonRipple = floatingRotationButton.mKeyButtonView.mRipple;
            keyButtonRipple.getClass();
            keyButtonRipple.mDark = f >= 0.5f;
        }
        Iterator it = this.mDarkIntensityListeners.iterator();
        while (it.hasNext()) {
            ((DarkIntensityListener) it.next()).onDarkIntensity(f);
        }
        if (this.mAutoDim) {
            applyLightsOut(false, true);
        }
    }

    public final void applyLightsOut(boolean z, boolean z2) {
        int i = this.mMode;
        boolean z3 = i == 3 || i == 6 || (this.mAllowAutoDimWallpaperNotVisible && this.mAutoDim && !this.mWallpaperVisible && i != 5);
        if (z2 || z3 != this.mLightsOut) {
            this.mLightsOut = z3;
            View view = this.mNavButtons;
            if (view == null) {
                return;
            }
            view.animate().cancel();
            float f = z3 ? (this.mLightTransitionsController.mDarkIntensity / 10.0f) + 0.6f : 1.0f;
            if (z) {
                this.mNavButtons.animate().alpha(f).setDuration(z3 ? 1500 : 250).start();
            } else {
                this.mNavButtons.setAlpha(f);
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
    public final int getTintAnimationDuration() {
        if (Utils.isGesturalModeOnDefaultDisplay(this.mView.getContext(), this.mDisplayTracker, this.mNavBarMode)) {
            return Math.max(1700, 400);
        }
        return 120;
    }

    @Override // com.android.systemui.shared.statusbar.phone.BarTransitions
    public final void onTransition(int i, int i2, boolean z) {
        applyModeBackground(i2, z);
        applyLightsOut(z, false);
        Iterator it = this.mListeners.iterator();
        while (it.hasNext()) {
            NavigationBar navigationBar = ((NavigationBar$$ExternalSyntheticLambda2) it.next()).f$0;
            RegionSamplingHelper regionSamplingHelper = navigationBar.mRegionSamplingHelper;
            if (i2 == 4) {
                regionSamplingHelper.stop();
                navigationBar.mNavigationBarTransitions.mLightTransitionsController.setIconsDark(false, true);
            } else {
                regionSamplingHelper.start(navigationBar.mSamplingBounds);
            }
        }
    }

    public final void setAutoDim(boolean z) {
        if ((z && Utils.isGesturalModeOnDefaultDisplay(this.mView.getContext(), this.mDisplayTracker, this.mNavBarMode)) || this.mAutoDim == z) {
            return;
        }
        this.mAutoDim = z;
        applyLightsOut(true, false);
    }
}
