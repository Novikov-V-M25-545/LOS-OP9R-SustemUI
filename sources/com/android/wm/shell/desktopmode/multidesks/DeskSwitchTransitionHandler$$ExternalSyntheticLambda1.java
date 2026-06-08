package com.android.wm.shell.desktopmode.multidesks;

import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DeskSwitchTransitionHandler$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Ref$IntRef f$0;
    public /* synthetic */ DeskSwitchTransitionHandler f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ Transitions.TransitionFinishCallback f$3;
    public /* synthetic */ DeskSwitchTransitionHandler.DeskSwitchChanges f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Ref$IntRef ref$IntRef = this.f$0;
        SurfaceControl.Transaction transaction = this.f$2;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$3;
        DeskSwitchTransitionHandler.DeskSwitchChanges deskSwitchChanges = this.f$4;
        int i = ref$IntRef.element - 1;
        ref$IntRef.element = i;
        if (i <= 0) {
            DeskSwitchTransitionHandler.logD$7("All animations finished, finishing transition", new Object[0]);
            Iterator it = deskSwitchChanges.fromDeskTasks.iterator();
            while (it.hasNext()) {
                transaction.setAlpha(((TransitionInfo.Change) it.next()).getLeash(), 0.0f);
            }
            Iterator it2 = deskSwitchChanges.toDeskTasks.iterator();
            while (it2.hasNext()) {
                transaction.setAlpha(((TransitionInfo.Change) it2.next()).getLeash(), 1.0f);
            }
            transitionFinishCallback.onTransitionFinished(null);
        }
        return Unit.INSTANCE;
    }
}
