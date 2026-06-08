package com.android.wm.shell.desktopmode;

import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DesktopModeTransitionTypes {
    public static final boolean isExitDesktopModeTransition(int i) {
        return Arrays.asList(1105, 1106, 1107, 1108).contains(Integer.valueOf(i));
    }
}
