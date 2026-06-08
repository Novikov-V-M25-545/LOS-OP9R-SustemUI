package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopMinimizationTransitionHandler$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DesktopMinimizationTransitionHandler f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ Transitions.TransitionFinishCallback f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DesktopMinimizationTransitionHandler desktopMinimizationTransitionHandler = this.f$0;
        List list = this.f$1;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$2;
        ShellExecutor shellExecutor = desktopMinimizationTransitionHandler.mainExecutor;
        DesktopMinimizationTransitionHandler$startAnimation$onAnimFinish$1$1 desktopMinimizationTransitionHandler$startAnimation$onAnimFinish$1$1 = new DesktopMinimizationTransitionHandler$startAnimation$onAnimFinish$1$1();
        desktopMinimizationTransitionHandler$startAnimation$onAnimFinish$1$1.$animations = list;
        desktopMinimizationTransitionHandler$startAnimation$onAnimFinish$1$1.$animator = (Animator) obj;
        desktopMinimizationTransitionHandler$startAnimation$onAnimFinish$1$1.$finishCallback = transitionFinishCallback;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(desktopMinimizationTransitionHandler$startAnimation$onAnimFinish$1$1);
        return Unit.INSTANCE;
    }
}
