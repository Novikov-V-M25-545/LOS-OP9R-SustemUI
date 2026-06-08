package com.android.wm.shell.desktopmode.desktopfirst;

import android.app.WindowConfiguration;
import android.content.res.Configuration;
import android.window.DisplayAreaInfo;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DesktopFirstUtilsKt {
    public static final boolean isDisplayDesktopFirst(RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, int i) {
        Configuration configuration;
        WindowConfiguration windowConfiguration;
        DisplayAreaInfo displayAreaInfo = rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
        if (displayAreaInfo != null && (configuration = displayAreaInfo.configuration) != null && (windowConfiguration = configuration.windowConfiguration) != null) {
            return windowConfiguration.getWindowingMode() == 5;
        }
        ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "isDisplayDesktopFirst display=%d not found", new Object[]{Integer.valueOf(i)});
        return false;
    }
}
