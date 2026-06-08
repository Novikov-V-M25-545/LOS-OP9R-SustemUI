package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.os.IBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CloseDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CloseDesktopTaskTransitionHandler f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ IBinder f$2;
    public /* synthetic */ Transitions.TransitionFinishCallback f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CloseDesktopTaskTransitionHandler closeDesktopTaskTransitionHandler = this.f$0;
        List list = this.f$1;
        IBinder iBinder = this.f$2;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$3;
        ShellExecutor shellExecutor = closeDesktopTaskTransitionHandler.mainExecutor;
        CloseDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1 closeDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1 = new CloseDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1();
        closeDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1.$animations = list;
        closeDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1.$animator = (Animator) obj;
        closeDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1.this$0 = closeDesktopTaskTransitionHandler;
        closeDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1.$transition = iBinder;
        closeDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1.$finishCallback = transitionFinishCallback;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(closeDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1);
        return Unit.INSTANCE;
    }
}
