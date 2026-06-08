package com.android.systemui.qs.panels.domain.startable;

import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSLargeSpecsCommand$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSLargeSpecsCommand f$0;

    public /* synthetic */ QSLargeSpecsCommand$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        QSLargeSpecsCommand qSLargeSpecsCommand = this.f$0;
        switch (i) {
            case 0:
                IconTilesInteractor iconTilesInteractor = qSLargeSpecsCommand.iconTilesInteractor;
                SetLargeTilesCommand setLargeTilesCommand = new SetLargeTilesCommand();
                setLargeTilesCommand.iconTilesInteractor = iconTilesInteractor;
                VarHandle.storeStoreFence();
                return setLargeTilesCommand;
            default:
                IconTilesInteractor iconTilesInteractor2 = qSLargeSpecsCommand.iconTilesInteractor;
                RestoreLargeTilesCommand restoreLargeTilesCommand = new RestoreLargeTilesCommand();
                restoreLargeTilesCommand.iconTilesInteractor = iconTilesInteractor2;
                VarHandle.storeStoreFence();
                return restoreLargeTilesCommand;
        }
    }
}
