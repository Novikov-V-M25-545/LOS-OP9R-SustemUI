package com.android.systemui.communal.widgets;

import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.settings.UserTracker;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalAppWidgetHostStartable f$0;

    public /* synthetic */ CommunalAppWidgetHostStartable$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        CommunalAppWidgetHostStartable communalAppWidgetHostStartable = this.f$0;
        switch (i) {
            case 0:
                return (CommunalAppWidgetHost) communalAppWidgetHostStartable.appWidgetHostLazy.get();
            case 1:
                return (CommunalWidgetHost) communalAppWidgetHostStartable.communalWidgetHostLazy.get();
            case 2:
                return (CommunalInteractor) communalAppWidgetHostStartable.communalInteractorLazy.get();
            case 3:
                return (CommunalSettingsInteractor) communalAppWidgetHostStartable.communalSettingsInteractorLazy.get();
            case 4:
                return (KeyguardInteractor) communalAppWidgetHostStartable.keyguardInteractorLazy.get();
            case 5:
                return (UserTracker) communalAppWidgetHostStartable.userTrackerLazy.get();
            default:
                return (GlanceableHubWidgetManager) communalAppWidgetHostStartable.glanceableHubWidgetManagerLazy.get();
        }
    }
}
