package com.android.systemui.notifications.ui.composable;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ NotificationsPlaceholderViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zIsTransitioning;
        ContentScope contentScope = this.f$0;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$1;
        TransitionState transitionState = contentScope.getLayoutState().getTransitionState();
        ContentKey contentKey = (ContentKey) notificationsPlaceholderViewModel.quickSettingsShadeContentKey$delegate.getValue();
        if (transitionState instanceof TransitionState.Idle) {
            TransitionState.Idle idle = (TransitionState.Idle) transitionState;
            zIsTransitioning = Intrinsics.areEqual(idle.getCurrentScene(), Scenes.Lockscreen) && idle.getCurrentOverlays().isEmpty();
        } else {
            if (!(transitionState instanceof TransitionState.Transition)) {
                throw new NoWhenBranchMatchedException();
            }
            zIsTransitioning = ((TransitionState.Transition) transitionState).isTransitioning(contentKey, Scenes.Lockscreen);
        }
        return Boolean.valueOf(zIsTransitioning);
    }
}
