package com.android.wm.shell.desktopmode;

import android.util.EventLog;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.util.FrameworkStatsLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$logScreenOff$1 implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Integer num = (Integer) obj2;
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.SCREEN_OFF;
        ProtoLog.v(shellProtoLogGroup, "DesktopModeLogger: Logging session exit, session: %s deskId: %s reason: %s", new Object[]{num, (Integer) obj, "SCREEN_OFF"});
        FrameworkStatsLog.write(818, 2, 0, desktopModeEventLogger$Companion$ExitReason.getReason(), num.intValue());
        EventLog.writeEvent(38501, Integer.valueOf(desktopModeEventLogger$Companion$ExitReason.getReason()), num);
    }
}
