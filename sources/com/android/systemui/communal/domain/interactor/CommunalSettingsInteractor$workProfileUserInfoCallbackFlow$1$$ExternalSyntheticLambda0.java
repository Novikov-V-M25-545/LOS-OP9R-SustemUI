package com.android.systemui.communal.domain.interactor;

import com.android.systemui.settings.UserTrackerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CommunalSettingsInteractor f$0;
    public /* synthetic */ CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CommunalSettingsInteractor communalSettingsInteractor = this.f$0;
        ((UserTrackerImpl) communalSettingsInteractor.userTracker).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
