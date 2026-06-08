package com.android.wm.shell.transition;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultMixedTransition$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ BubbleTransitions f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ TransitionInfo f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ SurfaceControl.Transaction f$4;
    public /* synthetic */ Transitions.TransitionFinishCallback f$5;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        BubbleTransitions bubbleTransitions = this.f$0;
        IBinder iBinder = this.f$1;
        TransitionInfo transitionInfo = this.f$2;
        SurfaceControl.Transaction transaction = this.f$3;
        SurfaceControl.Transaction transaction2 = this.f$4;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$5;
        Transitions.TransitionHandler runningEnterTransition = bubbleTransitions.getRunningEnterTransition(iBinder);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7303238308178571548L, 0, String.valueOf(runningEnterTransition));
        }
        runningEnterTransition.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
    }
}
