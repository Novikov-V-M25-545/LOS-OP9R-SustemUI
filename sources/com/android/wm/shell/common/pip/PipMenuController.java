package com.android.wm.shell.common.pip;

import android.content.Context;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.WindowManager;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface PipMenuController {
    static WindowManager.LayoutParams getPipMenuLayoutParams(int i, int i2, Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i2, 2038, 537133072, -3);
        layoutParams.privateFlags |= 536870912;
        layoutParams.setTitle("PipMenuView");
        layoutParams.accessibilityTitle = context.getResources().getString(R.string.pip_menu_accessibility_title);
        return layoutParams;
    }

    void attach(SurfaceControl surfaceControl);

    void detach();

    boolean isMenuVisible();

    void movePipMenu(Rect rect, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl);

    void resizePipMenu(Rect rect, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl);

    void updateMenuBounds(Rect rect);
}
