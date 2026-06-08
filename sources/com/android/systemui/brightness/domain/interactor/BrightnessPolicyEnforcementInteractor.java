package com.android.systemui.brightness.domain.interactor;

import com.android.systemui.brightness.data.repository.BrightnessPolicyRepositoryImpl;
import com.android.systemui.plugins.ActivityStarter;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BrightnessPolicyEnforcementInteractor {
    public final ActivityStarter activityStarter;
    public final Flow brightnessPolicyRestriction;

    public BrightnessPolicyEnforcementInteractor(BrightnessPolicyRepositoryImpl brightnessPolicyRepositoryImpl, ActivityStarter activityStarter) {
        this.activityStarter = activityStarter;
        this.brightnessPolicyRestriction = brightnessPolicyRepositoryImpl.restrictionPolicy;
    }
}
