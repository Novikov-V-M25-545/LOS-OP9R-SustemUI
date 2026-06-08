package com.android.systemui.qs.panels.domain.startable;

import com.android.systemui.CoreStartable;
import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSLargeSpecsCommand implements CoreStartable {
    public final CommandRegistry commandRegistry;
    public final IconTilesInteractor iconTilesInteractor;

    public QSLargeSpecsCommand(CommandRegistry commandRegistry, IconTilesInteractor iconTilesInteractor) {
        this.commandRegistry = commandRegistry;
        this.iconTilesInteractor = iconTilesInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        QSLargeSpecsCommand$$ExternalSyntheticLambda0 qSLargeSpecsCommand$$ExternalSyntheticLambda0 = new QSLargeSpecsCommand$$ExternalSyntheticLambda0(0);
        qSLargeSpecsCommand$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        CommandRegistry commandRegistry = this.commandRegistry;
        commandRegistry.registerCommand("set-large-tiles", qSLargeSpecsCommand$$ExternalSyntheticLambda0);
        QSLargeSpecsCommand$$ExternalSyntheticLambda0 qSLargeSpecsCommand$$ExternalSyntheticLambda02 = new QSLargeSpecsCommand$$ExternalSyntheticLambda0(1);
        qSLargeSpecsCommand$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("restore-large-tiles", qSLargeSpecsCommand$$ExternalSyntheticLambda02);
    }
}
