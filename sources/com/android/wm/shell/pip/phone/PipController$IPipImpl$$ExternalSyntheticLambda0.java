package com.android.wm.shell.pip.phone;

import android.content.ComponentName;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTaskOrganizer$$ExternalSyntheticLambda11;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$IPipImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ ComponentName f$1;
    public /* synthetic */ Rect f$2;
    public /* synthetic */ SurfaceControl f$3;
    public /* synthetic */ Rect f$4;
    public /* synthetic */ Rect f$5;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f$0;
        ComponentName componentName = this.f$1;
        Rect rect = this.f$2;
        SurfaceControl surfaceControl = this.f$3;
        Rect rect2 = this.f$4;
        Rect rect3 = this.f$5;
        PipTaskOrganizer pipTaskOrganizer = ((PipController) obj).mPipTaskOrganizer;
        PipTransitionState pipTransitionState = pipTaskOrganizer.mPipTransitionState;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -193681310390012114L, 0, String.valueOf(componentName), String.valueOf(pipTransitionState));
        }
        if (pipTransitionState.mInSwipePipToHomeTransition) {
            pipTaskOrganizer.mPipBoundsState.setBounds(rect);
            pipTaskOrganizer.mPipOverlay = surfaceControl;
            if (surfaceControl != null) {
                pipTaskOrganizer.mAppBounds.set(rect2);
            } else {
                pipTaskOrganizer.mAppBounds.setEmpty();
            }
            pipTaskOrganizer.mSwipeSourceRectHint = rect3;
            if (surfaceControl != null) {
                SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) pipTaskOrganizer.mSurfaceControlTransactionFactory).getTransaction();
                pipTaskOrganizer.mTaskOrganizer.reparentChildSurfaceToTask(i, transaction, surfaceControl);
                transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
                transaction.apply();
                WeakReference weakReference = new WeakReference(surfaceControl);
                long j = ((long) (pipTaskOrganizer.mEnterAnimationDuration + 500 + PipTaskOrganizer.EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS)) * 2;
                ShellExecutor shellExecutor = pipTaskOrganizer.mMainExecutor;
                PipTaskOrganizer$$ExternalSyntheticLambda11 pipTaskOrganizer$$ExternalSyntheticLambda11 = new PipTaskOrganizer$$ExternalSyntheticLambda11(1);
                pipTaskOrganizer$$ExternalSyntheticLambda11.f$0 = pipTaskOrganizer;
                pipTaskOrganizer$$ExternalSyntheticLambda11.f$1 = weakReference;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).executeDelayed(pipTaskOrganizer$$ExternalSyntheticLambda11, j);
            }
        }
    }
}
