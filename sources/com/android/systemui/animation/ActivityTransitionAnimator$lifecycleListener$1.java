package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityTransitionAnimator$lifecycleListener$1 implements ActivityTransitionAnimator.Listener {
    public /* synthetic */ ActivityTransitionAnimator this$0;

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
    public final void onTransitionAnimationCancelled() {
        Iterator it = new LinkedHashSet(this.this$0.listeners).iterator();
        while (it.hasNext()) {
            ((ActivityTransitionAnimator.Listener) it.next()).onTransitionAnimationCancelled();
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
    public final void onTransitionAnimationEnd() {
        Iterator it = new LinkedHashSet(this.this$0.listeners).iterator();
        while (it.hasNext()) {
            ((ActivityTransitionAnimator.Listener) it.next()).onTransitionAnimationEnd();
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
    public final void onTransitionAnimationProgress(float f) {
        Iterator it = new LinkedHashSet(this.this$0.listeners).iterator();
        while (it.hasNext()) {
            ((ActivityTransitionAnimator.Listener) it.next()).onTransitionAnimationProgress(f);
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
    public final void onTransitionAnimationStart() {
        Iterator it = new LinkedHashSet(this.this$0.listeners).iterator();
        while (it.hasNext()) {
            ((ActivityTransitionAnimator.Listener) it.next()).onTransitionAnimationStart();
        }
    }
}
