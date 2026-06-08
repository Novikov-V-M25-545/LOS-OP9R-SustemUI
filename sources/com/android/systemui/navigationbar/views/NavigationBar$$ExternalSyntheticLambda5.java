package com.android.systemui.navigationbar.views;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda5 implements View.OnTouchListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NavigationBar f$0;

    public /* synthetic */ NavigationBar$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.$r8$classId;
        NavigationBar navigationBar = this.f$0;
        switch (i) {
            case 0:
                CommandQueue commandQueue = navigationBar.mCommandQueue;
                int action = motionEvent.getAction() & 255;
                if (action == 0) {
                    commandQueue.preloadRecentApps();
                    return false;
                }
                if (action == 3) {
                    commandQueue.cancelPreloadRecentApps();
                    return false;
                }
                if (action != 1 || view.isPressed()) {
                    return false;
                }
                commandQueue.cancelPreloadRecentApps();
                return false;
            case 1:
                AutoHideController autoHideController = navigationBar.mAutoHideController;
                if (autoHideController == null) {
                    return false;
                }
                ((AutoHideControllerImpl) autoHideController).checkUserAutoHide(motionEvent);
                return false;
            default:
                return navigationBar.onHomeTouch(view, motionEvent);
        }
    }
}
