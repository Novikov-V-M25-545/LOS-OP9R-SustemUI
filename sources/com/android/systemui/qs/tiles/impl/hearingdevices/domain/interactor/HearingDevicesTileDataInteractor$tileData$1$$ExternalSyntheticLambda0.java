package com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ HearingDevicesTileDataInteractor f$0;
    public /* synthetic */ HearingDevicesTileDataInteractor$tileData$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HearingDevicesTileDataInteractor hearingDevicesTileDataInteractor = this.f$0;
        hearingDevicesTileDataInteractor.bluetoothController.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
