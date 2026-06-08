package com.android.wm.shell.windowdecor.caption;

import android.content.Intent;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.windowdecor.DesktopHandleManageWindowsMenu;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppHandleController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppHandleController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        AppHandleController appHandleController = this.f$0;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                DesktopHandleManageWindowsMenu desktopHandleManageWindowsMenu = appHandleController.manageWindowsMenu;
                if (desktopHandleManageWindowsMenu != null) {
                    desktopHandleManageWindowsMenu.animateClose();
                }
                appHandleController.manageWindowsMenu = null;
                appHandleController.windowDecorationActions.onOpenInstance(appHandleController.taskInfo, iIntValue);
                return Unit.INSTANCE;
            default:
                appHandleController.windowDecorationActions.onOpenInBrowser((Intent) obj, appHandleController.taskInfo.taskId);
                appHandleController.appToWebRepository.onCapturedLinkUsed(appHandleController.taskInfo.taskId);
                boolean zIsTrue = DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_APP_TO_WEB_EDUCATION_INTEGRATION.isTrue();
                Unit unit = Unit.INSTANCE;
                if (zIsTrue) {
                    appHandleController.windowDecorHandleRepository._appToWebUsageFlow.tryEmit(unit);
                }
                return unit;
        }
    }
}
