package com.android.wm.shell.transition;

import android.R;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.ComponentName;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.Settings;
import android.tracing.TracingUtils;
import android.tracing.transition.TransitionDataSource;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.window.ITransitionPlayer;
import android.window.RemoteTransition;
import android.window.StartingWindowRemovalInfo;
import android.window.TransitionFilter;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.display.data.repository.FocusedDisplayRepositoryImpl$focusTransitionData$1$listener$1;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.IFocusTransitionListener$Stub$Proxy;
import com.android.wm.shell.shared.IHomeTransitionListener$Stub$Proxy;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.tracing.PerfettoTransitionTracer;
import com.android.wm.shell.transition.tracing.PerfettoTransitionTracer$$ExternalSyntheticLambda0;
import com.android.wm.shell.transition.tracing.PerfettoTransitionTracer$$ExternalSyntheticLambda4;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Transitions implements RemoteCallable, ShellCommandHandler.ShellCommandActionHandler {
    public static final boolean DEBUG_FINISH_TRANSITION;
    public static final boolean DEBUG_START_TRANSITION;
    public static final boolean SHELL_TRANSITIONS_ROTATION;
    public ShellExecutor mAnimExecutor;
    public Context mContext;
    public DisplayController mDisplayController;
    public FocusTransitionObserver mFocusTransitionObserver;
    public ArrayList mHandlers;
    public HomeTransitionObserver mHomeTransitionObserver;
    public ShellTransitionImpl mImpl;
    public ArrayMap mKnownTransitions;
    public ShellExecutor mMainExecutor;
    public ArrayList mObservers;
    public ShellTaskOrganizer mOrganizer;
    public ArrayList mPendingTransitions;
    public TransitionPlayerImpl mPlayerImpl;
    public ArrayList mReadyDuringSync;
    public RemoteTransitionHandler mRemoteTransitionHandler;
    public ArrayList mRunWhenIdleQueue;
    public ShellCommandHandler mShellCommandHandler;
    public ShellController mShellController;
    public SleepHandler mSleepHandler;
    public ArrayList mTracks;
    public float mTransitionAnimationScaleSetting;
    public PerfettoTransitionTracer mTransitionTracer;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ActiveTransition {
        public boolean mAborted;
        public SurfaceControl.Transaction mFinishT;
        public TransitionHandler mHandler;
        public TransitionInfo mInfo;
        public ArrayList mMerged;
        public SurfaceControl.Transaction mStartT;
        public final IBinder mToken;

        public ActiveTransition(IBinder iBinder) {
            this.mToken = iBinder;
        }

        public final int getTrack() {
            TransitionInfo transitionInfo = this.mInfo;
            if (transitionInfo != null) {
                return transitionInfo.getTrack();
            }
            return -1;
        }

        public final String toString() {
            TransitionInfo transitionInfo = this.mInfo;
            if (transitionInfo == null || transitionInfo.getDebugId() < 0) {
                return this.mToken.toString() + "@" + getTrack();
            }
            return "(#" + this.mInfo.getDebugId() + ") " + this.mToken + "@" + getTrack();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsObserver extends ContentObserver {
        public SettingsObserver() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            Transitions transitions = Transitions.this;
            transitions.mTransitionAnimationScaleSetting = WindowManager.fixScale(Settings.Global.getFloat(transitions.mContext.getContentResolver(), "transition_animation_scale", transitions.mContext.getResources().getFloat(R.dimen.config_horizontalScrollFactor)));
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$$ExternalSyntheticLambda1 transitions$$ExternalSyntheticLambda1 = new Transitions$$ExternalSyntheticLambda1(1);
            transitions$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(transitions$$ExternalSyntheticLambda1);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShellTransitionImpl implements ShellTransitions {
        public /* synthetic */ Transitions this$0;

        @Override // com.android.wm.shell.shared.ShellTransitions
        public final void registerRemote(TransitionFilter transitionFilter, RemoteTransition remoteTransition) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0(1);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$1 = transitionFilter;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$2 = remoteTransition;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public final void registerRemoteForTakeover(TransitionFilter transitionFilter, RemoteTransition remoteTransition) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0(0);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$1 = transitionFilter;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$2 = remoteTransition;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public final void setFocusTransitionListener(FocusedDisplayRepositoryImpl$focusTransitionData$1$listener$1 focusedDisplayRepositoryImpl$focusTransitionData$1$listener$1, Executor executor) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda2 transitions$ShellTransitionImpl$$ExternalSyntheticLambda2 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda2(0);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda2.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda2.f$1 = focusedDisplayRepositoryImpl$focusTransitionData$1$listener$1;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda2.f$2 = executor;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public final void unregisterRemote(RemoteTransition remoteTransition) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda3 transitions$ShellTransitionImpl$$ExternalSyntheticLambda3 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda3(0);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda3.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda3.f$1 = remoteTransition;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public final void unsetFocusTransitionListener(FocusTransitionListener focusTransitionListener) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda3 transitions$ShellTransitionImpl$$ExternalSyntheticLambda3 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda3(1);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda3.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda3.f$1 = focusTransitionListener;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda3);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Track {
        public ActiveTransition mActiveTransition;
        public ArrayList mReadyTransitions;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TransitionFinishCallback {
        void onTransitionFinished(WindowContainerTransaction windowContainerTransaction);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TransitionHandler {
        default TransitionHandler getHandlerForTakeover(IBinder iBinder, TransitionInfo transitionInfo) {
            return null;
        }

        WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo);

        default void mergeAnimation() {
        }

        boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, TransitionFinishCallback transitionFinishCallback);

        default boolean takeOverAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, TransitionFinishCallback transitionFinishCallback, WindowAnimationState[] windowAnimationStateArr) {
            return false;
        }

        default void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, TransitionFinishCallback transitionFinishCallback) {
            mergeAnimation();
        }

        default void setAnimScaleSetting(float f) {
        }

        default void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionPlayerImpl extends ITransitionPlayer.Stub {
        public TransitionPlayerImpl() {
        }

        public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 6541979577719206723L, 1, Long.valueOf(transaction.getId()));
            }
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$TransitionPlayerImpl$$ExternalSyntheticLambda1 transitions$TransitionPlayerImpl$$ExternalSyntheticLambda1 = new Transitions$TransitionPlayerImpl$$ExternalSyntheticLambda1();
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda1.f$0 = this;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda1.f$1 = iBinder;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda1.f$2 = transitionInfo;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda1.f$3 = transaction;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda1.f$4 = transaction2;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(transitions$TransitionPlayerImpl$$ExternalSyntheticLambda1);
        }

        public final void removeStartingWindow(StartingWindowRemovalInfo startingWindowRemovalInfo) {
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda3 transitions$ShellTransitionImpl$$ExternalSyntheticLambda3 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda3(2);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda3.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda3.f$1 = startingWindowRemovalInfo;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda3);
        }

        public final void requestStartTransition(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda2 transitions$ShellTransitionImpl$$ExternalSyntheticLambda2 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda2(1);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda2.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda2.f$1 = iBinder;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda2.f$2 = transitionRequestInfo;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda2);
        }
    }

    static {
        boolean z = Build.IS_DEBUGGABLE;
        DEBUG_START_TRANSITION = z && SystemProperties.getBoolean("persist.wm.debug.start_shell_transition", false);
        DEBUG_FINISH_TRANSITION = z && SystemProperties.getBoolean("persist.wm.debug.finish_shell_transition", false);
        SHELL_TRANSITIONS_ROTATION = SystemProperties.getBoolean("persist.wm.debug.shell_transit_rotate", false);
    }

    public static int calculateAnimLayer(TransitionInfo.Change change, int i, int i2, int i3) {
        int i4 = i2 + 1;
        boolean zIsOpeningType = TransitionUtil.isOpeningType(i3);
        boolean zIsClosingType = TransitionUtil.isClosingType(i3);
        int mode = change.getMode();
        if (mode == 1 || mode == 3) {
            if (!zIsOpeningType && zIsClosingType) {
                return i4 - i;
            }
        } else if (mode == 2 || mode == 4) {
            if (zIsOpeningType) {
                return i4 - i;
            }
            change.hasFlags(2);
        } else if (zIsClosingType || TransitionUtil.isOrderOnly(change)) {
            return i4 - i;
        }
        return (i4 + i2) - i;
    }

    public static void setRunningRemoteTransitionDelegate(IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        try {
            ActivityTaskManager.getService().setRunningRemoteTransitionDelegate(iBinder);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        } catch (SecurityException unused) {
            Log.e("ShellTransitions", "Unable to boost animation process. This should only happen during unit tests");
        }
    }

    public static String transitTypeToString(int i) {
        String str;
        if (i < 1000) {
            return WindowManager.transitTypeToString(i);
        }
        String str2 = "";
        if (i == 1024) {
            str = "CONVERT_TO_BUBBLE";
        } else if (i != 1025) {
            switch (i) {
                case 1001:
                    str = "EXIT_PIP";
                    break;
                case 1002:
                    str = "EXIT_PIP_TO_SPLIT";
                    break;
                case 1003:
                    str = "REMOVE_PIP";
                    break;
                case 1004:
                    str = "SPLIT_SCREEN_PAIR_OPEN";
                    break;
                case 1005:
                    str = "SPLIT_SCREEN_OPEN_TO_SIDE";
                    break;
                case 1006:
                    str = "SPLIT_DISMISS_SNAP";
                    break;
                case 1007:
                    str = "SPLIT_DISMISS";
                    break;
                case 1008:
                    str = "MAXIMIZE";
                    break;
                case 1009:
                    str = "RESTORE_FROM_MAXIMIZE";
                    break;
                default:
                    switch (i) {
                        case 1016:
                            str = "PIP_BOUNDS_CHANGE";
                            break;
                        case 1017:
                            str = "TASK_FRAGMENT_DRAG_RESIZE";
                            break;
                        case 1018:
                            str = "SPLIT_PASSTHROUGH";
                            break;
                        case 1019:
                            str = "CLEANUP_PIP_EXIT";
                            break;
                        case 1020:
                            str = "MINIMIZE";
                            break;
                        case 1021:
                            str = "START_RECENTS_TRANSITION";
                            break;
                        case 1022:
                            str = "END_RECENTS_TRANSITION";
                            break;
                        default:
                            str = "";
                            break;
                    }
                    break;
            }
        } else {
            str = "BUBBLE_CONVERT_FLOATING_TO_BAR";
        }
        if (str.isEmpty()) {
            if (i == 1109) {
                str2 = "DESKTOP_MODE_START_DRAG_TO_DESKTOP";
            } else if (i == 1110) {
                str2 = "DESKTOP_MODE_END_DRAG_TO_DESKTOP";
            } else if (i == 1111) {
                str2 = "DESKTOP_MODE_CANCEL_DRAG_TO_DESKTOP";
            } else if (i == 1112) {
                str2 = "DESKTOP_MODE_TOGGLE_RESIZE";
            } else if (i == 1113) {
                str2 = "DESKTOP_MODE_TASK_LIMIT_MINIMIZE";
            } else if (i == 1114) {
                str2 = "DESKTOP_MODE_DESK_TO_DESK_SWITCH";
            }
            str = str2;
        }
        StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(str, "(FIRST_CUSTOM+");
        sbM.append(i - 1000);
        sbM.append(")");
        return sbM.toString();
    }

    public final void addHandler(TransitionHandler transitionHandler) {
        if (this.mHandlers.isEmpty()) {
            throw new RuntimeException("Unexpected handler added prior to initialization, please use ShellInit callbacks to ensure proper ordering");
        }
        this.mHandlers.add(transitionHandler);
        transitionHandler.setAnimScaleSetting(this.mTransitionAnimationScaleSetting);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 6809365603763764620L, 0, transitionHandler.getClass().getSimpleName());
        }
    }

    public final boolean dispatchReady(ActiveTransition activeTransition) {
        TransitionInfo transitionInfo = activeTransition.mInfo;
        if (transitionInfo.getType() == 12 || (activeTransition.mInfo.getFlags() & LineageHardwareManager.FEATURE_ANTI_FLICKER) != 0) {
            this.mReadyDuringSync.add(0, activeTransition);
            boolean z = false;
            for (int i = 0; i < this.mTracks.size(); i++) {
                Track track = (Track) this.mTracks.get(i);
                if (track.mActiveTransition != null || !track.mReadyTransitions.isEmpty()) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7942742606586919691L, 1, Long.valueOf(i));
                    }
                    finishForSync(activeTransition.mToken, i, null);
                    z = true;
                }
            }
            if (z) {
                return false;
            }
            this.mReadyDuringSync.remove(activeTransition);
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getTaskInfo() != null) {
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
                if (DesktopWallpaperActivity.Companion.isWallpaperTask(taskInfo)) {
                    change.setFlags(change.getFlags() | 67108864);
                }
            }
        }
        int track2 = transitionInfo.getTrack();
        while (track2 >= this.mTracks.size()) {
            ArrayList arrayList = this.mTracks;
            Track track3 = new Track();
            track3.mReadyTransitions = new ArrayList();
            track3.mActiveTransition = null;
            VarHandle.storeStoreFence();
            arrayList.add(track3);
        }
        Track track4 = (Track) this.mTracks.get(track2);
        track4.mReadyTransitions.add(activeTransition);
        for (int i2 = 0; i2 < this.mObservers.size(); i2++) {
            boolean zIsTagEnabled = Trace.isTagEnabled(32L);
            if (zIsTagEnabled) {
                Trace.traceBegin(32L, ((TransitionObserver) this.mObservers.get(i2)).getClass().getSimpleName() + "#onTransitionReady: " + transitTypeToString(transitionInfo.getType()));
            }
            ((TransitionObserver) this.mObservers.get(i2)).onTransitionReady(activeTransition.mToken, transitionInfo, activeTransition.mStartT, activeTransition.mFinishT);
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
        }
        if (transitionInfo.getRootCount() == 0 && !KeyguardTransitionHandler.handles(transitionInfo)) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 3980123572601110375L, 0, String.valueOf(activeTransition));
            }
            onAbort(activeTransition);
            return true;
        }
        int size = transitionInfo.getChanges().size();
        boolean z2 = size > 0;
        boolean z3 = false;
        boolean zHasFlags = false;
        int i3 = 0;
        for (int i4 = size - 1; i4 >= 0; i4--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(i4);
            z3 |= change2.getTaskInfo() != null;
            zHasFlags |= change2.hasFlags(8);
            if (change2.hasAllFlags(278528) || change2.hasAllFlags(16896)) {
                i3++;
            }
            if (!change2.hasFlags(32768)) {
                z2 = false;
            } else if (change2.hasAllFlags(294912)) {
                transitionInfo.getChanges().remove(i4);
            }
        }
        if ((!z3 && ((zHasFlags || i3 == size) && size >= 1)) || ((transitionInfo.getType() == 4 || transitionInfo.getType() == 3) && z2)) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -8508011197847096775L, 0, String.valueOf(activeTransition));
            }
            onAbort(activeTransition);
            return true;
        }
        TransitionInfo transitionInfo2 = activeTransition.mInfo;
        SurfaceControl.Transaction transaction = activeTransition.mStartT;
        SurfaceControl.Transaction transaction2 = activeTransition.mFinishT;
        boolean zIsOpeningType = TransitionUtil.isOpeningType(transitionInfo2.getType());
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo2, 1); iM >= 0; iM--) {
            TransitionInfo.Change change3 = (TransitionInfo.Change) transitionInfo2.getChanges().get(iM);
            if (!change3.hasFlags(65792)) {
                SurfaceControl leash = change3.getLeash();
                int mode = ((TransitionInfo.Change) transitionInfo2.getChanges().get(iM)).getMode();
                if (mode == 3) {
                    transaction.setPosition(leash, change3.getEndRelOffset().x, change3.getEndRelOffset().y);
                    if (change3.getContainer() != null) {
                        transaction.setWindowCrop(leash, change3.getEndAbsBounds().width(), change3.getEndAbsBounds().height());
                    }
                }
                if (TransitionInfo.isIndependent(change3, transitionInfo2)) {
                    if (mode == 1 || mode == 3) {
                        transaction.show(leash);
                        transaction.setMatrix(leash, 1.0f, 0.0f, 0.0f, 1.0f);
                        if (zIsOpeningType && (change3.getFlags() & 8) == 0) {
                            transaction.setAlpha(leash, 0.0f);
                        }
                        transaction2.show(leash);
                    } else if (mode == 2 || mode == 4) {
                        transaction2.hide(leash);
                    } else if (zIsOpeningType && mode == 6) {
                        transaction.show(leash);
                        transaction2.show(leash);
                    }
                } else if (mode == 1 || mode == 3 || mode == 6) {
                    transaction.show(leash);
                    transaction.setMatrix(leash, 1.0f, 0.0f, 0.0f, 1.0f);
                    transaction.setAlpha(leash, 1.0f);
                    transaction.setPosition(leash, change3.getEndRelOffset().x, change3.getEndRelOffset().y);
                    if (change3.getContainer() != null) {
                        transaction.setWindowCrop(leash, change3.getEndAbsBounds().width(), change3.getEndAbsBounds().height());
                    }
                }
            }
        }
        if (track4.mReadyTransitions.size() > 1) {
            return true;
        }
        processReadyQueue(track4);
        return true;
    }

    public final Pair dispatchRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo, DefaultMixedHandler defaultMixedHandler) {
        WindowContainerTransaction windowContainerTransactionHandleRequest;
        for (int size = this.mHandlers.size() - 1; size >= 0; size--) {
            if (this.mHandlers.get(size) != defaultMixedHandler && (windowContainerTransactionHandleRequest = ((TransitionHandler) this.mHandlers.get(size)).handleRequest(iBinder, transitionRequestInfo)) != null) {
                return new Pair((TransitionHandler) this.mHandlers.get(size), windowContainerTransactionHandleRequest);
            }
        }
        return null;
    }

    public final TransitionHandler dispatchTransition(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, TransitionFinishCallback transitionFinishCallback, TransitionHandler transitionHandler) {
        IBinder iBinder2;
        TransitionInfo transitionInfo2;
        SurfaceControl.Transaction transaction3;
        SurfaceControl.Transaction transaction4;
        TransitionFinishCallback transitionFinishCallback2;
        int size = this.mHandlers.size() - 1;
        while (size >= 0) {
            if (this.mHandlers.get(size) == transitionHandler) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8716556112614799549L, 0, String.valueOf(this.mHandlers.get(size)));
                }
                iBinder2 = iBinder;
                transitionInfo2 = transitionInfo;
                transaction3 = transaction;
                transaction4 = transaction2;
                transitionFinishCallback2 = transitionFinishCallback;
            } else {
                iBinder2 = iBinder;
                transitionInfo2 = transitionInfo;
                transaction3 = transaction;
                transaction4 = transaction2;
                transitionFinishCallback2 = transitionFinishCallback;
                if (((TransitionHandler) this.mHandlers.get(size)).startAnimation(iBinder2, transitionInfo2, transaction3, transaction4, transitionFinishCallback2)) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5292399587644158186L, 0, String.valueOf(this.mHandlers.get(size)));
                    }
                    this.mTransitionTracer.logDispatched(transitionInfo2.getDebugId(), (TransitionHandler) this.mHandlers.get(size));
                    if (Trace.isTagEnabled(32L)) {
                        Trace.instant(32L, ((TransitionHandler) this.mHandlers.get(size)).getClass().getSimpleName() + "#startAnimation animated " + transitTypeToString(transitionInfo2.getType()));
                    }
                    return (TransitionHandler) this.mHandlers.get(size);
                }
            }
            size--;
            iBinder = iBinder2;
            transitionInfo = transitionInfo2;
            transaction = transaction3;
            transaction2 = transaction4;
            transitionFinishCallback = transitionFinishCallback2;
        }
        throw new IllegalStateException("This shouldn't happen, maybe the default handler is broken.");
    }

    public final void finishForSync(IBinder iBinder, int i, ActiveTransition activeTransition) {
        if (!this.mKnownTransitions.containsKey(iBinder)) {
            Log.d("ShellTransitions", "finishForSleep: already played sync transition " + iBinder);
            return;
        }
        Track track = (Track) this.mTracks.get(i);
        if (activeTransition != null) {
            Track track2 = (Track) this.mTracks.get(activeTransition.getTrack());
            if (track2 != track) {
                Log.e("ShellTransitions", "finishForSleep: mismatched Tracks between forceFinish and logic " + activeTransition.getTrack() + " vs " + i);
            }
            if (track2.mActiveTransition == activeTransition) {
                Log.e("ShellTransitions", "Forcing transition to finish due to sync timeout: " + activeTransition);
                activeTransition.mAborted = true;
                TransitionHandler transitionHandler = activeTransition.mHandler;
                if (transitionHandler != null) {
                    transitionHandler.onTransitionConsumed(activeTransition.mToken, true, null);
                }
                onFinish(activeTransition.mToken, null);
            }
        }
        if ((track.mActiveTransition == null && track.mReadyTransitions.isEmpty()) || this.mReadyDuringSync.isEmpty()) {
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        TransitionInfo transitionInfo = new TransitionInfo(12, 0);
        while (track.mActiveTransition != null && !this.mReadyDuringSync.isEmpty()) {
            ActiveTransition activeTransition2 = track.mActiveTransition;
            ActiveTransition activeTransition3 = (ActiveTransition) this.mReadyDuringSync.get(0);
            if ((activeTransition3.mInfo.getFlags() & LineageHardwareManager.FEATURE_ANTI_FLICKER) == 0) {
                Log.e("ShellTransitions", "Somehow blocked on a non-sync transition? " + activeTransition3);
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -8650312174245760311L, 0, String.valueOf(activeTransition3), String.valueOf(activeTransition2));
            }
            activeTransition2.mHandler.mergeAnimation(activeTransition3.mToken, transitionInfo, transaction, transaction, activeTransition2.mToken, new Transitions$$ExternalSyntheticLambda3());
            if (track.mActiveTransition == activeTransition2) {
                ShellExecutor shellExecutor = this.mMainExecutor;
                Transitions$$ExternalSyntheticLambda4 transitions$$ExternalSyntheticLambda4 = new Transitions$$ExternalSyntheticLambda4();
                transitions$$ExternalSyntheticLambda4.f$0 = this;
                transitions$$ExternalSyntheticLambda4.f$1 = iBinder;
                transitions$$ExternalSyntheticLambda4.f$2 = i;
                transitions$$ExternalSyntheticLambda4.f$3 = activeTransition2;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).executeDelayed(transitions$$ExternalSyntheticLambda4, 120L);
                return;
            }
        }
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public final void onAbort(ActiveTransition activeTransition) {
        Track track = (Track) this.mTracks.get(activeTransition.getTrack());
        activeTransition.mAborted = true;
        PerfettoTransitionTracer perfettoTransitionTracer = this.mTransitionTracer;
        int debugId = activeTransition.mInfo.getDebugId();
        if (perfettoTransitionTracer.mActiveTraces.get() > 0) {
            Trace.traceBegin(32L, TracingUtils.uiTracingSliceName("Transition::logAborted-shellSide"));
            try {
                TransitionDataSource transitionDataSource = perfettoTransitionTracer.mDataSource;
                PerfettoTransitionTracer$$ExternalSyntheticLambda0 perfettoTransitionTracer$$ExternalSyntheticLambda0 = new PerfettoTransitionTracer$$ExternalSyntheticLambda0();
                perfettoTransitionTracer$$ExternalSyntheticLambda0.f$0 = debugId;
                VarHandle.storeStoreFence();
                transitionDataSource.trace(perfettoTransitionTracer$$ExternalSyntheticLambda0);
            } finally {
                Trace.traceEnd(32L);
            }
        }
        TransitionHandler transitionHandler = activeTransition.mHandler;
        if (transitionHandler != null) {
            transitionHandler.onTransitionConsumed(activeTransition.mToken, true, activeTransition.mFinishT);
        }
        TransitionInfo transitionInfo = activeTransition.mInfo;
        if (transitionInfo != null) {
            transitionInfo.releaseAnimSurfaces();
        }
        if (track.mReadyTransitions.size() > 1) {
            return;
        }
        processReadyQueue(track);
    }

    public final void onFinish(IBinder iBinder, WindowContainerTransaction windowContainerTransaction) {
        ShellTaskOrganizer shellTaskOrganizer = this.mOrganizer;
        ((HandlerExecutor) this.mMainExecutor).assertCurrentThread();
        ActiveTransition activeTransition = (ActiveTransition) this.mKnownTransitions.get(iBinder);
        if (activeTransition == null) {
            Log.e("ShellTransitions", "Trying to finish a non-existent transition: " + iBinder);
            return;
        }
        if (DEBUG_FINISH_TRANSITION) {
            TransitionHandler transitionHandler = activeTransition.mHandler;
            Log.d("ShellTransitions", "finishTransition: type=" + transitTypeToString(activeTransition.mInfo.getType()) + " wct=" + windowContainerTransaction + " handler=" + (transitionHandler != null ? transitionHandler.getClass().getName() : "null"), new Throwable());
        }
        Track track = (Track) this.mTracks.get(activeTransition.getTrack());
        if (track == null || track.mActiveTransition != activeTransition) {
            Log.e("ShellTransitions", "Trying to finish a non-running transition. Either remote crashed or  a handler didn't properly deal with a merge. " + activeTransition, new RuntimeException());
            return;
        }
        track.mActiveTransition = null;
        for (int i = 0; i < this.mObservers.size(); i++) {
            ((TransitionObserver) this.mObservers.get(i)).onTransitionFinished(activeTransition.mToken, activeTransition.mAborted);
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5216177164274512366L, 3, Boolean.valueOf(activeTransition.mAborted), String.valueOf(activeTransition));
        }
        SurfaceControl.Transaction transaction = activeTransition.mStartT;
        if (transaction != null) {
            transaction.clear();
        }
        SurfaceControl.Transaction transaction2 = activeTransition.mFinishT;
        if (activeTransition.mMerged != null) {
            for (int i2 = 0; i2 < activeTransition.mMerged.size(); i2++) {
                ActiveTransition activeTransition2 = (ActiveTransition) activeTransition.mMerged.get(i2);
                SurfaceControl.Transaction transaction3 = activeTransition2.mStartT;
                if (transaction3 != null) {
                    if (transaction2 == null) {
                        transaction2 = transaction3;
                    } else {
                        transaction2.merge(transaction3);
                    }
                }
                SurfaceControl.Transaction transaction4 = activeTransition2.mFinishT;
                if (transaction4 != null) {
                    if (transaction2 == null) {
                        transaction2 = transaction4;
                    } else {
                        transaction2.merge(transaction4);
                    }
                }
            }
        }
        if (transaction2 != null) {
            transaction2.apply();
        }
        TransitionInfo transitionInfo = activeTransition.mInfo;
        if (transitionInfo != null) {
            transitionInfo.releaseAnimSurfaces();
        }
        shellTaskOrganizer.finishTransition(activeTransition.mToken, windowContainerTransaction);
        if (activeTransition.mMerged != null) {
            for (int i3 = 0; i3 < activeTransition.mMerged.size(); i3++) {
                ActiveTransition activeTransition3 = (ActiveTransition) activeTransition.mMerged.get(i3);
                shellTaskOrganizer.finishTransition(activeTransition3.mToken, (WindowContainerTransaction) null);
                TransitionInfo transitionInfo2 = activeTransition3.mInfo;
                if (transitionInfo2 != null) {
                    transitionInfo2.releaseAnimSurfaces();
                }
                this.mKnownTransitions.remove(activeTransition3.mToken);
            }
            activeTransition.mMerged.clear();
        }
        this.mKnownTransitions.remove(iBinder);
        processReadyQueue(track);
    }

    public final void onMerged(IBinder iBinder, IBinder iBinder2) {
        int iIndexOf;
        ((HandlerExecutor) this.mMainExecutor).assertCurrentThread();
        ActiveTransition activeTransition = (ActiveTransition) this.mKnownTransitions.get(iBinder);
        if (activeTransition == null) {
            Log.e("ShellTransitions", "Merging into a non-existent transition: " + iBinder);
            return;
        }
        ActiveTransition activeTransition2 = (ActiveTransition) this.mKnownTransitions.get(iBinder2);
        if (activeTransition2 == null) {
            Log.e("ShellTransitions", "Merging a non-existent transition: " + iBinder2);
            return;
        }
        if (activeTransition.getTrack() != activeTransition2.getTrack()) {
            throw new IllegalStateException("Can't merge across tracks: " + activeTransition2 + " into " + activeTransition);
        }
        Track track = (Track) this.mTracks.get(activeTransition.getTrack());
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7347095270847821413L, 0, String.valueOf(activeTransition2), String.valueOf(activeTransition));
        }
        if (track.mReadyTransitions.isEmpty() || track.mReadyTransitions.get(0) != activeTransition2) {
            Log.e("ShellTransitions", "Merged transition out-of-order? " + activeTransition2);
            iIndexOf = track.mReadyTransitions.indexOf(activeTransition2);
            if (iIndexOf < 0) {
                Log.e("ShellTransitions", "Merged a transition that is no-longer queued? " + activeTransition2);
                return;
            }
        } else {
            iIndexOf = 0;
        }
        track.mReadyTransitions.remove(iIndexOf);
        if (activeTransition.mMerged == null) {
            activeTransition.mMerged = new ArrayList();
        }
        activeTransition.mMerged.add(activeTransition2);
        TransitionHandler transitionHandler = activeTransition2.mHandler;
        if (transitionHandler != null && !activeTransition2.mAborted) {
            transitionHandler.onTransitionConsumed(activeTransition2.mToken, false, activeTransition2.mFinishT);
        }
        for (int i = 0; i < this.mObservers.size(); i++) {
            ((TransitionObserver) this.mObservers.get(i)).onTransitionMerged(activeTransition2.mToken, activeTransition.mToken);
        }
        PerfettoTransitionTracer perfettoTransitionTracer = this.mTransitionTracer;
        int debugId = activeTransition2.mInfo.getDebugId();
        int debugId2 = activeTransition.mInfo.getDebugId();
        if (perfettoTransitionTracer.mActiveTraces.get() > 0) {
            Trace.traceBegin(32L, TracingUtils.uiTracingSliceName("Transition::logMerged"));
            try {
                TransitionDataSource transitionDataSource = perfettoTransitionTracer.mDataSource;
                PerfettoTransitionTracer$$ExternalSyntheticLambda4 perfettoTransitionTracer$$ExternalSyntheticLambda4 = new PerfettoTransitionTracer$$ExternalSyntheticLambda4(1);
                perfettoTransitionTracer$$ExternalSyntheticLambda4.f$0 = debugId;
                perfettoTransitionTracer$$ExternalSyntheticLambda4.f$1 = debugId2;
                VarHandle.storeStoreFence();
                transitionDataSource.trace(perfettoTransitionTracer$$ExternalSyntheticLambda4);
            } finally {
                Trace.traceEnd(32L);
            }
        }
        processReadyQueue(track);
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final boolean onShellCommand(PrintWriter printWriter, String[] strArr) {
        if (strArr.length == 0) {
            return false;
        }
        String str = strArr[0];
        str.hashCode();
        if (str.equals("tracing")) {
            printWriter.println("Command not supported. Use the Perfetto command instead to start and stop this trace instead.");
            return false;
        }
        printWriter.println("Invalid command: " + strArr[0]);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void processReadyQueue(com.android.wm.shell.transition.Transitions.Track r24) {
        /*
            Method dump skipped, instruction units count: 794
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.Transitions.processReadyQueue(com.android.wm.shell.transition.Transitions$Track):void");
    }

    public final void registerObserver(TransitionObserver transitionObserver) {
        this.mObservers.add(transitionObserver);
    }

    public void replaceDefaultHandlerForTest(TransitionHandler transitionHandler) {
        this.mHandlers.set(0, transitionHandler);
    }

    public final void runOnIdle(Runnable runnable) {
        if (this.mPendingTransitions.isEmpty() && this.mReadyDuringSync.isEmpty()) {
            for (int i = 0; i < this.mTracks.size(); i++) {
                Track track = (Track) this.mTracks.get(i);
                if (track.mActiveTransition == null && track.mReadyTransitions.isEmpty()) {
                }
            }
            runnable.run();
            return;
        }
        this.mRunWhenIdleQueue.add(runnable);
    }

    public final IBinder startTransition(int i, WindowContainerTransaction windowContainerTransaction, TransitionHandler transitionHandler) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4018922785617165231L, 0, String.valueOf(transitTypeToString(i)), String.valueOf(windowContainerTransaction), String.valueOf(transitionHandler));
        }
        if (DEBUG_START_TRANSITION) {
            StringBuilder sb = new StringBuilder("startTransition: type=");
            sb.append(transitTypeToString(i));
            sb.append(" wct=");
            sb.append(windowContainerTransaction);
            sb.append(" handler=");
            sb.append(transitionHandler != null ? transitionHandler.getClass().getName() : null);
            Log.d("ShellTransitions", sb.toString(), new Throwable());
        }
        IBinder iBinderStartNewTransition = this.mOrganizer.startNewTransition(i, windowContainerTransaction);
        ActiveTransition activeTransition = new ActiveTransition(iBinderStartNewTransition);
        activeTransition.mHandler = transitionHandler;
        this.mKnownTransitions.put(iBinderStartNewTransition, activeTransition);
        this.mPendingTransitions.add(activeTransition);
        return iBinderStartNewTransition;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IShellTransitionsImpl extends Binder implements ExternalInterfaceBinder, IInterface {
        public Transitions mTransitions;

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            Transitions transitions = this.mTransitions;
            HomeTransitionObserver homeTransitionObserver = transitions.mHomeTransitionObserver;
            homeTransitionObserver.getClass();
            transitions.mObservers.remove(homeTransitionObserver);
            SingleInstanceRemoteListener singleInstanceRemoteListener = homeTransitionObserver.mListener;
            if (singleInstanceRemoteListener != null) {
                singleInstanceRemoteListener.unregister();
            }
            this.mTransitions = null;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            int i3 = 1;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.wm.shell.shared.IShellTransitions");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.wm.shell.shared.IShellTransitions");
                return true;
            }
            IHomeTransitionListener$Stub$Proxy iHomeTransitionListener$Stub$Proxy = null;
            IFocusTransitionListener$Stub$Proxy iFocusTransitionListener$Stub$Proxy = null;
            int i4 = 0;
            switch (i) {
                case 2:
                    TransitionFilter transitionFilter = (TransitionFilter) parcel.readTypedObject(TransitionFilter.CREATOR);
                    RemoteTransition remoteTransition = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    parcel.enforceNoDataAvail();
                    Transitions transitions = this.mTransitions;
                    Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda0 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda0 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda0(i4);
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda0.f$0 = transitionFilter;
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda0.f$1 = remoteTransition;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(transitions, "registerRemote", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda0, false);
                    return true;
                case 3:
                    RemoteTransition remoteTransition2 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    parcel.enforceNoDataAvail();
                    Transitions transitions2 = this.mTransitions;
                    Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1(i4);
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1.f$0 = remoteTransition2;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(transitions2, "unregisterRemote", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1, false);
                    return true;
                case 4:
                    IBinder defaultApplyToken = SurfaceControl.Transaction.getDefaultApplyToken();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(defaultApplyToken);
                    return true;
                case 5:
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.wm.shell.shared.IHomeTransitionListener");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IHomeTransitionListener$Stub$Proxy)) {
                            iHomeTransitionListener$Stub$Proxy = new IHomeTransitionListener$Stub$Proxy();
                            iHomeTransitionListener$Stub$Proxy.mRemote = strongBinder;
                        } else {
                            iHomeTransitionListener$Stub$Proxy = (IHomeTransitionListener$Stub$Proxy) iInterfaceQueryLocalInterface;
                        }
                    }
                    int i5 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    Transitions transitions3 = this.mTransitions;
                    Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2(i4);
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2.f$0 = iHomeTransitionListener$Stub$Proxy;
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2.f$1 = i5;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(transitions3, "setHomeTransitionListener", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2, false);
                    return true;
                case 6:
                    SurfaceControl[] surfaceControlArr = new SurfaceControl[1];
                    Transitions transitions4 = this.mTransitions;
                    Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda12 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1(i3);
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda12.f$0 = surfaceControlArr;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(transitions4, "getHomeTaskOverlayContainer", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda12, true);
                    if (surfaceControlArr[0] == null) {
                        StringBuilder sb = new StringBuilder("Null home task overlay surface, mTransitions=%s");
                        sb.append(this.mTransitions != null);
                        Log.wtf("WindowManagerShell", sb.toString());
                    }
                    SurfaceControl surfaceControl = new SurfaceControl(surfaceControlArr[0], "Transitions.HomeOverlay");
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(surfaceControl, 1);
                    return true;
                case 7:
                    TransitionFilter transitionFilter2 = (TransitionFilter) parcel.readTypedObject(TransitionFilter.CREATOR);
                    RemoteTransition remoteTransition3 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    parcel.enforceNoDataAvail();
                    Transitions transitions5 = this.mTransitions;
                    Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda0 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda02 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda0(i3);
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda02.f$0 = transitionFilter2;
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda02.f$1 = remoteTransition3;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(transitions5, "registerRemoteForTakeover", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda02, false);
                    return true;
                case 8:
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.android.wm.shell.shared.IFocusTransitionListener");
                        if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof IFocusTransitionListener$Stub$Proxy)) {
                            iFocusTransitionListener$Stub$Proxy = new IFocusTransitionListener$Stub$Proxy();
                            iFocusTransitionListener$Stub$Proxy.mRemote = strongBinder2;
                        } else {
                            iFocusTransitionListener$Stub$Proxy = (IFocusTransitionListener$Stub$Proxy) iInterfaceQueryLocalInterface2;
                        }
                    }
                    parcel.enforceNoDataAvail();
                    Transitions transitions6 = this.mTransitions;
                    Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda13 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1(2);
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda13.f$0 = iFocusTransitionListener$Stub$Proxy;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(transitions6, "setFocusTransitionListener", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda13, false);
                    return true;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    int i6 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    SurfaceControl[] surfaceControlArr2 = new SurfaceControl[1];
                    Transitions transitions7 = this.mTransitions;
                    Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda22 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2(i3);
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda22.f$0 = surfaceControlArr2;
                    transitions$IShellTransitionsImpl$$ExternalSyntheticLambda22.f$1 = i6;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(transitions7, "getOverviewOverlayContainer", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda22, true);
                    if (surfaceControlArr2[0] == null) {
                        StringBuilder sb2 = new StringBuilder("Null overview overlay surface, mTransitions=%s");
                        sb2.append(this.mTransitions != null);
                        sb2.append("displayId: ");
                        sb2.append(i6);
                        Log.wtf("WindowManagerShell", sb2.toString());
                    }
                    SurfaceControl surfaceControl2 = new SurfaceControl(surfaceControlArr2[0], "Transitions.OverviewOverlay");
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(surfaceControl2, 1);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder, android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TransitionObserver {
        default void onTransitionStarting(IBinder iBinder) {
        }

        default void onTransitionFinished(IBinder iBinder, boolean z) {
        }

        default void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        }

        default void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        }
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final void printShellCommandHelp(String str, PrintWriter printWriter) {
    }
}
