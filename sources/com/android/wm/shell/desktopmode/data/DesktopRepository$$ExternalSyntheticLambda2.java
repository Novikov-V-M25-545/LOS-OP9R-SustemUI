package com.android.wm.shell.desktopmode.data;

import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopRepository$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopRepository f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DesktopRepository desktopRepository = this.f$0;
                int i = this.f$1;
                int i2 = ((Desk) obj).deskId;
                DesktopRepository.logD("removeTaskFromDesk: deskId=%d, taskId=%d", Integer.valueOf(i2), Integer.valueOf(i));
                desktopRepository.boundsBeforeMaximizeByTaskId.remove(i);
                desktopRepository.boundsBeforeFullImmersiveByTaskId.remove(i);
                Desk desk = desktopRepository.desktopData.getDesk(i2);
                if (desk != null) {
                    if (desk.freeformTasksInZOrder.remove(Integer.valueOf(i))) {
                        desk.boundsByTaskId.remove(Integer.valueOf(i));
                        DesktopRepository.logD("Remaining freeform tasks in desk: %d, tasks: %s", Integer.valueOf(desk.deskId), CollectionsKt.joinToString$default(desk.freeformTasksInZOrder, ", ", "[", "]", null, 56));
                    }
                    desktopRepository.unminimizeTaskFromDesk(i2, i);
                    desktopRepository.setTaskInFullImmersiveStateInDesk(i2, i, false);
                    desktopRepository.removeActiveTaskFromDesk(i2, i, true);
                    desktopRepository.removeVisibleTaskFromDesk(i2, i);
                    if (!desk.transientDesk && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
                        if (DesktopExperienceFlags.REPOSITORY_BASED_PERSISTENCE.isTrue()) {
                            desktopRepository.updatePersistentRepository(desk.displayId);
                        } else {
                            desktopRepository.updatePersistentRepositoryForDesk(i2);
                        }
                    }
                }
                break;
            case 1:
                int i3 = this.f$1;
                Desk desk2 = (Desk) obj;
                if (desk2.closingTasks.remove(Integer.valueOf(i3))) {
                    DesktopRepository.logD("Removed closing task=%d deskId=%d", Integer.valueOf(i3), Integer.valueOf(desk2.deskId));
                }
                break;
            default:
                this.f$0.unminimizeTaskFromDesk(((Desk) obj).deskId, this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
