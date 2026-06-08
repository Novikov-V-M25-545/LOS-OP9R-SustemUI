package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.unfold.domain.interactor.UnfoldTransitionInteractor;
import com.android.systemui.util.animation.data.repository.AnimationStatusRepositoryImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HideNotificationsInteractor {
    public final AnimationStatusRepositoryImpl animationsStatus;
    public final PowerInteractor powerInteractor;
    public final UnfoldTransitionInteractor unfoldTransitionInteractor;

    public HideNotificationsInteractor(UnfoldTransitionInteractor unfoldTransitionInteractor, ConfigurationInteractor configurationInteractor, AnimationStatusRepositoryImpl animationStatusRepositoryImpl, PowerInteractor powerInteractor) {
        this.unfoldTransitionInteractor = unfoldTransitionInteractor;
        this.animationsStatus = animationStatusRepositoryImpl;
        this.powerInteractor = powerInteractor;
    }
}
