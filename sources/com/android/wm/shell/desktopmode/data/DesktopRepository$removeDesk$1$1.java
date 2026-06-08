package com.android.wm.shell.desktopmode.data;

import com.android.wm.shell.desktopmode.data.DesktopRepository;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopRepository$removeDesk$1$1 implements Runnable {
    public /* synthetic */ boolean $canCreateDesks;
    public /* synthetic */ boolean $checkCanCreateDesksChanged;
    public /* synthetic */ boolean $couldCreateDesks;
    public /* synthetic */ Desk $desk;
    public /* synthetic */ DesktopRepository.DeskChangeListener $listener;
    public /* synthetic */ boolean $wasActive;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$wasActive) {
            DesktopRepository.DeskChangeListener deskChangeListener = this.$listener;
            Desk desk = this.$desk;
            deskChangeListener.onActiveDeskChanged(desk.displayId, -1, desk.deskId);
        }
        DesktopRepository.DeskChangeListener deskChangeListener2 = this.$listener;
        Desk desk2 = this.$desk;
        deskChangeListener2.onDeskRemoved(desk2.displayId, desk2.deskId);
        if (this.$checkCanCreateDesksChanged) {
            boolean z = this.$couldCreateDesks;
            boolean z2 = this.$canCreateDesks;
            if (z != z2) {
                this.$listener.onCanCreateDesksChanged(z2);
            }
        }
    }
}
