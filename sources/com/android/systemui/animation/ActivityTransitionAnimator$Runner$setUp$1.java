package com.android.systemui.animation;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ActivityTransitionAnimator$Runner$setUp$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ActivityTransitionAnimator.Runner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityTransitionAnimator$Runner$setUp$1(ActivityTransitionAnimator.Runner runner, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = runner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return ActivityTransitionAnimator.Runner.access$setUp(this.this$0, null, this);
    }
}
