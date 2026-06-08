package com.android.wm.shell.bubbles.logging;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.logging.DebugLogger;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleProtoLog implements DebugLogger {
    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public final void d(String str, Object[] objArr) {
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public final void v(String str, Object[] objArr) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_BUBBLES, str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public final void w(String str, Object[] objArr) {
        ProtoLog.w(ShellProtoLogGroup.WM_SHELL_BUBBLES, str, Arrays.copyOf(objArr, objArr.length));
    }
}
