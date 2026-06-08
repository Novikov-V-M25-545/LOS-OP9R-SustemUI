package com.android.keyguard.mediator;

import android.os.Handler;
import com.android.systemui.shade.display.PendingDisplayChangeController;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.util.concurrency.PendingTasksContainer;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenOnCoordinator {
    public final FoldAodAnimationController foldAodAnimationController;
    public final Set fullScreenLightRevealAnimations;
    public final PendingTasksContainer pendingTasks;

    public ScreenOnCoordinator(Optional optional, Handler handler, PendingDisplayChangeController pendingDisplayChangeController) {
        this.foldAodAnimationController = (FoldAodAnimationController) optional.map(ScreenOnCoordinator$foldAodAnimationController$1.INSTANCE).orElse(null);
        this.fullScreenLightRevealAnimations = (Set) optional.map(ScreenOnCoordinator$fullScreenLightRevealAnimations$1.INSTANCE).orElse(null);
        PendingTasksContainer pendingTasksContainer = new PendingTasksContainer();
        pendingTasksContainer.pendingTasksCount = new AtomicInteger(0);
        pendingTasksContainer.completionCallback = new AtomicReference();
        this.pendingTasks = pendingTasksContainer;
    }
}
