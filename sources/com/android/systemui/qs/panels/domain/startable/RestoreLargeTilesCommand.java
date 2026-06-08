package com.android.systemui.qs.panels.domain.startable;

import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.statusbar.commandline.Command;
import java.io.PrintWriter;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RestoreLargeTilesCommand implements Command {
    public IconTilesInteractor iconTilesInteractor;

    @Override // com.android.systemui.statusbar.commandline.Command
    public final void execute(PrintWriter printWriter, List list) {
        printWriter.println("Setting large specs to default");
        IconTilesInteractor iconTilesInteractor = this.iconTilesInteractor;
        iconTilesInteractor.preferencesInteractor.setLargeTilesSpecs(iconTilesInteractor.repo.defaultLargeTiles);
    }
}
