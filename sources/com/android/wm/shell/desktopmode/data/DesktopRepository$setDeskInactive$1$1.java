package com.android.wm.shell.desktopmode.data;

import com.android.wm.shell.desktopmode.data.DesktopRepository;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopRepository$setDeskInactive$1$1 implements Runnable {
    public /* synthetic */ int $deskId;
    public /* synthetic */ int $displayId;
    public /* synthetic */ DesktopRepository.DeskChangeListener $listener;
    public final /* synthetic */ int $r8$classId;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$listener.onActiveDeskChanged(this.$displayId, -1, this.$deskId);
                break;
            default:
                this.$listener.onDeskAdded(this.$displayId, this.$deskId);
                break;
        }
    }
}
