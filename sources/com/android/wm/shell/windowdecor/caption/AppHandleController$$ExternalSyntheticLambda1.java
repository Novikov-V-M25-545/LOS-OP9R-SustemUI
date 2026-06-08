package com.android.wm.shell.windowdecor.caption;

import com.android.wm.shell.windowdecor.DesktopHandleManageWindowsMenu;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppHandleController$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppHandleController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AppHandleController appHandleController = this.f$0;
        switch (i) {
            case 0:
                DesktopHandleManageWindowsMenu desktopHandleManageWindowsMenu = appHandleController.manageWindowsMenu;
                if (desktopHandleManageWindowsMenu != null) {
                    desktopHandleManageWindowsMenu.animateClose();
                }
                appHandleController.manageWindowsMenu = null;
                break;
            case 1:
                appHandleController.createOpenByDefaultDialog();
                break;
            case 2:
                appHandleController.closeHandleMenu$1();
                break;
            case 3:
                appHandleController.closeHandleMenu$1();
                break;
            default:
                appHandleController.closeHandleMenu$1();
                break;
        }
        return Unit.INSTANCE;
    }
}
