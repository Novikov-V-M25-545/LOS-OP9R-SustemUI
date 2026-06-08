package com.android.wm.shell.splitscreen;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StageCoordinatorAbstract implements DisplayController.OnDisplaysChangedListener, DisplayChangeController.OnDisplayChangingListener, Transitions.TransitionHandler, ShellTaskOrganizer.TaskListener {
    public abstract SplitScreenTransitions getSplitTransitions();

    public abstract void setSplitTransitions(SplitScreenTransitions splitScreenTransitions);
}
