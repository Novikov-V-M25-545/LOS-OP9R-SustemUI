package com.android.wm.shell.windowdecor;

import android.graphics.Rect;
import android.widget.ImageButton;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$runOnAppChipGlobalLayout$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopModeWindowDecoration f$0;

    public /* synthetic */ DesktopModeWindowDecoration$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        DesktopModeWindowDecoration desktopModeWindowDecoration = this.f$0;
        switch (i) {
            case 0:
                desktopModeWindowDecoration.closeManageWindowsMenu$2();
                break;
            case 1:
                desktopModeWindowDecoration.createOpenByDefaultDialog$2();
                break;
            case 2:
                AppHeaderViewHolder appHeaderViewHolderAsAppHeader = DesktopModeWindowDecoration.asAppHeader(desktopModeWindowDecoration.mWindowDecorViewHolder);
                if (appHeaderViewHolderAsAppHeader != null) {
                    Rect appChipLocationInWindow = appHeaderViewHolderAsAppHeader.getAppChipLocationInWindow();
                    Rect bounds = desktopModeWindowDecoration.mTaskInfo.configuration.windowConfiguration.getBounds();
                    int i2 = bounds.left;
                    int i3 = appChipLocationInWindow.left + i2;
                    int i4 = bounds.top;
                    desktopModeWindowDecoration.mWindowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.AppHeader(desktopModeWindowDecoration.mTaskInfo, desktopModeWindowDecoration.isHandleMenuActive(), new Rect(i3, appChipLocationInWindow.top + i4, i2 + appChipLocationInWindow.right, i4 + appChipLocationInWindow.bottom), desktopModeWindowDecoration.mHasGlobalFocus));
                }
                break;
            case 3:
                desktopModeWindowDecoration.createMaximizeMenu();
                break;
            case 4:
                desktopModeWindowDecoration.closeMaximizeMenu();
                break;
            case 5:
                desktopModeWindowDecoration.closeHandleMenu();
                break;
            case 6:
                desktopModeWindowDecoration.closeManageWindowsMenu$2();
                break;
            default:
                AppHeaderViewHolder appHeaderViewHolderAsAppHeader2 = DesktopModeWindowDecoration.asAppHeader(desktopModeWindowDecoration.mWindowDecorViewHolder);
                if (appHeaderViewHolderAsAppHeader2 != null) {
                    ImageButton imageButton = appHeaderViewHolderAsAppHeader2.maximizeWindowButton;
                    AppHeaderViewHolder$runOnAppChipGlobalLayout$1 appHeaderViewHolder$runOnAppChipGlobalLayout$1 = new AppHeaderViewHolder$runOnAppChipGlobalLayout$1(1);
                    appHeaderViewHolder$runOnAppChipGlobalLayout$1.$runnable = appHeaderViewHolderAsAppHeader2;
                    VarHandle.storeStoreFence();
                    imageButton.postDelayed(appHeaderViewHolder$runOnAppChipGlobalLayout$1, 250L);
                }
                break;
        }
        return unit;
    }
}
