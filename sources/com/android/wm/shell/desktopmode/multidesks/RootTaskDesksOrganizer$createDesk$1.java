package com.android.wm.shell.desktopmode.multidesks;

import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RootTaskDesksOrganizer$createDesk$1 implements DesksOrganizer.OnCreateCallback {
    public /* synthetic */ DesktopTasksController.C08591 $callback;
    public /* synthetic */ RootTaskDesksOrganizer.CreateDeskRequest $unassignedRequest;

    @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer.OnCreateCallback
    public final void onCreated(int i) {
        this.$unassignedRequest.onCreateCallback.onCreated(i);
        this.$callback.onCreated(i);
    }
}
