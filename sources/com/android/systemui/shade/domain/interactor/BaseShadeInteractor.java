package com.android.systemui.shade.domain.interactor;

import com.android.compose.animation.scene.TransitionKey;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface BaseShadeInteractor {
    static /* synthetic */ void collapseQuickSettingsShade$default(BaseShadeInteractor baseShadeInteractor, String str, TransitionKey transitionKey, int i) {
        if ((i & 2) != 0) {
            transitionKey = null;
        }
        baseShadeInteractor.collapseQuickSettingsShade(str, transitionKey, false);
    }

    void collapseEitherShade(String str, TransitionKey transitionKey);

    void collapseNotificationsShade(String str, TransitionKey transitionKey);

    void collapseQuickSettingsShade(String str, TransitionKey transitionKey, boolean z);

    void expandNotificationsShade(String str, TransitionKey transitionKey);

    void expandQuickSettingsShade(String str, TransitionKey transitionKey);

    StateFlow getAnyExpansion();

    StateFlow getQsExpansion();

    StateFlow getShadeExpansion();

    StateFlow isAnyExpanded();

    StateFlow isNotificationsExpanded();

    Flow isQsBypassingShade();

    StateFlow isQsExpanded();

    Flow isQsFullscreen();

    Flow isUserInteractingWithQs();

    Flow isUserInteractingWithShade();
}
