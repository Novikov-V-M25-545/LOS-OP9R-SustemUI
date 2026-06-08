package com.android.wm.shell.bubbles;

import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ BubbleTransitions.ConvertFromBubble f$0;
    public /* synthetic */ TransitionInfo f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ Transitions.TransitionFinishCallback f$4;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleTransitions.ConvertFromBubble convertFromBubble = this.f$0;
        convertFromBubble.this$0.mTransitions.dispatchTransition(convertFromBubble.mTransition, this.f$1, this.f$2, this.f$3, this.f$4, null);
    }
}
