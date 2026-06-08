package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.multidesks.DeskTransition;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda23 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopTasksController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ DesktopTasksController$$ExternalSyntheticLambda23(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                DesktopTasksController desktopTasksController = this.f$0;
                int i2 = this.f$1;
                int i3 = this.f$2;
                int i4 = this.f$3;
                IBinder iBinder = (IBinder) obj;
                DesksTransitionObserver desksTransitionObserver = desktopTasksController.desksTransitionObserver;
                EmptySet emptySet = EmptySet.INSTANCE;
                DesktopDisplayEventHandler desktopDisplayEventHandler = desktopTasksController.onDeskRemovedListener;
                DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.DISPLAY_DISCONNECTED;
                DesktopTasksController$$ExternalSyntheticLambda15 desktopTasksController$$ExternalSyntheticLambda15 = new DesktopTasksController$$ExternalSyntheticLambda15(3);
                desktopTasksController$$ExternalSyntheticLambda15.f$0 = desktopTasksController;
                desktopTasksController$$ExternalSyntheticLambda15.f$1 = i4;
                VarHandle.storeStoreFence();
                desksTransitionObserver.addPendingTransition(new DeskTransition.RemoveDesk(iBinder, i2, i3, i4, emptySet, desktopDisplayEventHandler, desktopModeEventLogger$Companion$ExitReason, desktopTasksController$$ExternalSyntheticLambda15));
                desksTransitionObserver.addPendingTransition(new DeskTransition.RemoveDisplay(iBinder, i2, i3));
                break;
            case 1:
                DesktopTasksController desktopTasksController2 = this.f$0;
                int i5 = this.f$1;
                int i6 = this.f$2;
                int i7 = this.f$3;
                DesksTransitionObserver desksTransitionObserver2 = desktopTasksController2.desksTransitionObserver;
                EmptySet emptySet2 = EmptySet.INSTANCE;
                DesktopDisplayEventHandler desktopDisplayEventHandler2 = desktopTasksController2.onDeskRemovedListener;
                DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason2 = DesktopModeEventLogger$Companion$ExitReason.DISPLAY_DISCONNECTED;
                DesktopTasksController$$ExternalSyntheticLambda15 desktopTasksController$$ExternalSyntheticLambda152 = new DesktopTasksController$$ExternalSyntheticLambda15(2);
                desktopTasksController$$ExternalSyntheticLambda152.f$0 = desktopTasksController2;
                desktopTasksController$$ExternalSyntheticLambda152.f$1 = i7;
                VarHandle.storeStoreFence();
                desksTransitionObserver2.addPendingTransition(new DeskTransition.RemoveDesk((IBinder) obj, i5, i6, i7, emptySet2, desktopDisplayEventHandler2, desktopModeEventLogger$Companion$ExitReason2, desktopTasksController$$ExternalSyntheticLambda152));
                break;
            default:
                DesktopTasksController desktopTasksController3 = this.f$0;
                int i8 = this.f$1;
                int i9 = this.f$2;
                int i10 = this.f$3;
                IBinder iBinder2 = (IBinder) obj;
                DesksTransitionObserver desksTransitionObserver3 = desktopTasksController3.desksTransitionObserver;
                DisplayController.DisplayRecord displayRecord = (DisplayController.DisplayRecord) desktopTasksController3.displayController.mDisplays.get(i10);
                desksTransitionObserver3.addPendingTransition(new DeskTransition.ChangeDeskDisplay(iBinder2, i8, i9, i10, displayRecord != null ? displayRecord.mUniqueId : null));
                break;
        }
        return unit;
    }
}
