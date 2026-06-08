package com.android.wm.shell.transition;

import android.os.IBinder;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$TransitionPlayerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ Transitions.TransitionPlayerImpl f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ TransitionInfo f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ SurfaceControl.Transaction f$4;

    @Override // java.lang.Runnable
    public final void run() {
        Transitions.TransitionPlayerImpl transitionPlayerImpl = this.f$0;
        IBinder iBinder = this.f$1;
        TransitionInfo transitionInfo = this.f$2;
        SurfaceControl.Transaction transaction = this.f$3;
        SurfaceControl.Transaction transaction2 = this.f$4;
        Transitions transitions = Transitions.this;
        transitionInfo.setUnreleasedWarningCallSiteForAllSurfaces("Transitions.onTransitionReady");
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 1354476626241269833L, 1, Long.valueOf(transitionInfo.getDebugId()), String.valueOf(iBinder), String.valueOf(transitionInfo.toString("    ")));
        }
        ArrayList arrayList = transitions.mPendingTransitions;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                size = -1;
                break;
            } else if (((Transitions.ActiveTransition) arrayList.get(size)).mToken == iBinder) {
                break;
            } else {
                size--;
            }
        }
        if (size < 0) {
            Transitions.ActiveTransition activeTransition = (Transitions.ActiveTransition) transitions.mKnownTransitions.get(iBinder);
            if (activeTransition != null) {
                Log.e("ShellTransitions", "Got duplicate transitionReady for " + iBinder);
                transaction.apply();
                SurfaceControl.Transaction transaction3 = activeTransition.mFinishT;
                if (transaction3 != null) {
                    transaction3.merge(transaction2);
                    return;
                } else {
                    activeTransition.mFinishT = transaction2;
                    return;
                }
            }
            Log.wtf("ShellTransitions", "Got transitionReady for non-pending transition " + iBinder + ". expecting one of " + Arrays.toString(transitions.mPendingTransitions.stream().map(new Transitions$$ExternalSyntheticLambda0()).toArray()));
            Transitions.ActiveTransition activeTransition2 = new Transitions.ActiveTransition(iBinder);
            transitions.mKnownTransitions.put(iBinder, activeTransition2);
            transitions.mPendingTransitions.add(activeTransition2);
            size = transitions.mPendingTransitions.size() + (-1);
        }
        Transitions.ActiveTransition activeTransition3 = (Transitions.ActiveTransition) transitions.mPendingTransitions.remove(size);
        activeTransition3.mInfo = transitionInfo;
        activeTransition3.mStartT = transaction;
        activeTransition3.mFinishT = transaction2;
        if (size > 0) {
            Log.i("ShellTransitions", "Transition might be ready out-of-order " + size + " for " + activeTransition3 + ". This is ok if it's on a different track.");
        }
        if (transitions.mReadyDuringSync.isEmpty()) {
            transitions.dispatchReady(activeTransition3);
        } else {
            transitions.mReadyDuringSync.add(activeTransition3);
        }
    }
}
