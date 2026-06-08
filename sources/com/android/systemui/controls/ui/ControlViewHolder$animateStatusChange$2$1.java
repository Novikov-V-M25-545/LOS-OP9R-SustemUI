package com.android.systemui.controls.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlViewHolder$animateStatusChange$2$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    public /* synthetic */ ControlViewHolder$animateStatusChange$2$1(int i, Object obj) {
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                ((ControlViewHolder) this.this$0).status.setAlpha(1.0f);
                ((ControlViewHolder) this.this$0).statusAnimator = null;
                break;
            case 1:
                ((ControlViewHolder) this.this$0).stateAnimator = null;
                break;
            default:
                ((Function0) this.this$0).invoke();
                break;
        }
    }
}
