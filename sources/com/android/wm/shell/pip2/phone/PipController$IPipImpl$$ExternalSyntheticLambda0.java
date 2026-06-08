package com.android.wm.shell.pip2.phone;

import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.phone.PipController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$IPipImpl$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Rect f$4;

    public /* synthetic */ PipController$IPipImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Rect[] rectArr;
        char c;
        Rect entryDestinationBounds;
        int i;
        DisplayLayout displayLayout;
        switch (this.$r8$classId) {
            case 0:
                int i2 = this.f$0;
                ComponentName componentName = (ComponentName) this.f$1;
                SurfaceControl surfaceControl = (SurfaceControl) this.f$3;
                Rect rect = this.f$4;
                PipController pipController = (PipController) obj;
                pipController.getClass();
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -394357184756239568L, 0, String.valueOf(componentName));
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("swipe_to_pip_overlay", surfaceControl);
                bundle.putParcelable("pip_app_bounds", rect);
                pipController.mPipTransitionState.setState(1, bundle);
                if (surfaceControl != null) {
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    pipController.mShellTaskOrganizer.reparentChildSurfaceToTask(i2, transaction, surfaceControl);
                    transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
                    transaction.apply();
                }
                PipController.PipAnimationListener pipAnimationListener = pipController.mPipRecentsAnimationListener;
                if (pipAnimationListener != null) {
                    pipAnimationListener.onPipAnimationStarted();
                }
                break;
            default:
                Rect[] rectArr2 = (Rect[]) this.f$1;
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.f$3;
                int i3 = this.f$0;
                Rect rect2 = this.f$4;
                PipController pipController2 = (PipController) obj;
                ComponentName componentName2 = runningTaskInfo.topActivity;
                ActivityInfo activityInfo = runningTaskInfo.topActivityInfo;
                int i4 = runningTaskInfo.displayId;
                PictureInPictureParams pictureInPictureParams = runningTaskInfo.pictureInPictureParams;
                PipBoundsAlgorithm pipBoundsAlgorithm = pipController2.mPipBoundsAlgorithm;
                PipTransitionState pipTransitionState = pipController2.mPipTransitionState;
                PipBoundsState pipBoundsState = pipController2.mPipBoundsState;
                PipDisplayLayoutState pipDisplayLayoutState = pipController2.mPipDisplayLayoutState;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    c = 1;
                    rectArr = rectArr2;
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8767559398966243625L, 0, String.valueOf(componentName2));
                } else {
                    rectArr = rectArr2;
                    c = 1;
                }
                if (pipTransitionState.isInPip() || (i = pipTransitionState.mState) == 3 || i == 2) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[c]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4865884633968264689L, 0, null);
                    }
                    entryDestinationBounds = null;
                } else {
                    if (DesktopExperienceFlags.ENABLE_CONNECTED_DISPLAYS_PIP.isTrue() && (displayLayout = pipController2.mDisplayController.getDisplayLayout(i4)) != null) {
                        pipDisplayLayoutState.setDisplayId(i4);
                        pipDisplayLayoutState.mDisplayLayout.set(displayLayout);
                    }
                    pipBoundsState.setNamedUnrestrictedKeepClearArea(0, rect2);
                    pipDisplayLayoutState.rotateTo(i3);
                    pipBoundsState.setBoundsStateForEntry(componentName2, activityInfo, pictureInPictureParams, pipBoundsAlgorithm);
                    pipBoundsState.updateMinMaxSize(pipBoundsState.mAspectRatio);
                    entryDestinationBounds = pipBoundsAlgorithm.getEntryDestinationBounds();
                }
                rectArr[0] = entryDestinationBounds;
                break;
        }
    }
}
