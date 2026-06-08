package com.android.wm.shell.compatui.letterbox.animations;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxAnimationHandler$startAnimation$2$4 implements Runnable {
    public /* synthetic */ TransitionInfo $info;
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ SurfaceControl.Transaction $tx;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.$info.getChanges().iterator();
        while (it.hasNext()) {
            this.$tx.show(((TransitionInfo.Change) it.next()).getLeash()).apply();
        }
        this.$this_apply.start();
    }
}
