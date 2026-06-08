package com.android.wm.shell.desktopmode;

import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda15 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopTasksController f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                DesktopTasksController desktopTasksController = this.f$0;
                int i = this.f$1;
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = desktopTasksController.snapEventHandler;
                if (desktopModeWindowDecorViewModel == null) {
                    desktopModeWindowDecorViewModel = null;
                }
                desktopModeWindowDecorViewModel.onDeskActivated(i);
                break;
            case 1:
                DesktopTasksController desktopTasksController2 = this.f$0;
                int i2 = this.f$1;
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel2 = desktopTasksController2.snapEventHandler;
                if (desktopModeWindowDecorViewModel2 == null) {
                    desktopModeWindowDecorViewModel2 = null;
                }
                desktopModeWindowDecorViewModel2.onDeskActivated(i2);
                break;
            case 2:
                DesktopTasksController desktopTasksController3 = this.f$0;
                int i3 = this.f$1;
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel3 = desktopTasksController3.snapEventHandler;
                if (desktopModeWindowDecorViewModel3 == null) {
                    desktopModeWindowDecorViewModel3 = null;
                }
                desktopModeWindowDecorViewModel3.onDeskRemoved(i3);
                break;
            default:
                DesktopTasksController desktopTasksController4 = this.f$0;
                int i4 = this.f$1;
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel4 = desktopTasksController4.snapEventHandler;
                if (desktopModeWindowDecorViewModel4 == null) {
                    desktopModeWindowDecorViewModel4 = null;
                }
                desktopModeWindowDecorViewModel4.onDeskRemoved(i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
