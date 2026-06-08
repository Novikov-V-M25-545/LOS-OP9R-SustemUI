package com.android.systemui.qs.tiles.impl.saver.domain.interactor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DataSaverTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DataSaverTileDataInteractor f$0;
    public /* synthetic */ DataSaverTileDataInteractor$tileData$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DataSaverTileDataInteractor dataSaverTileDataInteractor = this.f$0;
        dataSaverTileDataInteractor.dataSaverController.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
