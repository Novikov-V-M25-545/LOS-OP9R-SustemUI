package com.android.systemui.communal.domain.interactor;

import com.android.systemui.settings.UserTrackerImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HubOnboardingInteractor {
    public CommunalPrefsInteractor communalPrefsInteractor;
    public Flow shouldShowHubOnboarding;

    public final void setHubOnboardingDismissed() {
        CommunalPrefsInteractor communalPrefsInteractor = this.communalPrefsInteractor;
        BuildersKt.launch$default(communalPrefsInteractor.bgScope, null, null, new CommunalPrefsInteractor$setHubOnboardingDismissed$1(communalPrefsInteractor, ((UserTrackerImpl) communalPrefsInteractor.userTracker).getUserInfo(), null), 3);
    }
}
