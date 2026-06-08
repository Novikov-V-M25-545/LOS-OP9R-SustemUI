package com.android.wm.shell.desktopmode.data;

import com.android.wm.shell.desktopmode.data.DesktopRepository;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopRepository$addVisibleTasksListener$2$1 implements Runnable {
    public /* synthetic */ int $displayId;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int $visibleTaskCount;
    public /* synthetic */ DesktopRepository.VisibleTasksListener $visibleTasksListener;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$visibleTasksListener.onTasksVisibilityChanged(this.$displayId, this.$visibleTaskCount);
                break;
            default:
                this.$visibleTasksListener.onTasksVisibilityChanged(this.$displayId, this.$visibleTaskCount);
                break;
        }
    }
}
