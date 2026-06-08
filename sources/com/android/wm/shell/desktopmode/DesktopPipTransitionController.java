package com.android.wm.shell.desktopmode;

import android.window.DesktopExperienceFlags;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopPipTransitionController {
    public DesktopTasksController desktopTasksController;
    public DesktopUserRepositories desktopUserRepositories;
    public PipDesktopState pipDesktopState;
    public ShellTaskOrganizer shellTaskOrganizer;

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopPipTransitionController", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopPipTransitionController", objArr);
        ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final int getDeskId(DesktopRepository desktopRepository, int i) {
        Integer activeDeskId = desktopRepository.getActiveDeskId(i);
        if (activeDeskId != null) {
            return activeDeskId.intValue();
        }
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() && !DesktopFirstUtilsKt.isDisplayDesktopFirst(this.pipDesktopState.rootTaskDisplayAreaOrganizer, i)) {
            logW("getDeskId: Active desk not found for display id %d", Integer.valueOf(i));
            return -1;
        }
        Integer defaultDeskId = desktopRepository.getDefaultDeskId(i);
        if (defaultDeskId != null) {
            return defaultDeskId.intValue();
        }
        throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "DesktopPipTransitionController: getDeskId: Expected a default desk to exist in display with id ").toString());
    }
}
