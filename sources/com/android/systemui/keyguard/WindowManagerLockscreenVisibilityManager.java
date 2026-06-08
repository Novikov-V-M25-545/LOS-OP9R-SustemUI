package com.android.systemui.keyguard;

import android.app.IActivityTaskManager;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor;
import com.android.systemui.keyguard.ui.binder.KeyguardSurfaceBehindParamsApplier;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import dagger.Lazy;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerLockscreenVisibilityManager {
    public final IActivityTaskManager activityTaskManagerService;
    public final Executor executor;
    public final KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor;
    public final KeyguardShowWhileAwakeInteractor keyguardShowWhileAwakeInteractor;
    public final KeyguardStateController keyguardStateController;
    public final KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindAnimator;
    public final LockPatternUtils lockPatternUtils;
    public final SelectedUserInteractor selectedUserInteractor;
    public final Executor uiBgExecutor;

    public WindowManagerLockscreenVisibilityManager(Executor executor, Executor executor2, IActivityTaskManager iActivityTaskManager, KeyguardStateController keyguardStateController, KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier, KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor, KeyguardTransitions keyguardTransitions, SelectedUserInteractor selectedUserInteractor, LockPatternUtils lockPatternUtils, KeyguardShowWhileAwakeInteractor keyguardShowWhileAwakeInteractor, Lazy lazy) {
        this.executor = executor;
        this.uiBgExecutor = executor2;
        this.activityTaskManagerService = iActivityTaskManager;
        this.keyguardStateController = keyguardStateController;
        this.keyguardSurfaceBehindAnimator = keyguardSurfaceBehindParamsApplier;
        this.keyguardDismissTransitionInteractor = keyguardDismissTransitionInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardShowWhileAwakeInteractor = keyguardShowWhileAwakeInteractor;
    }
}
