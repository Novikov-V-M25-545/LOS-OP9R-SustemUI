package com.android.wm.shell.pip2.phone.transition;

import android.os.Bundle;
import android.os.IBinder;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipDisplayChangeObserver implements Transitions.TransitionObserver {
    public ArrayMap mDisplayChangeTransitions;
    public PipBoundsState mPipBoundsState;
    public PipTransitionState mPipTransitionState;

    public ArrayMap getDisplayChangeTransitions() {
        return this.mDisplayChangeTransitions;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
        if (this.mDisplayChangeTransitions.containsKey(iBinder)) {
            TransitionInfo transitionInfo = (TransitionInfo) this.mDisplayChangeTransitions.get(iBinder);
            PipTransitionState pipTransitionState = this.mPipTransitionState;
            TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
            if (pipChange != null && pipTransitionState.isInPip()) {
                this.mPipBoundsState.setBounds(pipChange.getEndAbsBounds());
                pipTransitionState.setState(7, null);
            }
            this.mDisplayChangeTransitions.remove(iBinder);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        if (this.mDisplayChangeTransitions.containsKey(iBinder)) {
            TransitionInfo transitionInfo = (TransitionInfo) this.mDisplayChangeTransitions.get(iBinder);
            PipTransitionState pipTransitionState = this.mPipTransitionState;
            TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
            if (pipChange != null && pipTransitionState.isInPip()) {
                this.mPipBoundsState.setBounds(pipChange.getEndAbsBounds());
                pipTransitionState.setState(7, null);
            }
            this.mDisplayChangeTransitions.remove(iBinder);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (TransitionUtil.hasDisplayChange(transitionInfo)) {
            this.mDisplayChangeTransitions.put(iBinder, transitionInfo);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionStarting(IBinder iBinder) {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (this.mDisplayChangeTransitions.containsKey(iBinder)) {
            pipTransitionState.getClass();
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3462132200645341571L, 12, "PipTransitionState", Boolean.FALSE);
            }
            pipTransitionState.mIsDisplayChangeScheduled = false;
            if (PipTransitionUtils.getPipChange((TransitionInfo) this.mDisplayChangeTransitions.get(iBinder)) == null || !pipTransitionState.isPipStateIdle()) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("", 0);
            pipTransitionState.setState(5, bundle);
        }
    }
}
