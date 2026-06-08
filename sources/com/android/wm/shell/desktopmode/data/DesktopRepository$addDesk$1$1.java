package com.android.wm.shell.desktopmode.data;

import com.android.wm.shell.desktopmode.data.DesktopRepository;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopRepository$addDesk$1$1 implements Runnable {
    public /* synthetic */ boolean $canCreateDesk;
    public /* synthetic */ boolean $couldCreateDesk;
    public /* synthetic */ int $deskId;
    public /* synthetic */ int $displayId;
    public /* synthetic */ DesktopRepository.DeskChangeListener $listener;

    @Override // java.lang.Runnable
    public final void run() {
        this.$listener.onDeskAdded(this.$displayId, this.$deskId);
        boolean z = this.$couldCreateDesk;
        boolean z2 = this.$canCreateDesk;
        if (z != z2) {
            this.$listener.onCanCreateDesksChanged(z2);
        }
    }
}
