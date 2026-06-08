package com.android.wm.shell.windowdecor.caption;

import android.content.Intent;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.windowdecor.DesktopHeaderManageWindowsMenu;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppHeaderController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppHeaderController f$0;

    public /* synthetic */ AppHeaderController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        AppHeaderController appHeaderController = this.f$0;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                DesktopHeaderManageWindowsMenu desktopHeaderManageWindowsMenu = appHeaderController.manageWindowsMenu;
                if (desktopHeaderManageWindowsMenu != null) {
                    desktopHeaderManageWindowsMenu.animateClose();
                }
                appHeaderController.manageWindowsMenu = null;
                appHeaderController.windowDecorationActions.onOpenInstance(appHeaderController.taskInfo, iIntValue);
                break;
            case 1:
                appHeaderController.windowDecorationActions.onOpenInBrowser((Intent) obj, appHeaderController.taskInfo.taskId);
                appHeaderController.appToWebRepository.onCapturedLinkUsed(appHeaderController.taskInfo.taskId);
                boolean zIsTrue = DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_APP_TO_WEB_EDUCATION_INTEGRATION.isTrue();
                Unit unit = Unit.INSTANCE;
                if (zIsTrue) {
                    appHeaderController.windowDecorCaptionRepository._appToWebUsageFlow.tryEmit(unit);
                }
                return unit;
            default:
                appHeaderController.isMaximizeMenuHovered = ((Boolean) obj).booleanValue();
                appHeaderController.onMaximizeHoverStateChanged();
                break;
        }
        return Unit.INSTANCE;
    }
}
