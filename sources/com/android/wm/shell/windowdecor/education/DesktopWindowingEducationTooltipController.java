package com.android.wm.shell.windowdecor.education;

import android.content.Context;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopWindowingEducationTooltipController implements DisplayChangeController.OnDisplayChangingListener {
    public AdditionalSystemViewContainer.Factory additionalSystemViewContainerFactory;
    public PhysicsAnimator animator;
    public Context context;
    public DisplayController displayController;
    public AdditionalSystemViewContainer popupWindow;
    public Lazy springConfig$delegate;

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i2 % 2 == i3 % 2) {
            return;
        }
        PhysicsAnimator physicsAnimator = this.animator;
        if (physicsAnimator != null) {
            physicsAnimator.spring(DynamicAnimation.ALPHA, 0.0f);
            physicsAnimator.spring(DynamicAnimation.SCALE_X, 0.0f);
            physicsAnimator.spring(DynamicAnimation.SCALE_Y, 0.0f);
            physicsAnimator.start();
        }
        this.animator = null;
        AdditionalSystemViewContainer additionalSystemViewContainer = this.popupWindow;
        if (additionalSystemViewContainer != null) {
            additionalSystemViewContainer.releaseView();
        }
        this.popupWindow = null;
        this.displayController.mChangeController.mDisplayChangeListener.remove(this);
    }
}
