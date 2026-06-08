package com.android.systemui.shade;

import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.commandline.Command;
import java.io.PrintWriter;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InstantExpandNotificationsCommand implements Command {
    public final ShadeInteractor shadeInteractor;

    public InstantExpandNotificationsCommand(ShadeInteractor shadeInteractor) {
        this.shadeInteractor = shadeInteractor;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public final void execute(PrintWriter printWriter, List list) {
        ((ShadeInteractorImpl) this.shadeInteractor).expandNotificationsShade("adb command", TransitionKeys.Instant);
        printWriter.println("Showing Notifications shade");
    }
}
