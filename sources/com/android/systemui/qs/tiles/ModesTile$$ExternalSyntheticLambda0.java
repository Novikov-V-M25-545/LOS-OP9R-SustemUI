package com.android.systemui.qs.tiles;

import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileUserActionInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModesTile$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ModesTile f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ModesTileUserActionInteractor modesTileUserActionInteractor = this.f$0.userActionInteractor;
        modesTileUserActionInteractor.qsTileIntentUserInputHandler.activityStarter.postStartActivityDismissingKeyguard(modesTileUserActionInteractor.longClickIntent, 0, null != null ? null.activityTransitionController(32, null, null, true) : null);
        return Unit.INSTANCE;
    }
}
