package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class ActivityTransitionAnimator$Runner$createDelegate$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ActivityTransitionAnimator.Runner runner = (ActivityTransitionAnimator.Runner) this.receiver;
        Executor executor = ActivityTransitionAnimator.this.mainExecutor;
        ActivityTransitionAnimator$Runner$dispose$1 activityTransitionAnimator$Runner$dispose$1 = new ActivityTransitionAnimator$Runner$dispose$1(0);
        activityTransitionAnimator$Runner$dispose$1.this$0 = runner;
        VarHandle.storeStoreFence();
        executor.execute(activityTransitionAnimator$Runner$dispose$1);
        return Unit.INSTANCE;
    }
}
