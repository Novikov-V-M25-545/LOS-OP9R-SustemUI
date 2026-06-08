package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.Context;
import android.util.SparseArray;
import android.widget.Toast;
import com.android.wm.shell.R;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopTasksController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DesktopTasksController$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                DesktopTasksController desktopTasksController = this.f$0;
                Integer num = (Integer) this.f$1;
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = desktopTasksController.snapEventHandler;
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel2 = desktopModeWindowDecorViewModel != null ? desktopModeWindowDecorViewModel : null;
                int iIntValue = num.intValue();
                DesktopTilingDecorViewModel desktopTilingDecorViewModel = desktopModeWindowDecorViewModel2.mDesktopTilingDecorViewModel;
                SparseArray sparseArray = (SparseArray) desktopTilingDecorViewModel.tilingHandlerByUserAndDeskId.get(desktopTilingDecorViewModel.currentUserId);
                if (sparseArray != null && (desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) sparseArray.get(iIntValue)) != null) {
                    desktopTilingWindowDecoration.hideDividerBar();
                }
                break;
            case 1:
                DesktopTasksController desktopTasksController2 = this.f$0;
                Integer num2 = (Integer) this.f$1;
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel3 = desktopTasksController2.snapEventHandler;
                (desktopModeWindowDecorViewModel3 != null ? desktopModeWindowDecorViewModel3 : null).onDeskRemoved(num2.intValue());
                break;
            default:
                DesktopTasksController desktopTasksController3 = this.f$0;
                Context displayContext = desktopTasksController3.displayController.getDisplayContext(((ActivityManager.RunningTaskInfo) this.f$1).displayId);
                if (displayContext == null) {
                    displayContext = desktopTasksController3.context;
                }
                Toast.makeText(displayContext, R.string.desktop_mode_non_resizable_snap_text, 0).show();
                break;
        }
        return unit;
    }
}
