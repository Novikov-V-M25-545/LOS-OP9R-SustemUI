package com.android.wm.shell.transition;

import android.graphics.Rect;
import android.os.IBinder;
import android.os.Trace;
import android.util.Pair;
import android.util.Slog;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.display.data.repository.FocusedDisplayRepositoryImpl$focusTransitionData$1$listener$1;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import java.util.concurrent.Executor;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$ShellTransitionImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ Transitions$ShellTransitionImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WindowContainerTransaction windowContainerTransaction;
        switch (this.$r8$classId) {
            case 0:
                ((Transitions.ShellTransitionImpl) this.f$0).this$0.mFocusTransitionObserver.setLocalFocusTransitionListener((FocusedDisplayRepositoryImpl$focusTransitionData$1$listener$1) this.f$1, (Executor) this.f$2);
                return;
            default:
                Transitions.TransitionPlayerImpl transitionPlayerImpl = (Transitions.TransitionPlayerImpl) this.f$0;
                IBinder iBinder = (IBinder) this.f$1;
                TransitionRequestInfo transitionRequestInfo = (TransitionRequestInfo) this.f$2;
                Transitions transitions = Transitions.this;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 319134872409225255L, 1, Long.valueOf(transitionRequestInfo.getDebugId()), String.valueOf(iBinder), String.valueOf(transitionRequestInfo));
                }
                if (transitions.mKnownTransitions.containsKey(iBinder)) {
                    throw new RuntimeException("Transition already started " + iBinder);
                }
                Transitions.ActiveTransition activeTransition = new Transitions.ActiveTransition(iBinder);
                transitions.mKnownTransitions.put(iBinder, activeTransition);
                if (transitionRequestInfo.getType() == 12) {
                    transitions.mSleepHandler.handleRequest(iBinder, transitionRequestInfo);
                    activeTransition.mHandler = transitions.mSleepHandler;
                    windowContainerTransaction = null;
                } else {
                    boolean zIsTagEnabled = Trace.isTagEnabled(32L);
                    if (zIsTagEnabled) {
                        Trace.traceBegin(32L, "dispatchRequest: " + Transitions.transitTypeToString(transitionRequestInfo.getType()));
                    }
                    Pair pairDispatchRequest = transitions.dispatchRequest(iBinder, transitionRequestInfo, null);
                    if (zIsTagEnabled) {
                        if (pairDispatchRequest != null) {
                            Trace.instant(32L, ((Transitions.TransitionHandler) pairDispatchRequest.first).getClass().getSimpleName() + "#handleRequest handled " + Transitions.transitTypeToString(transitionRequestInfo.getType()));
                        }
                        Trace.traceEnd(32L);
                    }
                    if (pairDispatchRequest != null) {
                        activeTransition.mHandler = (Transitions.TransitionHandler) pairDispatchRequest.first;
                        windowContainerTransaction = (WindowContainerTransaction) pairDispatchRequest.second;
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8651619095650909722L, 1, Long.valueOf(transitionRequestInfo.getDebugId()), activeTransition.mHandler.getClass().getSimpleName());
                        }
                    } else {
                        windowContainerTransaction = null;
                    }
                    if (transitionRequestInfo.getDisplayChange() != null) {
                        TransitionRequestInfo.DisplayChange displayChange = transitionRequestInfo.getDisplayChange();
                        if (displayChange.getStartRotation() != displayChange.getEndRotation() || (displayChange.getStartAbsBounds() != null && !displayChange.getStartAbsBounds().equals(displayChange.getEndAbsBounds()))) {
                            if (windowContainerTransaction == null) {
                                windowContainerTransaction = new WindowContainerTransaction();
                            }
                            WindowContainerTransaction windowContainerTransaction2 = windowContainerTransaction;
                            DisplayController displayController = transitions.mDisplayController;
                            int displayId = displayChange.getDisplayId();
                            displayChange.getStartAbsBounds();
                            Rect endAbsBounds = displayChange.getEndAbsBounds();
                            int startRotation = displayChange.getStartRotation();
                            int endRotation = displayChange.getEndRotation();
                            synchronized (displayController.mDisplays) {
                                try {
                                    if (displayController.getDisplayLayout(displayId) == null) {
                                        Slog.w("DisplayController", "Skipping Display rotate on non-added display.");
                                    } else {
                                        displayController.updateDisplayLayout(displayId, endAbsBounds, startRotation, endRotation);
                                        displayController.mChangeController.dispatchOnDisplayChange(displayId, startRotation, endRotation, null, windowContainerTransaction2);
                                    }
                                } finally {
                                }
                            }
                            windowContainerTransaction = windowContainerTransaction2;
                        }
                    }
                }
                if ((transitionRequestInfo.getType() == 8 || (transitionRequestInfo.getFlags() & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0) && transitionRequestInfo.getTriggerTask() != null && transitionRequestInfo.getTriggerTask().getWindowingMode() == 5) {
                    if (windowContainerTransaction == null) {
                        windowContainerTransaction = new WindowContainerTransaction();
                    }
                    windowContainerTransaction.setWindowingMode(transitionRequestInfo.getTriggerTask().token, 1);
                    windowContainerTransaction.setBounds(transitionRequestInfo.getTriggerTask().token, (Rect) null);
                }
                transitions.mOrganizer.startTransition(iBinder, (windowContainerTransaction == null || !windowContainerTransaction.isEmpty()) ? windowContainerTransaction : null);
                transitions.mPendingTransitions.add(0, activeTransition);
                return;
        }
    }
}
