package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.IntArray;
import android.util.Pair;
import android.util.Slog;
import android.util.SparseBooleanArray;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.PictureInPictureSurfaceTransaction;
import android.window.TaskSnapshot;
import android.window.TaskSnapshotManager;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.internal.os.IResultReceiver;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.split.SplitBounds;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecentsTransitionHandler implements Transitions.TransitionHandler, Transitions.TransitionObserver {
    public static final IBinder SYNTHETIC_TRANSITION = new Binder();
    public Color mBackgroundColor;
    public Optional mBubbleController;
    public ArrayList mControllers;
    public DesksOrganizer mDesksOrganizer;
    public DisplayController mDisplayController;
    public ShellExecutor mExecutor;
    public Supplier mFinishTransactionSupplier;
    public ArrayList mMixers;
    public RecentTasksController mRecentTasksController;
    public ShellTaskOrganizer mShellTaskOrganizer;
    public ArrayList mStateListeners;
    public Transitions mTransitions;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class RecentsController extends IRecentsAnimationController$Stub {
        public static final /* synthetic */ int $r8$clinit = 0;
        public ArrayList mClosingTasks;
        public RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6 mDeathHandler;
        public final int mDisplayId;
        public Transitions.TransitionFinishCallback mFinishCB;
        public SurfaceControl.Transaction mFinishTransaction;
        public TransitionInfo mInfo;
        public final int mInstanceId;
        public boolean mKeyguardLocked;
        public ArrayMap mLeashMap;
        public IRecentsAnimationRunner mListener;
        public TransitionInfo mMergingInfo;
        public boolean mOpeningSeparateHome;
        public ArrayList mOpeningTasks;
        public WindowContainerToken mPausingDesk;
        public boolean mPausingSeparateHome;
        public ArrayList mPausingTasks;
        public SurfaceControl.Transaction mPendingFinishTransaction;
        public IBinder mPendingFinishTransition;
        public Pair mPendingPauseSnapshotsForCancel;
        public IResultReceiver mPendingRunnerFinishCb;
        public WindowContainerToken mPipTask;
        public int mPipTaskId;
        public PictureInPictureSurfaceTransaction mPipTransaction;
        public WindowContainerToken mRecentsTask;
        public int mRecentsTaskId;
        public int mState;
        public Transitions.TransitionHandler mTakeoverHandler;
        public IBinder mTransition;
        public boolean mWillFinishToHome;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class PendingFinishTransitionHandler implements Transitions.TransitionHandler {
            public /* synthetic */ RecentsController this$1;

            @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
            public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
                return null;
            }

            @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
            public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
                RecentsController recentsController = this.this$1;
                if (recentsController.mPendingFinishTransition == null) {
                    return;
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 2453918240060944389L, 1, Long.valueOf(recentsController.mInstanceId));
                }
                recentsController.onFinishInner(null);
            }

            @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
            public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -6737537019866497532L, 1, Long.valueOf(this.this$1.mInstanceId));
                }
                return false;
            }
        }

        public RecentsController(IRecentsAnimationRunner iRecentsAnimationRunner, int i) {
            attachInterface(this, "com.android.wm.shell.recents.IRecentsAnimationController");
            this.mFinishCB = null;
            this.mFinishTransaction = null;
            this.mPausingTasks = null;
            this.mPausingDesk = null;
            this.mClosingTasks = null;
            this.mOpeningTasks = null;
            this.mPipTask = null;
            this.mPipTaskId = -1;
            this.mRecentsTask = null;
            this.mRecentsTaskId = -1;
            this.mInfo = null;
            this.mOpeningSeparateHome = false;
            this.mPausingSeparateHome = false;
            this.mLeashMap = null;
            this.mPipTransaction = null;
            this.mTransition = null;
            this.mKeyguardLocked = false;
            this.mWillFinishToHome = false;
            this.mTakeoverHandler = null;
            this.mState = 0;
            this.mInstanceId = System.identityHashCode(this);
            this.mDisplayId = i;
            this.mListener = iRecentsAnimationRunner;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6();
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6.f$0 = this;
            VarHandle.storeStoreFence();
            this.mDeathHandler = recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6;
            try {
                ((IRecentsAnimationRunner$Stub$Proxy) iRecentsAnimationRunner).mRemote.linkToDeath(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6, 0);
            } catch (RemoteException e) {
                Slog.e("RecentsTransitionHandler", "RecentsController: failed to link to death", e);
                this.mListener = null;
            }
        }

        public final void cancel(String str, boolean z) {
            if (this.mTransition == RecentsTransitionHandler.SYNTHETIC_TRANSITION) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7929383390866127656L, 1, Long.valueOf(this.mInstanceId), str);
                }
                try {
                    ((IRecentsAnimationRunner$Stub$Proxy) this.mListener).onAnimationCanceled(new int[0], new TaskSnapshot[0]);
                } catch (RemoteException e) {
                    Slog.e("RecentsTransitionHandler", "Error canceling previous recents animation", e);
                }
                cleanUp();
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 670018289057347867L, 61, Long.valueOf(this.mInstanceId), Boolean.TRUE, Boolean.valueOf(z), str);
            }
            if (this.mListener != null) {
                if (z) {
                    Pair snapshotsForPausingTasks = this.mPendingPauseSnapshotsForCancel;
                    if (snapshotsForPausingTasks == null) {
                        snapshotsForPausingTasks = getSnapshotsForPausingTasks();
                    }
                    sendCancel((int[]) snapshotsForPausingTasks.first, (TaskSnapshot[]) snapshotsForPausingTasks.second);
                } else {
                    sendCancel(null, null);
                }
            }
            TransitionInfo transitionInfo = this.mMergingInfo;
            if (transitionInfo != null && this.mPausingTasks != null && transitionInfo.getType() == 6 && TransitionUtil.hasDisplayChange(this.mMergingInfo)) {
                List changes = this.mMergingInfo.getChanges();
                for (int size = changes.size() - 1; size >= 0; size--) {
                    TransitionInfo.Change change = (TransitionInfo.Change) changes.get(size);
                    if (change.getTaskInfo() != null && change.getMode() == 6 && TaskState.indexOf(this.mPausingTasks, change) >= 0) {
                        change.setMode(4);
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 8558764067932683865L, 5, Long.valueOf(this.mInstanceId), Long.valueOf(r6.taskId));
                        }
                    }
                }
            }
            if (this.mFinishCB == null) {
                cleanUp();
                return;
            }
            if (!z) {
                finishInner(true, false, null, "cancel");
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8843963695800763331L, 1, Long.valueOf(this.mInstanceId));
            }
            IBinder iBinder = this.mTransition;
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7();
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7.f$0 = this;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7.f$1 = iBinder;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).executeDelayed(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7, 200L);
        }

        public final void cleanUp() {
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 3856935944170387493L, 1, Long.valueOf(this.mInstanceId));
            }
            IRecentsAnimationRunner iRecentsAnimationRunner = this.mListener;
            if (iRecentsAnimationRunner != null && (recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6 = this.mDeathHandler) != null) {
                ((IRecentsAnimationRunner$Stub$Proxy) iRecentsAnimationRunner).mRemote.unlinkToDeath(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6, 0);
                this.mDeathHandler = null;
            }
            this.mListener = null;
            this.mFinishCB = null;
            if (this.mLeashMap != null) {
                for (int i = 0; i < this.mLeashMap.size(); i++) {
                    ((SurfaceControl) this.mLeashMap.valueAt(i)).release();
                }
                this.mLeashMap = null;
            }
            this.mFinishTransaction = null;
            this.mPausingTasks = null;
            this.mPausingDesk = null;
            this.mClosingTasks = null;
            this.mOpeningTasks = null;
            this.mInfo = null;
            this.mMergingInfo = null;
            this.mTransition = null;
            this.mPendingPauseSnapshotsForCancel = null;
            this.mPipTaskId = -1;
            this.mPipTask = null;
            this.mPipTransaction = null;
            this.mPendingRunnerFinishCb = null;
            this.mPendingFinishTransition = null;
            SurfaceControl.Transaction transaction = this.mPendingFinishTransaction;
            if (transaction != null) {
                transaction.close();
            }
            this.mPendingFinishTransaction = null;
            RecentsTransitionHandler.this.mControllers.remove(this);
            for (int i2 = 0; i2 < RecentsTransitionHandler.this.mStateListeners.size(); i2++) {
                ((RecentsTransitionStateListener) RecentsTransitionHandler.this.mStateListeners.get(i2)).onTransitionStateChanged(1);
            }
        }

        public final void consumeMerge(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7456572021788229708L, 1, Long.valueOf(this.mInstanceId));
            }
            transaction.apply();
            this.mFinishTransaction = transaction2;
            if (!DesktopModeFlags.ENABLE_DESKTOP_RECENTS_TRANSITIONS_CORNERS_BUGFIX.isTrue()) {
                transitionInfo.releaseAnimSurfaces();
            }
            transitionFinishCallback.onTransitionFinished(null);
        }

        /* JADX WARN: Removed duplicated region for block: B:168:0x0384 A[LOOP:1: B:166:0x037a->B:168:0x0384, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:171:0x039a  */
        /* JADX WARN: Removed duplicated region for block: B:182:0x03f5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void finishInner(boolean r20, boolean r21, com.android.internal.os.IResultReceiver r22, java.lang.String r23) {
            /*
                Method dump skipped, instruction units count: 1061
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.recents.RecentsTransitionHandler.RecentsController.finishInner(boolean, boolean, com.android.internal.os.IResultReceiver, java.lang.String):void");
        }

        public ArrayMap getLeashMapForTesting() {
            return this.mLeashMap;
        }

        public final Pair getSnapshotsForPausingTasks() {
            TaskSnapshot[] taskSnapshotArr;
            ArrayList arrayList = this.mPausingTasks;
            int[] iArr = null;
            if (arrayList == null || arrayList.size() <= 0) {
                taskSnapshotArr = null;
            } else {
                int[] iArr2 = new int[this.mPausingTasks.size()];
                taskSnapshotArr = new TaskSnapshot[this.mPausingTasks.size()];
                for (int i = 0; i < this.mPausingTasks.size(); i++) {
                    try {
                        TaskState taskState = (TaskState) this.mPausingTasks.get(0);
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -564434088454636251L, 5, Long.valueOf(this.mInstanceId), Long.valueOf(taskState.mTaskInfo.taskId));
                        }
                        taskSnapshotArr[i] = TaskSnapshotManager.getInstance().takeTaskSnapshot(taskState.mTaskInfo.taskId, true);
                    } catch (RemoteException unused) {
                        taskSnapshotArr = null;
                    }
                }
                iArr = iArr2;
            }
            return new Pair(iArr, taskSnapshotArr);
        }

        public final void onFinishInner(WindowContainerTransaction windowContainerTransaction) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 8994155724944389193L, 1, Long.valueOf(this.mInstanceId));
            }
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCB;
            IResultReceiver iResultReceiver = this.mPendingRunnerFinishCb;
            this.mFinishTransaction.merge(this.mPendingFinishTransaction);
            cleanUp();
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
            if (iResultReceiver != null) {
                try {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 4783697728749450411L, 1, Long.valueOf(this.mInstanceId));
                    }
                    iResultReceiver.send(0, (Bundle) null);
                } catch (RemoteException e) {
                    Slog.e("RecentsTransitionHandler", "Failed to report transition finished", e);
                }
            }
        }

        public final boolean sendCancel(int[] iArr, TaskSnapshot[] taskSnapshotArr) {
            String str = taskSnapshotArr != null ? "with snapshots" : "";
            try {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -9022140943350351976L, 1, Long.valueOf(this.mInstanceId), str);
                }
                ((IRecentsAnimationRunner$Stub$Proxy) this.mListener).onAnimationCanceled(iArr, taskSnapshotArr);
                return true;
            } catch (RemoteException e) {
                Slog.e("RecentsTransitionHandler", "Error canceling recents animation", e);
                return false;
            }
        }

        public final void setCornerRadiusForFreeformTasks(Context context, SurfaceControl.Transaction transaction, List list) {
            if (DesktopModeFlags.ENABLE_DESKTOP_RECENTS_TRANSITIONS_CORNERS_BUGFIX.isTrue()) {
                for (int i = 0; i < list.size(); i++) {
                    TaskState taskState = (TaskState) list.get(i);
                    ActivityManager.RunningTaskInfo runningTaskInfo = taskState.mTaskInfo;
                    if (runningTaskInfo != null && runningTaskInfo.isFreeform()) {
                        Context displayContext = RecentsTransitionHandler.this.mDisplayController.getDisplayContext(taskState.mTaskInfo.displayId);
                        if (displayContext == null) {
                            displayContext = context;
                        }
                        transaction.setCornerRadius(taskState.mTaskSurface, displayContext.getResources().getDimensionPixelSize(R.dimen.desktop_windowing_freeform_rounded_corner_radius));
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskState {
        public final SurfaceControl mLeash;
        public final ActivityManager.RunningTaskInfo mTaskInfo;
        public final SurfaceControl mTaskSurface;
        public final WindowContainerToken mToken;

        public TaskState(TransitionInfo.Change change, SurfaceControl surfaceControl) {
            this.mToken = change.getContainer();
            this.mTaskInfo = change.getTaskInfo();
            this.mTaskSurface = change.getLeash();
            change.getFlags();
            this.mLeash = surfaceControl;
        }

        public static int indexOf(ArrayList arrayList, TransitionInfo.Change change) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((TaskState) arrayList.get(size)).mToken.equals(change.getContainer())) {
                    return size;
                }
            }
            return -1;
        }

        public final String toString() {
            return "" + this.mToken + " : " + this.mLeash;
        }
    }

    public RecentsController findController(IBinder iBinder) {
        for (int size = this.mControllers.size() - 1; size >= 0; size--) {
            RecentsController recentsController = (RecentsController) this.mControllers.get(size);
            if (recentsController.mTransition == iBinder) {
                return recentsController;
            }
        }
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        if (this.mControllers.isEmpty()) {
            return null;
        }
        RecentsController recentsController = (RecentsController) CascadingMenuPopup$$ExternalSyntheticOutline0.m(this.mControllers, 1);
        recentsController.getClass();
        if (transitionRequestInfo.getType() == 6 && transitionRequestInfo.getDisplayChange() != null) {
            TransitionRequestInfo.DisplayChange displayChange = transitionRequestInfo.getDisplayChange();
            if (displayChange.getStartRotation() != displayChange.getEndRotation()) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 2330586253165148821L, 1, Long.valueOf(recentsController.mInstanceId));
                }
                recentsController.mPendingPauseSnapshotsForCancel = recentsController.getSnapshotsForPausingTasks();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        boolean z;
        TransitionInfo transitionInfo2;
        ArrayList arrayList;
        IntArray intArray;
        ArrayList arrayList2;
        IntArray intArray2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        boolean z2;
        ArrayList arrayList5;
        int i;
        int i2;
        String str2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        IntArray intArray3;
        String str3;
        IntArray intArray4;
        int i4;
        boolean z6;
        RecentsController recentsControllerFindController = findController(iBinder2);
        boolean z7 = false;
        if (recentsControllerFindController == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -9101066424534024548L, 0, null);
                return;
            }
            return;
        }
        if (recentsControllerFindController.mFinishCB == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7300394669171000003L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
                return;
            }
            return;
        }
        if (transitionInfo.getType() == 1022) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -2607787384636883557L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
            }
            recentsControllerFindController.consumeMerge(transitionInfo, transaction, transaction2, transitionFinishCallback);
            return;
        }
        if (recentsControllerFindController.mPendingFinishTransition != null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7410163675184838309L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
            }
            recentsControllerFindController.onFinishInner(null);
            return;
        }
        if (transitionInfo.getType() == 12) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -4265385298039391224L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
            }
            recentsControllerFindController.cancel("transit_sleep", false);
            return;
        }
        if (transitionInfo.getType() == 1003 || transitionInfo.getType() == 1016) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 48838142551928897L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
            }
            recentsControllerFindController.cancel("transit_remove_pip", recentsControllerFindController.mWillFinishToHome);
            return;
        }
        if (recentsControllerFindController.mKeyguardLocked || (transitionInfo.getFlags() & 47360) != 0) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1951248095232933372L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
            }
            recentsControllerFindController.cancel("keyguard_locked", false);
            return;
        }
        recentsControllerFindController.mMergingInfo = transitionInfo;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1317693307849553962L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
        }
        recentsControllerFindController.mOpeningSeparateHome = false;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        IntArray intArray5 = null;
        TransitionInfo.Change change = null;
        ArrayList arrayList6 = null;
        ArrayList arrayList7 = null;
        TransitionInfo.Change change2 = null;
        int i5 = 0;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        while (i5 < transitionInfo.getChanges().size()) {
            TransitionInfo.Change change3 = (TransitionInfo.Change) transitionInfo.getChanges().get(i5);
            boolean z11 = z7;
            ActivityManager.RunningTaskInfo taskInfo = change3.getTaskInfo();
            int i6 = i5;
            if (taskInfo == null || !RecentsTransitionHandler.this.mBubbleController.isPresent()) {
                z3 = z8;
            } else {
                z3 = z8;
                Bubble bubbleInStackWithTaskId = ((BubbleController) RecentsTransitionHandler.this.mBubbleController.get()).mBubbleData.getBubbleInStackWithTaskId(taskInfo.taskId);
                if (bubbleInStackWithTaskId != null && bubbleInStackWithTaskId.mPreparingTransition == null) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z11 ? 1 : 0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 927892350139314326L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
                    }
                    recentsControllerFindController.cancel(FixedIntInsets$$ExternalSyntheticOutline0.m(new StringBuilder("task #"), taskInfo.taskId, " is bubble"), z11);
                    return;
                }
            }
            if (taskInfo != null && taskInfo.configuration.windowConfiguration.isAlwaysOnTop()) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -3739727716987552573L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
                }
                recentsControllerFindController.cancel(FixedIntInsets$$ExternalSyntheticOutline0.m(new StringBuilder("task #"), taskInfo.taskId, " is always_on_top"), false);
                return;
            }
            if (TransitionUtil.isClosingType(change3.getMode()) && taskInfo != null && taskInfo.lastParentTaskIdBeforePip > 0) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -529529729914227681L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
                }
                recentsControllerFindController.cancel(FixedIntInsets$$ExternalSyntheticOutline0.m(new StringBuilder("task #"), taskInfo.taskId, " is removed with its original parent"), false);
                return;
            }
            boolean z12 = taskInfo != null && TransitionInfo.isIndependent(change3, transitionInfo);
            WindowContainerToken windowContainerToken = recentsControllerFindController.mRecentsTask;
            boolean z13 = windowContainerToken != null && windowContainerToken.equals(change3.getContainer());
            z10 = z10 || z12;
            ActivityManager.RunningTaskInfo taskInfo2 = change3.getTaskInfo();
            if (taskInfo2 == null) {
                z4 = z12;
                i3 = 0;
            } else {
                z4 = z12;
                boolean z14 = sparseBooleanArray.get(taskInfo2.taskId);
                if (taskInfo2.hasParentTask()) {
                    z5 = z14;
                    sparseBooleanArray.put(taskInfo2.parentTaskId, true);
                } else {
                    z5 = z14;
                }
                i3 = !z5;
            }
            SparseBooleanArray sparseBooleanArray2 = sparseBooleanArray;
            if (TransitionUtil.isOpeningType(change3.getMode()) || TransitionUtil.isOrderOnly(change3)) {
                String str4 = TransitionUtil.isOpeningType(change3.getMode()) ? "Opening" : "Changing";
                if (z13) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7407137588573649129L, 1, Long.valueOf(recentsControllerFindController.mInstanceId), str4);
                    }
                    intArray3 = intArray5;
                    change = change3;
                } else if (z4 || i3 != 0) {
                    if (i3 != 0 && taskInfo.topActivityType == 2) {
                        recentsControllerFindController.mOpeningSeparateHome = true;
                    }
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        intArray3 = new IntArray();
                    } else {
                        intArray3 = intArray5;
                    }
                    arrayList7.add(change3);
                    if (((RootTaskDesksOrganizer) RecentsTransitionHandler.this.mDesksOrganizer).isDeskChange(change3)) {
                        str3 = "desk";
                        change2 = change3;
                    } else {
                        str3 = "task";
                    }
                    intArray3.add(i3);
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -5334961600827933833L, 1, Long.valueOf(recentsControllerFindController.mInstanceId), str4, str3);
                    }
                } else {
                    intArray3 = intArray5;
                }
                intArray4 = intArray3;
            } else {
                if (!TransitionUtil.isClosingType(change3.getMode())) {
                    if (change3.getMode() == 6) {
                        if (change3.hasFlags(32) && transitionInfo.getType() == 6) {
                            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                z6 = true;
                                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -1454836927754913172L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
                            } else {
                                z6 = true;
                            }
                            recentsControllerFindController.cancel("display change", z6);
                            return;
                        }
                        if (TransitionUtil.isOrderOnly(change3) || i3 == 0) {
                            if (i3 != 0 && taskInfo.topActivityType == 2 && !z13) {
                                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                    i4 = 1;
                                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -1253862258153146253L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
                                } else {
                                    i4 = 1;
                                }
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                    intArray4 = new IntArray();
                                } else {
                                    intArray4 = intArray5;
                                }
                                arrayList7.add(change3);
                                intArray4.add(i4);
                            }
                        } else if ((change3.getFlags() & 1048576) == 0 || taskInfo == null || taskInfo.getWindowingMode() != 1) {
                            z8 = true;
                            intArray4 = intArray5;
                        } else {
                            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 5956503499756024403L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
                            }
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                                intArray4 = new IntArray();
                            } else {
                                intArray4 = intArray5;
                            }
                            arrayList7.add(change3);
                            intArray4.add(1);
                            z8 = true;
                        }
                    }
                    i5 = i6 + 1;
                    intArray5 = intArray4;
                    sparseBooleanArray = sparseBooleanArray2;
                    z7 = false;
                } else if (z13) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7212551814276333433L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
                    }
                    z9 = true;
                } else if (z4 || i3 != 0) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7785797949164173924L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
                    }
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(change3);
                }
                intArray4 = intArray5;
            }
            z8 = z3;
            i5 = i6 + 1;
            intArray5 = intArray4;
            sparseBooleanArray = sparseBooleanArray2;
            z7 = false;
        }
        int i7 = 3;
        if (z8 && z9) {
            Pair snapshotsForPausingTasks = recentsControllerFindController.mPendingPauseSnapshotsForCancel;
            if (snapshotsForPausingTasks == null) {
                snapshotsForPausingTasks = recentsControllerFindController.getSnapshotsForPausingTasks();
            }
            recentsControllerFindController.sendCancel((int[]) snapshotsForPausingTasks.first, (TaskSnapshot[]) snapshotsForPausingTasks.second);
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(i7);
            recentsTransitionHandler$$ExternalSyntheticLambda0.f$0 = recentsControllerFindController;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).executeDelayed(recentsTransitionHandler$$ExternalSyntheticLambda0, 0L);
            return;
        }
        String str5 = "RecentsTransitionHandler";
        if (change != null) {
            if (recentsControllerFindController.mState == 0) {
                Slog.e("RecentsTransitionHandler", "Returning to recents while recents is already idle.");
            }
            if (arrayList6 == null || arrayList6.size() == 0) {
                Slog.e("RecentsTransitionHandler", "Returning to recents without closing any opening tasks.");
            }
            transaction.show(change.getLeash());
            transaction.setAlpha(change.getLeash(), 1.0f);
            recentsControllerFindController.mState = 0;
        }
        String str6 = "leaf ";
        if (arrayList6 != null) {
            int i8 = 0;
            z = false;
            while (i8 < arrayList6.size()) {
                TransitionInfo.Change change4 = (TransitionInfo.Change) arrayList6.get(i8);
                int iIndexOf = TaskState.indexOf(recentsControllerFindController.mPausingTasks, change4);
                if (iIndexOf >= 0) {
                    recentsControllerFindController.mClosingTasks.add((TaskState) recentsControllerFindController.mPausingTasks.remove(iIndexOf));
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        i2 = i8;
                        str2 = str5;
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8004858446668286751L, 1, Long.valueOf(change4.getTaskInfo().taskId));
                    } else {
                        i2 = i8;
                        str2 = str5;
                    }
                    str5 = str2;
                } else {
                    i2 = i8;
                    String str7 = str5;
                    int iIndexOf2 = TaskState.indexOf(recentsControllerFindController.mOpeningTasks, change4);
                    if (iIndexOf2 < 0) {
                        str5 = str7;
                        Slog.w(str5, "Closing a task that wasn't opening, this may be split or something unexpected: " + change4.getTaskInfo().taskId);
                        i8 = i2 + 1;
                    } else {
                        str5 = str7;
                        TaskState taskState = (TaskState) recentsControllerFindController.mOpeningTasks.remove(iIndexOf2);
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1357141655006297500L, 4, taskState.mLeash != null ? "leaf " : "", Long.valueOf(taskState.mTaskInfo.taskId));
                        }
                        recentsControllerFindController.mPausingTasks.add(taskState);
                    }
                }
                z = true;
                i8 = i2 + 1;
            }
        } else {
            z = false;
        }
        if (arrayList7 == null || arrayList7.size() <= 0) {
            transitionInfo2 = transitionInfo;
            arrayList = null;
        } else {
            int size = recentsControllerFindController.mInfo.getChanges().size() * 3;
            int i9 = 0;
            while (true) {
                intArray = intArray5;
                if (i9 >= intArray5.size()) {
                    arrayList2 = null;
                    break;
                } else if (intArray.get(i9) > 0) {
                    arrayList2 = new ArrayList();
                    break;
                } else {
                    i9++;
                    intArray5 = intArray;
                }
            }
            WindowContainerToken windowContainerToken2 = recentsControllerFindController.mPausingDesk;
            if (windowContainerToken2 == null || change2 == null || !windowContainerToken2.equals(change2.getContainer())) {
                change2 = null;
            }
            int i10 = 0;
            boolean z15 = true;
            while (i10 < arrayList7.size()) {
                TransitionInfo.Change change5 = (TransitionInfo.Change) arrayList7.get(i10);
                boolean z16 = intArray.get(i10) == 1;
                int iIndexOf3 = TaskState.indexOf(recentsControllerFindController.mClosingTasks, change5);
                int i11 = i10;
                if (iIndexOf3 >= 0) {
                    recentsControllerFindController.mClosingTasks.remove(iIndexOf3);
                }
                int iIndexOf4 = TaskState.indexOf(recentsControllerFindController.mPausingTasks, change5);
                if (iIndexOf4 >= 0) {
                    if (z16) {
                        z2 = z16;
                        arrayList2.add(TransitionUtil.newTarget(change5, size, ((TaskState) recentsControllerFindController.mPausingTasks.get(iIndexOf4)).mLeash, false));
                        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                            transaction.setPosition(change5.getLeash(), 0.0f, 0.0f);
                        }
                    } else {
                        z2 = z16;
                    }
                    TaskState taskState2 = (TaskState) recentsControllerFindController.mPausingTasks.remove(iIndexOf4);
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        arrayList5 = arrayList2;
                        i = size;
                        intArray2 = intArray;
                        arrayList3 = arrayList7;
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 251565571246734032L, 4, z2 ? str6 : "non-leaf ", Long.valueOf(taskState2.mTaskInfo.taskId));
                    } else {
                        arrayList5 = arrayList2;
                        i = size;
                        intArray2 = intArray;
                        arrayList3 = arrayList7;
                    }
                    recentsControllerFindController.mOpeningTasks.add(taskState2);
                    transaction.show(change5.getLeash());
                    transaction.setAlpha(change5.getLeash(), 1.0f);
                    size = i;
                    arrayList4 = arrayList5;
                    str = str6;
                } else {
                    ArrayList arrayList8 = arrayList2;
                    int i12 = size;
                    intArray2 = intArray;
                    arrayList3 = arrayList7;
                    if (z16) {
                        size = i12;
                        RemoteAnimationTarget remoteAnimationTargetNewTarget = TransitionUtil.newTarget(change5, size, false, transitionInfo, transaction, recentsControllerFindController.mLeashMap);
                        arrayList8.add(remoteAnimationTargetNewTarget);
                        TransitionInfo transitionInfo3 = recentsControllerFindController.mInfo;
                        TransitionInfo.Root root = transitionInfo3.getRoot(TransitionUtil.rootIndexFor(change5, transitionInfo3));
                        boolean z17 = iIndexOf3 >= 0;
                        transaction.reparent(remoteAnimationTargetNewTarget.leash, root.getLeash());
                        boolean z18 = z17;
                        str = str6;
                        transaction.setPosition(remoteAnimationTargetNewTarget.leash, change5.getStartAbsBounds().left - root.getOffset().x, change5.getStartAbsBounds().top - root.getOffset().y);
                        transaction.setLayer(remoteAnimationTargetNewTarget.leash, size);
                        if (z18) {
                            transaction.show(remoteAnimationTargetNewTarget.leash);
                            transaction.setAlpha(remoteAnimationTargetNewTarget.leash, 1.0f);
                            transaction.setAlpha(change5.getLeash(), 1.0f);
                        } else {
                            transaction.hide(remoteAnimationTargetNewTarget.leash);
                        }
                        recentsControllerFindController.mOpeningTasks.add(new TaskState(change5, remoteAnimationTargetNewTarget.leash));
                        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                            arrayList4 = arrayList8;
                            boolean z19 = change2 != null && change5.getTaskInfo().parentTaskId == change2.getTaskInfo().taskId;
                            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 8180342295395055539L, 61, Long.valueOf(remoteAnimationTargetNewTarget.taskId), Boolean.valueOf(z18), Boolean.valueOf(z19));
                            }
                            if (!z19) {
                            }
                        } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            arrayList4 = arrayList8;
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -3925432882013980076L, 13, Long.valueOf(remoteAnimationTargetNewTarget.taskId), Boolean.valueOf(z18));
                        } else {
                            arrayList4 = arrayList8;
                        }
                    } else {
                        size = i12;
                        arrayList4 = arrayList8;
                        str = str6;
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 381285223370931163L, 1, Long.valueOf(change5.getTaskInfo().taskId));
                        }
                        transaction.setLayer(change5.getLeash(), size);
                        transaction.show(change5.getLeash());
                        recentsControllerFindController.mOpeningTasks.add(new TaskState(change5, null));
                    }
                    z15 = false;
                }
                i10 = i11 + 1;
                arrayList2 = arrayList4;
                str6 = str;
                arrayList7 = arrayList3;
                intArray = intArray2;
            }
            transitionInfo2 = transitionInfo;
            ArrayList arrayList9 = arrayList2;
            if (!z15) {
                recentsControllerFindController.mState = 1;
            }
            arrayList = arrayList9;
            z = true;
        }
        if (recentsControllerFindController.mPausingTasks.isEmpty() && ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -1544826506645848243L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
        }
        if (!z10) {
            Slog.d(str5, "Got an activity only transition during recents, so apply directly");
            for (int i13 = 0; i13 < transitionInfo2.getChanges().size(); i13++) {
                TransitionInfo.Change change6 = (TransitionInfo.Change) transitionInfo2.getChanges().get(i13);
                if (TransitionUtil.isOpeningType(change6.getMode())) {
                    transaction.show(change6.getLeash());
                    transaction.setAlpha(change6.getLeash(), 1.0f);
                } else if (TransitionUtil.isClosingType(change6.getMode())) {
                    transaction.hide(change6.getLeash());
                }
            }
        } else if (!z) {
            Slog.w(str5, "Don't know how to merge this transition, foundRecentsClosing=" + z9 + " recentsTaskId=" + recentsControllerFindController.mRecentsTaskId);
            if (z9 || recentsControllerFindController.mRecentsTaskId < 0) {
                recentsControllerFindController.mWillFinishToHome = false;
                recentsControllerFindController.cancel("didn't merge", false);
                return;
            }
            return;
        }
        recentsControllerFindController.consumeMerge(transitionInfo2, transaction, transaction2, transitionFinishCallback);
        boolean zIsTrue = DesktopModeFlags.ENABLE_DESKTOP_RECENTS_TRANSITIONS_CORNERS_BUGFIX.isTrue();
        if (arrayList != null) {
            try {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 833931798120511255L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
                }
                RemoteAnimationTarget[] remoteAnimationTargetArr = (RemoteAnimationTarget[]) arrayList.toArray(new RemoteAnimationTarget[0]);
                IRecentsAnimationRunner iRecentsAnimationRunner = recentsControllerFindController.mListener;
                if (!zIsTrue) {
                    transitionInfo2 = null;
                }
                IRecentsAnimationRunner$Stub$Proxy iRecentsAnimationRunner$Stub$Proxy = (IRecentsAnimationRunner$Stub$Proxy) iRecentsAnimationRunner;
                Parcel parcelObtain = Parcel.obtain(iRecentsAnimationRunner$Stub$Proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.wm.shell.recents.IRecentsAnimationRunner");
                    parcelObtain.writeTypedArray(remoteAnimationTargetArr, 0);
                    parcelObtain.writeTypedObject(transitionInfo2, 0);
                    iRecentsAnimationRunner$Stub$Proxy.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            } catch (RemoteException e) {
                Slog.e(str5, "Error sending appeared tasks to recents animation", e);
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        for (int size = this.mControllers.size() - 1; size >= 0; size--) {
            ((RecentsController) this.mControllers.get(size)).cancel("onTransitionConsumed", false);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        RecentsController recentsControllerFindController = findController(SYNTHETIC_TRANSITION);
        if (recentsControllerFindController != null) {
            recentsControllerFindController.cancel("incoming_transition", false);
        }
    }

    public void setFinishTransactionSupplier(Supplier supplier) {
        this.mFinishTransactionSupplier = supplier;
    }

    /* JADX WARN: Type inference failed for: r5v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ?? r5;
        int i;
        Transitions.TransitionHandler handlerForTakeover;
        SplitBounds splitBounds;
        SplitBounds splitBounds2;
        RecentsController recentsController;
        int i2;
        int i3;
        boolean z;
        int i4;
        ArrayList arrayList;
        ArrayList arrayList2;
        TransitionInfo transitionInfo2 = transitionInfo;
        SurfaceControl.Transaction transaction3 = transaction;
        RecentsController recentsControllerFindController = findController(iBinder);
        boolean z2 = false;
        if (recentsControllerFindController == null) {
            if (!ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                return false;
            }
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 9121280089055901232L, 0, null);
            return false;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1280866729087811123L, 1, Long.valueOf(recentsControllerFindController.mInstanceId));
        }
        if (recentsControllerFindController.mListener == null || recentsControllerFindController.mTransition == null) {
            StringBuilder sb = new StringBuilder("Missing listener or transition, hasListener=");
            sb.append(recentsControllerFindController.mListener != null);
            sb.append(" hasTransition=");
            sb.append(recentsControllerFindController.mTransition != null);
            Slog.e("RecentsTransitionHandler", sb.toString());
            StringBuilder sb2 = new StringBuilder("No listener (");
            sb2.append(recentsControllerFindController.mListener == null);
            sb2.append(") or no transition (");
            r5 = 0;
            recentsControllerFindController.cancel(AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb2, recentsControllerFindController.mTransition == null, ")"), false);
            z2 = false;
        } else {
            int i5 = 0;
            boolean z3 = false;
            while (true) {
                i = 2;
                if (i5 >= transitionInfo2.getChanges().size()) {
                    break;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo2.getChanges().get(i5);
                if (!TransitionUtil.isWallpaper(change)) {
                    if (TransitionUtil.isClosingType(change.getMode())) {
                        z3 = true;
                    } else {
                        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                        if (taskInfo != null && taskInfo.topActivityType == 3) {
                            recentsControllerFindController.mRecentsTask = taskInfo.token;
                            recentsControllerFindController.mRecentsTaskId = taskInfo.taskId;
                        } else if (taskInfo != null && taskInfo.topActivityType == 2) {
                            recentsControllerFindController.mRecentsTask = taskInfo.token;
                            recentsControllerFindController.mRecentsTaskId = taskInfo.taskId;
                        }
                    }
                }
                i5++;
                z3 = z3;
            }
            if (recentsControllerFindController.mRecentsTask != null || z3) {
                recentsControllerFindController.mInfo = transitionInfo2;
                recentsControllerFindController.mFinishCB = transitionFinishCallback;
                recentsControllerFindController.mFinishTransaction = transaction2;
                recentsControllerFindController.mPausingTasks = new ArrayList();
                recentsControllerFindController.mPausingDesk = null;
                recentsControllerFindController.mClosingTasks = new ArrayList();
                recentsControllerFindController.mOpeningTasks = new ArrayList();
                recentsControllerFindController.mLeashMap = new ArrayMap();
                recentsControllerFindController.mKeyguardLocked = (transitionInfo2.getFlags() & 64) != 0;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                int size = transitionInfo2.getChanges().size();
                int size2 = transitionInfo2.getChanges().size() * 2;
                int size3 = transitionInfo2.getChanges().size() * 3;
                if (RecentsTransitionHandler.this.mBackgroundColor != null) {
                    Stream stream = transitionInfo2.getChanges().stream();
                    RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12();
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12.f$0 = transitionInfo2;
                    VarHandle.storeStoreFence();
                    IntStream intStreamDistinct = stream.mapToInt(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12).distinct();
                    RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda13 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda13 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda13();
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda13.f$0 = transitionInfo2;
                    VarHandle.storeStoreFence();
                    Stream streamMapToObj = intStreamDistinct.mapToObj(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda13);
                    RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda14 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda14 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda14();
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda14.f$0 = recentsControllerFindController;
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda14.f$1 = transaction3;
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda14.f$2 = size2;
                    VarHandle.storeStoreFence();
                    streamMapToObj.forEach(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda14);
                }
                int i6 = 0;
                int i7 = -1;
                while (true) {
                    boolean z4 = z2;
                    if (i6 >= transitionInfo2.getChanges().size()) {
                        break;
                    }
                    TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo2.getChanges().get(i6);
                    ActivityManager.RunningTaskInfo taskInfo2 = change2.getTaskInfo();
                    if (TransitionUtil.isWallpaper(change2)) {
                        i2 = size2;
                        i3 = i6;
                        RemoteAnimationTarget remoteAnimationTargetNewTarget = TransitionUtil.newTarget(change2, size - i6, false, transitionInfo2, transaction3, recentsControllerFindController.mLeashMap);
                        arrayList4.add(remoteAnimationTargetNewTarget);
                        transaction3.setAlpha(remoteAnimationTargetNewTarget.leash, 1.0f);
                        transitionInfo2 = transitionInfo;
                        i4 = i7;
                        arrayList = arrayList3;
                    } else {
                        i2 = size2;
                        i3 = i6;
                        int i8 = i7;
                        ActivityManager.RunningTaskInfo taskInfo3 = change2.getTaskInfo();
                        if (taskInfo3 == null) {
                            z = z4 ? 1 : 0;
                        } else {
                            boolean z5 = sparseBooleanArray.get(taskInfo3.taskId);
                            if (taskInfo3.hasParentTask()) {
                                sparseBooleanArray.put(taskInfo3.parentTaskId, true);
                            }
                            z = !z5;
                        }
                        if (z) {
                            transitionInfo2 = transitionInfo;
                            RemoteAnimationTarget remoteAnimationTargetNewTarget2 = TransitionUtil.newTarget(change2, size - i3, false, transitionInfo2, transaction3, recentsControllerFindController.mLeashMap);
                            arrayList3.add(remoteAnimationTargetNewTarget2);
                            if (TransitionUtil.isClosingType(change2.getMode())) {
                                recentsControllerFindController.mPausingTasks.add(new TaskState(change2, remoteAnimationTargetNewTarget2.leash));
                                i7 = change2.getTaskInfo().taskId;
                                if (taskInfo2.topActivityType == i) {
                                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                        arrayList2 = arrayList3;
                                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 5813780011434128264L, 1, Long.valueOf(taskInfo2.taskId));
                                    } else {
                                        arrayList2 = arrayList3;
                                    }
                                    recentsControllerFindController.mPausingSeparateHome = true;
                                } else {
                                    arrayList2 = arrayList3;
                                    int i9 = size3 - i3;
                                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 3698060777107697665L, 5, Long.valueOf(taskInfo2.taskId), Long.valueOf(i9));
                                    }
                                    transaction3.setLayer(remoteAnimationTargetNewTarget2.leash, i9);
                                }
                                PictureInPictureParams pictureInPictureParams = taskInfo2.pictureInPictureParams;
                                if (pictureInPictureParams != null && pictureInPictureParams.isAutoEnterEnabled()) {
                                    recentsControllerFindController.mPipTask = taskInfo2.token;
                                }
                            } else {
                                arrayList2 = arrayList3;
                                if (taskInfo2 != null && taskInfo2.topActivityType == 3) {
                                    int i10 = i2 - i3;
                                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -4244189887162074998L, 1, Long.valueOf(i10));
                                    }
                                    transaction3.setLayer(remoteAnimationTargetNewTarget2.leash, i10);
                                } else if (taskInfo2 == null || taskInfo2.topActivityType != 2) {
                                    if (TransitionUtil.isOpeningType(change2.getMode())) {
                                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 5439651840349387650L, 1, Long.valueOf(taskInfo2.taskId));
                                        }
                                        recentsControllerFindController.mOpeningTasks.add(new TaskState(change2, remoteAnimationTargetNewTarget2.leash));
                                    }
                                } else if (DesktopExperienceFlags.ENABLE_DESKTOP_SPLITSCREEN_TRANSITION_BUGFIX.isTrue()) {
                                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -6940622622163453069L, 1, Long.valueOf(taskInfo2.taskId));
                                    }
                                    transaction3.setAlpha(remoteAnimationTargetNewTarget2.leash, 0.0f);
                                } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7244179815734298458L, 1, Long.valueOf(taskInfo2.taskId));
                                }
                                i7 = i8;
                            }
                            arrayList = arrayList2;
                            i6 = i3 + 1;
                            transaction3 = transaction;
                            arrayList3 = arrayList;
                            size2 = i2;
                            z2 = false;
                            i = 2;
                        } else {
                            transitionInfo2 = transitionInfo;
                            i4 = i8;
                            ArrayList arrayList5 = arrayList3;
                            if (taskInfo2 != null && TransitionInfo.isIndependent(change2, transitionInfo2)) {
                                if (TransitionUtil.isClosingType(change2.getMode())) {
                                    int i11 = size3 - i3;
                                    transaction3.setLayer(change2.getLeash(), i11);
                                    recentsControllerFindController.mPausingTasks.add(new TaskState(change2, null));
                                    if (((RootTaskDesksOrganizer) RecentsTransitionHandler.this.mDesksOrganizer).isDeskChange(change2)) {
                                        recentsControllerFindController.mPausingDesk = change2.getContainer();
                                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7162092053604714318L, 5, Long.valueOf(taskInfo2.taskId), Long.valueOf(i11));
                                        }
                                    } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -3712724663189422270L, 5, Long.valueOf(taskInfo2.taskId), Long.valueOf(i11));
                                    }
                                } else if (TransitionUtil.isOpeningType(change2.getMode())) {
                                    int i12 = size - i3;
                                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -1232595227583365651L, 5, Long.valueOf(taskInfo2.taskId), Long.valueOf(i12));
                                    }
                                    transaction3.setLayer(change2.getLeash(), i12);
                                    recentsControllerFindController.mOpeningTasks.add(new TaskState(change2, null));
                                } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -5178238118308399519L, 1, Long.valueOf(taskInfo2.taskId));
                                }
                                arrayList = arrayList5;
                            } else if (TransitionUtil.isDividerBar(change2)) {
                                RemoteAnimationTarget remoteAnimationTargetNewTarget3 = TransitionUtil.newTarget(change2, size - i3, false, transitionInfo2, transaction3, recentsControllerFindController.mLeashMap);
                                arrayList = arrayList5;
                                arrayList.add(remoteAnimationTargetNewTarget3);
                            } else {
                                arrayList = arrayList5;
                                if ((TransitionUtil.isNonApp(change2) && change2.hasFlags(33554432)) ? true : z4 ? 1 : 0) {
                                    arrayList.add(TransitionUtil.newTarget(change2, size - i3, change2.getLeash(), z4));
                                } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z4 ? 1 : 0]) {
                                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8477821708665405557L, 1, Long.valueOf(taskInfo2 != null ? taskInfo2.taskId : -1L));
                                }
                            }
                        }
                    }
                    i7 = i4;
                    i6 = i3 + 1;
                    transaction3 = transaction;
                    arrayList3 = arrayList;
                    size2 = i2;
                    z2 = false;
                    i = 2;
                }
                int i13 = i7;
                ArrayList arrayList6 = arrayList3;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -9075571057287285555L, 1, Long.valueOf(transaction.getId()));
                }
                transaction.apply();
                Transitions transitions = RecentsTransitionHandler.this.mTransitions;
                IBinder iBinder2 = recentsControllerFindController.mTransition;
                ArrayList arrayList7 = transitions.mHandlers;
                int size4 = arrayList7.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        handlerForTakeover = null;
                        break;
                    }
                    Object obj = arrayList7.get(i14);
                    i14++;
                    handlerForTakeover = ((Transitions.TransitionHandler) obj).getHandlerForTakeover(iBinder2, transitionInfo2);
                    if (handlerForTakeover != null) {
                        break;
                    }
                }
                recentsControllerFindController.mTakeoverHandler = handlerForTakeover;
                Bundle bundle = new Bundle(2);
                RecentTasksController recentTasksController = RecentsTransitionHandler.this.mRecentTasksController;
                if (i13 == -1) {
                    recentTasksController.getClass();
                    splitBounds2 = null;
                } else {
                    SplitBounds splitBounds3 = (SplitBounds) recentTasksController.mTaskSplitBoundsMap.get(Integer.valueOf(i13));
                    if (splitBounds3 == null) {
                        splitBounds = splitBounds3;
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1069799039355308561L, 1, Long.valueOf(i13));
                        }
                    } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                        splitBounds = splitBounds3;
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2099540702148572685L, 21, Long.valueOf(i13), Long.valueOf(splitBounds3.leftTopTaskId), Long.valueOf(splitBounds3.rightBottomTaskId));
                    } else {
                        splitBounds = splitBounds3;
                    }
                    splitBounds2 = splitBounds;
                }
                bundle.putParcelable("key_SplitBounds", splitBounds2);
                bundle.putBoolean("extra_shell_can_hand_off_animation", recentsControllerFindController.mTakeoverHandler != null);
                try {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 4637593205120250810L, 5, Long.valueOf(recentsControllerFindController.mInstanceId), Long.valueOf(arrayList6.size()));
                    }
                    IRecentsAnimationRunner iRecentsAnimationRunner = recentsControllerFindController.mListener;
                    RemoteAnimationTarget[] remoteAnimationTargetArr = (RemoteAnimationTarget[]) arrayList6.toArray(new RemoteAnimationTarget[arrayList6.size()]);
                    recentsController = recentsControllerFindController;
                    try {
                        ((IRecentsAnimationRunner$Stub$Proxy) iRecentsAnimationRunner).onAnimationStart(recentsController, remoteAnimationTargetArr, (RemoteAnimationTarget[]) arrayList4.toArray(new RemoteAnimationTarget[arrayList4.size()]), new Rect(), bundle, transitionInfo);
                        for (int i15 = 0; i15 < RecentsTransitionHandler.this.mStateListeners.size(); i15++) {
                            ((RecentsTransitionStateListener) RecentsTransitionHandler.this.mStateListeners.get(i15)).onTransitionStateChanged(3);
                        }
                    } catch (RemoteException e) {
                        e = e;
                        Slog.e("RecentsTransitionHandler", "Error starting recents animation", e);
                        recentsController.cancel("onAnimationStart() failed", false);
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    recentsController = recentsControllerFindController;
                }
                r5 = 0;
                z2 = true;
            } else {
                Slog.e("RecentsTransitionHandler", "Tried to start recents while it is already running.");
                recentsControllerFindController.cancel("No recents task and no pausing tasks", false);
                r5 = 0;
            }
        }
        if (z2) {
            Transitions.setRunningRemoteTransitionDelegate(iBinder);
            return true;
        }
        if (!ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[r5]) {
            return r5;
        }
        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8594519572043583178L, r5, null);
        return r5;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0233 A[LOOP:3: B:56:0x0187->B:86:0x0233, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.IBinder startRecentsTransition(android.app.PendingIntent r20, android.content.Intent r21, android.os.Bundle r22, android.window.WindowContainerTransaction r23, android.app.IApplicationThread r24, com.android.wm.shell.recents.IRecentsAnimationRunner r25) {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.recents.RecentsTransitionHandler.startRecentsTransition(android.app.PendingIntent, android.content.Intent, android.os.Bundle, android.window.WindowContainerTransaction, android.app.IApplicationThread, com.android.wm.shell.recents.IRecentsAnimationRunner):android.os.IBinder");
    }
}
