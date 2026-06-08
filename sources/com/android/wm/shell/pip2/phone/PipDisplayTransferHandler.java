package com.android.wm.shell.pip2.phone;

import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Trace;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipDisplayTransferHandler implements PipTransitionState.PipTransitionStateChangedListener {
    public final Context mContext;
    public final DisplayController mDisplayController;
    public boolean mIsMirrorShown;
    ArrayMap mOnDragMirrorPerDisplayId = new ArrayMap();
    public final PipBoundsAlgorithm mPipBoundsAlgorithm;
    public final PipBoundsState mPipBoundsState;
    public final PipDisplayLayoutState mPipDisplayLayoutState;
    public PipResizeAnimatorSupplier mPipResizeAnimatorSupplier;
    public final PipScheduler mPipScheduler;
    public PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    public final PipTransitionState mPipTransitionState;
    public final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    public PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    int mTargetDisplayId;
    boolean mWaitingForDisplayTransfer;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    interface PipResizeAnimatorSupplier {
        PipResizeAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, int i);
    }

    public PipDisplayTransferHandler(Context context, PipTransitionState pipTransitionState, PipScheduler pipScheduler, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, PipBoundsState pipBoundsState, DisplayController displayController, PipDisplayLayoutState pipDisplayLayoutState, PipBoundsAlgorithm pipBoundsAlgorithm, PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        this.mContext = context;
        this.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        this.mPipScheduler = pipScheduler;
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mPipBoundsState = pipBoundsState;
        this.mDisplayController = displayController;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipResizeAnimatorSupplier = new PipDisplayTransferHandler$$ExternalSyntheticLambda0();
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public final void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        if (i2 == 5) {
            if (bundle.containsKey("origin_display_id") && bundle.containsKey("target_display_id")) {
                int i3 = bundle.getInt("origin_display_id");
                int i4 = bundle.getInt("target_display_id");
                this.mTargetDisplayId = i4;
                if (i3 == i4) {
                    return;
                }
                this.mWaitingForDisplayTransfer = true;
                Rect rect = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
                PipScheduler pipScheduler = this.mPipScheduler;
                pipScheduler.getClass();
                Trace.instant(32L, "PipScheduler#scheduleMoveToDisplay: " + i4);
                PipTransitionState pipTransitionState = pipScheduler.mPipTransitionState;
                WindowContainerToken pipTaskToken = pipTransitionState.getPipTaskToken();
                DisplayAreaInfo displayAreaInfo = pipScheduler.mPipDesktopState.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i4);
                if (pipTaskToken == null || !pipTransitionState.isInPip() || displayAreaInfo == null) {
                    return;
                }
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                WindowContainerToken windowContainerToken = displayAreaInfo.token;
                windowContainerTransaction.setBounds(pipTaskToken, rect);
                windowContainerTransaction.reparent(pipTaskToken, windowContainerToken, true);
                pipScheduler.mPipTransitionController.startPipBoundsChangeTransition(250, windowContainerTransaction);
                return;
            }
            return;
        }
        if (i2 != 6) {
            if (i2 != 9) {
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3459479120988418435L, 0, "PipDisplayTransferHandler");
            }
            removeMirrors();
            return;
        }
        if (this.mWaitingForDisplayTransfer) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -21192042610607075L, 4, "PipDisplayTransferHandler", Long.valueOf(this.mTargetDisplayId));
            }
            PipTransitionState pipTransitionState2 = this.mPipTransitionState;
            SurfaceControl surfaceControl = pipTransitionState2.mPinnedTaskLeash;
            TaskInfo taskInfo = pipTransitionState2.mPipTaskInfo;
            TaskInfo taskInfo2 = pipTransitionState2.mPipCandidateTaskInfo;
            int i5 = bundle.getInt("animating_bounds_change_duration", 0);
            SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) bundle.getParcelable("pip_start_tx", SurfaceControl.Transaction.class);
            SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) bundle.getParcelable("pip_finish_tx", SurfaceControl.Transaction.class);
            Rect rect2 = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
            Trace.instant(32L, "PipDisplayTransferHandler#changingPipBounds");
            PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.mPipSurfaceTransactionHelper;
            pipSurfaceTransactionHelper.round(transaction, surfaceControl, true);
            pipSurfaceTransactionHelper.shadow(transaction, surfaceControl, true);
            pipTransitionState2.setState(8, null);
            pipTransitionState2.setState(9, null);
            pipTransitionState2.mPinnedTaskLeash = surfaceControl;
            pipTransitionState2.mPipTaskInfo = taskInfo;
            pipTransitionState2.mPipCandidateTaskInfo = taskInfo2;
            PipResizeAnimator pipResizeAnimator = this.mPipResizeAnimatorSupplier.get(this.mContext, this.mPipSurfaceTransactionHelper, surfaceControl, transaction, transaction2, rect2, this.mPipBoundsState.getBounds(), rect2, i5);
            PipDisplayTransferHandler$$ExternalSyntheticLambda1 pipDisplayTransferHandler$$ExternalSyntheticLambda1 = new PipDisplayTransferHandler$$ExternalSyntheticLambda1();
            pipDisplayTransferHandler$$ExternalSyntheticLambda1.f$0 = this;
            pipDisplayTransferHandler$$ExternalSyntheticLambda1.f$1 = rect2;
            VarHandle.storeStoreFence();
            pipResizeAnimator.mAnimationEndCallback = pipDisplayTransferHandler$$ExternalSyntheticLambda1;
            pipResizeAnimator.start();
        }
    }

    public final void removeMirrors() {
        SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
        Iterator it = this.mOnDragMirrorPerDisplayId.values().iterator();
        while (it.hasNext()) {
            transaction.remove((SurfaceControl) it.next());
        }
        transaction.apply();
        this.mOnDragMirrorPerDisplayId.clear();
    }

    public void setPipResizeAnimatorSupplier(PipResizeAnimatorSupplier pipResizeAnimatorSupplier) {
        this.mPipResizeAnimatorSupplier = pipResizeAnimatorSupplier;
    }

    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }

    public void setSurfaceTransactionHelper(PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
    }
}
