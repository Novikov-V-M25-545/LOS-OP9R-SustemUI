package com.android.wm.shell.desktopmode.multidesks;

import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RootTaskDesksOrganizer$warmUpDefaultDesk$2 implements DesksOrganizer.OnCreateCallback {
    public /* synthetic */ RootTaskDesksOrganizer this$0;

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer.OnCreateCallback
    public final void onCreated(int i) {
        RootTaskDesksOrganizer rootTaskDesksOrganizer = this.this$0;
        Object[] objArr = {Integer.valueOf(i)};
        rootTaskDesksOrganizer.getClass();
        RootTaskDesksOrganizer.logV("warmUpDefaultDesk created new desk root: %d", objArr);
    }
}
