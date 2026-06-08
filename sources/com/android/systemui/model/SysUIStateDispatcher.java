package com.android.systemui.model;

import android.window.DesktopExperienceFlags;
import com.android.systemui.model.SysUiState;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SysUIStateDispatcher {
    public final CopyOnWriteArrayList listeners = new CopyOnWriteArrayList();

    public final void dispatchSysUIStateChange(int i, long j) {
        if (i != 0) {
            DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = ShadeWindowGoesAround.FLAG;
            if (!ShadeWindowGoesAround.FLAG.isTrue()) {
                return;
            }
        }
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((SysUiState.SysUiStateCallback) it.next()).onSystemUiStateChanged(i, j);
        }
    }
}
