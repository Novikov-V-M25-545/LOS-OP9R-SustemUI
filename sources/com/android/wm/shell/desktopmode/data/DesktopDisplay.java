package com.android.wm.shell.desktopmode.data;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopDisplay {
    public Integer activeDeskId;
    public final int displayId;
    public final Set orderedDesks = new LinkedHashSet();

    public DesktopDisplay(int i) {
        this.displayId = i;
    }
}
