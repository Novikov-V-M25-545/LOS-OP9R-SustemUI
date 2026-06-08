package com.android.wm.shell.desktopmode;

import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SpringDragToDesktopTransitionHandler$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SpringDragToDesktopTransitionHandler f$0;
    public /* synthetic */ DragToDesktopTransitionHandler.TransitionState f$1;
    public /* synthetic */ Transitions.TransitionFinishCallback f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SpringDragToDesktopTransitionHandler springDragToDesktopTransitionHandler = this.f$0;
        DragToDesktopTransitionHandler.TransitionState transitionState = this.f$1;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$2;
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = springDragToDesktopTransitionHandler.onTaskResizeAnimationListener;
        if (exclusionRegionListenerImpl == null) {
            exclusionRegionListenerImpl = null;
        }
        exclusionRegionListenerImpl.onAnimationEnd(transitionState.getDraggedTaskId());
        transitionFinishCallback.onTransitionFinished(null);
        springDragToDesktopTransitionHandler.transitionState = null;
        springDragToDesktopTransitionHandler.interactionJankMonitor.end(116);
        springDragToDesktopTransitionHandler.interactionJankMonitor.end(144);
        return Unit.INSTANCE;
    }
}
