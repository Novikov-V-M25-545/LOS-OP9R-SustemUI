package com.android.wm.shell.protolog;

import com.android.internal.protolog.common.IProtoLogGroup;
import java.util.UUID;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public enum ShellProtoLogGroup implements IProtoLogGroup {
    WM_SHELL(true, true, true, "WindowManagerShell"),
    WM_SHELL_INIT(true, true, true, "WindowManagerShell"),
    WM_SHELL_TASK_ORG(true, true, true, "ShellTaskOrganizer"),
    WM_SHELL_TASK_ORG_NOISY(true, true, false, "ShellTaskOrganizer"),
    WM_SHELL_TRANSITIONS(true, true, true, "WindowManagerShell"),
    WM_SHELL_IME_CONTROLLER(true, true, false, "ShellIme"),
    WM_SHELL_RECENTS_TRANSITION(true, true, true, "ShellRecents"),
    WM_SHELL_DRAG_AND_DROP(true, true, true, "ShellDragAndDrop"),
    WM_SHELL_STARTING_WINDOW(true, true, false, "ShellStartingWindow"),
    WM_SHELL_REMOVE_STARTING_TRACKER(true, true, false, "ShellStartingWindow"),
    WM_SHELL_BACK_PREVIEW(true, true, true, "ShellBackPreview"),
    WM_SHELL_RECENT_TASKS(true, true, false, "WindowManagerShell"),
    WM_SHELL_TASK_OBSERVER(true, true, true, "WindowManagerShell"),
    WM_SHELL_PICTURE_IN_PICTURE(true, true, true, "WindowManagerShell"),
    WM_SHELL_SPLIT_SCREEN(true, true, true, "ShellSplitScreen"),
    WM_SHELL_SYSUI_EVENTS(true, true, false, "WindowManagerShell"),
    WM_SHELL_DESKTOP_MODE(true, true, true, "ShellDesktopMode"),
    WM_SHELL_WINDOW_DECORATION(true, true, true, "ShellWindowDecoration"),
    WM_SHELL_FLOATING_APPS(true, true, false, "WindowManagerShell"),
    WM_SHELL_FOLDABLE(true, true, false, "WindowManagerShell"),
    WM_SHELL_BUBBLES_NOISY(true, true, false, "Bubbles"),
    WM_SHELL_BUBBLES(true, true, true, "Bubbles"),
    WM_SHELL_COMPAT_UI(true, true, false, "CompatUi"),
    WM_SHELL_APP_COMPAT(true, true, true, "AppCompat"),
    WM_SHELL_APP_HANDLES(true, true, false, "AppHandles"),
    TEST_GROUP(true, true, false, "WindowManagerShellProtoLogTest");

    private final boolean mEnabled;
    private volatile boolean mLogToLogcat;
    private volatile boolean mLogToProto;
    private final String mTag;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Consts {
        public static final int START_ID = (int) (UUID.nameUUIDFromBytes(ShellProtoLogGroup.class.getName().getBytes()).getMostSignificantBits() % 2147483647L);
    }

    ShellProtoLogGroup(boolean z, boolean z2, boolean z3, String str) {
        this.mEnabled = z;
        this.mLogToProto = z2;
        this.mLogToLogcat = z3;
        this.mTag = str;
    }

    public int getId() {
        return ordinal() + Consts.START_ID;
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public boolean isLogToLogcat() {
        return this.mLogToLogcat;
    }

    public void setLogToLogcat(boolean z) {
        this.mLogToLogcat = z;
    }
}
