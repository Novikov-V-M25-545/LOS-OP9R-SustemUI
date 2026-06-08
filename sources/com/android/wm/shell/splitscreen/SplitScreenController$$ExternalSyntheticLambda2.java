package com.android.wm.shell.splitscreen;

import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController f$0;

    public /* synthetic */ SplitScreenController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        SplitScreenController splitScreenController = this.f$0;
        switch (i) {
            case 0:
                ((WindowDecorViewModel) obj).setSplitScreenController(splitScreenController);
                break;
            default:
                DesktopTasksController desktopTasksController = (DesktopTasksController) obj;
                splitScreenController.getClass();
                desktopTasksController.splitScreenController = splitScreenController;
                desktopTasksController.dragToDesktopTransitionHandler.splitScreenController = splitScreenController;
                break;
        }
    }
}
