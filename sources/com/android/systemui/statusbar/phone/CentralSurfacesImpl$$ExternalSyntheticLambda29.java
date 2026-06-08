package com.android.systemui.statusbar.phone;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.statusbar.NotificationRemoteInputManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda29 implements View.OnTouchListener {
    public /* synthetic */ CentralSurfacesImpl f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        ((AutoHideControllerImpl) centralSurfacesImpl.mAutoHideController).checkUserAutoHide(motionEvent);
        NotificationRemoteInputManager notificationRemoteInputManager = centralSurfacesImpl.mRemoteInputManager;
        notificationRemoteInputManager.getClass();
        if (motionEvent.getAction() == 4 && motionEvent.getX() == 0.0f && motionEvent.getY() == 0.0f && notificationRemoteInputManager.isRemoteInputActive()) {
            notificationRemoteInputManager.closeRemoteInputs();
        }
        if (centralSurfacesImpl.mQsController.isCustomizing()) {
            centralSurfacesImpl.mShadeController.onStatusBarTouch(motionEvent);
        }
        return centralSurfacesImpl.getNotificationShadeWindowViewController().mView.onTouchEvent(motionEvent);
    }
}
