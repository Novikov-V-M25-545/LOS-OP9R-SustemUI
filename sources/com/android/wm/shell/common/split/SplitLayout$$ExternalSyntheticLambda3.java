package com.android.wm.shell.common.split;

import android.app.ActivityManager;
import android.content.Context;
import android.view.GestureDetector;
import android.view.SurfaceControl;
import com.android.wm.shell.splitscreen.StageCoordinator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ StageCoordinator.AnonymousClass1 f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        OffscreenTouchZone offscreenTouchZone = (OffscreenTouchZone) obj;
        StageCoordinator stageCoordinator = StageCoordinator.this;
        SurfaceControl surfaceControl = stageCoordinator.getTopLeftStage().mRootLeash;
        SurfaceControl surfaceControl2 = stageCoordinator.getBottomRightStage().mRootLeash;
        ActivityManager.RunningTaskInfo displayRootTaskInfo = stageCoordinator.mSplitMultiDisplayHelper.getDisplayRootTaskInfo();
        Context context = stageCoordinator.mContext;
        if (!offscreenTouchZone.mIsTopLeft) {
            surfaceControl = surfaceControl2;
        }
        offscreenTouchZone.mGestureDetector = new GestureDetector(context, offscreenTouchZone.mTapDetector);
        TouchInterceptLayer touchInterceptLayer = new TouchInterceptLayer("OffscreenTouchZone".concat(offscreenTouchZone.mIsTopLeft ? "TopLeft" : "BottomRight"));
        offscreenTouchZone.mInterceptLayer = touchInterceptLayer;
        touchInterceptLayer.inflate(displayRootTaskInfo, surfaceControl);
        TouchInterceptLayer touchInterceptLayer2 = offscreenTouchZone.mInterceptLayer;
        touchInterceptLayer2.touchListener = offscreenTouchZone.mTouchListener;
        touchInterceptLayer2.dragListener = offscreenTouchZone.mDragListener;
    }
}
