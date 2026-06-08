package com.android.wm.shell.pip.phone;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.RemoteException;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$IPipImpl$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ Rect[] f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Rect f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Point point;
        Rect[] rectArr;
        Rect[] rectArr2 = this.f$0;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$1;
        int i = this.f$2;
        Rect rect = this.f$3;
        PipController pipController = (PipController) obj;
        ComponentName componentName = runningTaskInfo.topActivity;
        ActivityInfo activityInfo = runningTaskInfo.topActivityInfo;
        PictureInPictureParams pictureInPictureParams = runningTaskInfo.pictureInPictureParams;
        PipBoundsState pipBoundsState = pipController.mPipBoundsState;
        pipBoundsState.setNamedUnrestrictedKeepClearArea(0, rect);
        pipController.mPipDisplayLayoutState.rotateTo(i);
        Point point2 = pipBoundsState.mMinSize;
        Point point3 = pipBoundsState.mMaxSize;
        pipBoundsState.updateMinMaxSize(pictureInPictureParams.hasSetAspectRatio() ? pictureInPictureParams.getAspectRatioFloat() : pipController.mPipBoundsAlgorithm.mDefaultAspectRatio);
        PipTaskOrganizer pipTaskOrganizer = pipController.mPipTaskOrganizer;
        PipTransitionState pipTransitionState = pipTaskOrganizer.mPipTransitionState;
        PipBoundsAlgorithm pipBoundsAlgorithm = pipTaskOrganizer.mPipBoundsAlgorithm;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            point = point2;
            rectArr = rectArr2;
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8997930464045709859L, 0, String.valueOf(componentName), String.valueOf(pipTransitionState));
        } else {
            point = point2;
            rectArr = rectArr2;
        }
        pipTransitionState.mInSwipePipToHomeTransition = true;
        pipTaskOrganizer.mPipTransitionController.getClass();
        try {
            ActivityTaskManager.getService().onPictureInPictureUiStateChanged(new PictureInPictureUiState.Builder().setTransitioningToPip(true).build());
        } catch (RemoteException | IllegalStateException unused) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8189372673897383003L, 0, null);
            }
        }
        pipTaskOrganizer.mPipBoundsState.setBoundsStateForEntry(componentName, activityInfo, pictureInPictureParams, pipBoundsAlgorithm);
        Rect entryDestinationBounds = pipBoundsAlgorithm.getEntryDestinationBounds();
        Point point4 = point;
        pipBoundsState.mMinSize.set(point4.x, point4.y);
        pipBoundsState.mMaxSize.set(point3.x, point3.y);
        pipBoundsState.mNormalBounds.set(entryDestinationBounds);
        rectArr[0] = entryDestinationBounds;
    }
}
