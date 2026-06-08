package com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor;

import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SensorPrivacyToggleTileDataInteractor f$0;
    public /* synthetic */ SensorPrivacyToggleTileDataInteractor$tileData$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SensorPrivacyToggleTileDataInteractor sensorPrivacyToggleTileDataInteractor = this.f$0;
        ((IndividualSensorPrivacyControllerImpl) sensorPrivacyToggleTileDataInteractor.privacyController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
