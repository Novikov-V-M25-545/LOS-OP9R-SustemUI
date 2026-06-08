package com.android.systemui.animation;

import android.window.RemoteTransition;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityTransitionAnimator$Runner$startAnimation$1 implements Runnable {
    public /* synthetic */ Object $delegate;
    public /* synthetic */ Object $performAnimation;
    public final /* synthetic */ int $r8$classId;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Function1) this.$performAnimation).invoke((ActivityTransitionAnimator.LegacyAnimationDelegate) this.$delegate);
                break;
            case 1:
                ((Function1) this.$performAnimation).invoke((ActivityTransitionAnimator.TransitionAnimationDelegate) this.$delegate);
                break;
            default:
                ActivityTransitionAnimator.TransitionRegister transitionRegister = (ActivityTransitionAnimator.TransitionRegister) this.$performAnimation;
                if (transitionRegister != null) {
                    transitionRegister.unregister$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib((RemoteTransition) this.$delegate);
                }
                break;
        }
    }
}
