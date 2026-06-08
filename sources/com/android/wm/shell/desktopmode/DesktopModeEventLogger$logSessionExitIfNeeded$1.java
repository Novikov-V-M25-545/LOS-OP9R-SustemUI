package com.android.wm.shell.desktopmode;

import android.util.EventLog;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.util.FrameworkStatsLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$logSessionExitIfNeeded$1 implements BiConsumer {
    public /* synthetic */ DesktopModeEventLogger this$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Integer num = (Integer) obj;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason = (DesktopModeEventLogger$Companion$ExitReason) obj2;
        Object obj3 = this.this$0.deskToSessionId.get(num);
        if (obj3 == null) {
            obj3 = 0;
        }
        int iIntValue = ((Number) obj3).intValue();
        if (iIntValue != 0) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session exit, session: %s deskId: %s reason: %s", new Object[]{Integer.valueOf(iIntValue), num, desktopModeEventLogger$Companion$ExitReason.name()});
            FrameworkStatsLog.write(818, 2, 0, desktopModeEventLogger$Companion$ExitReason.getReason(), iIntValue);
            EventLog.writeEvent(38501, Integer.valueOf(desktopModeEventLogger$Companion$ExitReason.getReason()), Integer.valueOf(iIntValue));
        }
        this.this$0.deskToSessionId.remove(num);
    }
}
