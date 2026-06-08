package com.android.wm.shell.windowdecor.caption;

import android.graphics.Rect;
import android.widget.ImageButton;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.windowdecor.DesktopHeaderManageWindowsMenu;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$runOnAppChipGlobalLayout$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppHeaderController$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppHeaderController f$0;

    public /* synthetic */ AppHeaderController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        AppHeaderController appHeaderController = this.f$0;
        switch (i) {
            case 0:
                DesktopHeaderManageWindowsMenu desktopHeaderManageWindowsMenu = appHeaderController.manageWindowsMenu;
                if (desktopHeaderManageWindowsMenu != null) {
                    desktopHeaderManageWindowsMenu.animateClose();
                }
                appHeaderController.manageWindowsMenu = null;
                break;
            case 1:
                AppHeaderViewHolder appHeaderViewHolder = appHeaderController.viewHolder;
                AppHeaderViewHolder appHeaderViewHolder2 = appHeaderViewHolder != null ? appHeaderViewHolder : null;
                ImageButton imageButton = appHeaderViewHolder2.maximizeWindowButton;
                AppHeaderViewHolder$runOnAppChipGlobalLayout$1 appHeaderViewHolder$runOnAppChipGlobalLayout$1 = new AppHeaderViewHolder$runOnAppChipGlobalLayout$1(1);
                appHeaderViewHolder$runOnAppChipGlobalLayout$1.$runnable = appHeaderViewHolder2;
                VarHandle.storeStoreFence();
                imageButton.postDelayed(appHeaderViewHolder$runOnAppChipGlobalLayout$1, 250L);
                break;
            case 2:
                appHeaderController.createOpenByDefaultDialog$1();
                break;
            case 3:
                appHeaderController.closeHandleMenu$2();
                break;
            case 4:
                appHeaderController.closeHandleMenu$2();
                break;
            case 5:
                appHeaderController.closeHandleMenu$2();
                break;
            case 6:
                appHeaderController.closeMaximizeMenu$1();
                break;
            case 7:
                appHeaderController.closeMaximizeMenu$1();
                break;
            case 8:
                appHeaderController.createMaximizeMenu();
                break;
            default:
                AppHeaderViewHolder appHeaderViewHolder3 = appHeaderController.viewHolder;
                Rect appChipLocationInWindow = (appHeaderViewHolder3 != null ? appHeaderViewHolder3 : null).getAppChipLocationInWindow();
                Rect bounds = appHeaderController.taskInfo.configuration.windowConfiguration.getBounds();
                int i2 = bounds.left;
                int i3 = appChipLocationInWindow.left + i2;
                int i4 = bounds.top;
                appHeaderController.windowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.AppHeader(appHeaderController.taskInfo, appHeaderController.isHandleMenuActive(), new Rect(i3, appChipLocationInWindow.top + i4, i2 + appChipLocationInWindow.right, i4 + appChipLocationInWindow.bottom), appHeaderController.hasGlobalFocus));
                break;
        }
        return unit;
    }
}
