package com.android.wm.shell.desktopmode.desktopfirst;

import android.window.DisplayAreaInfo;
import com.android.systemui.desktop.DesktopFirstRepository;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopFirstListenerManager$rootTaskDisplayAreaListener$1 implements RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener {
    public /* synthetic */ DesktopFirstListenerManager this$0;

    @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
    public final void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo) {
        int i = displayAreaInfo.displayId;
        DesktopFirstListenerManager desktopFirstListenerManager = this.this$0;
        boolean zIsDisplayDesktopFirst = DesktopFirstUtilsKt.isDisplayDesktopFirst(desktopFirstListenerManager.rootTaskDisplayAreaOrganizer, i);
        desktopFirstListenerManager.notifiedIsDesktopFirstByDisplayId.put(Integer.valueOf(i), Boolean.valueOf(zIsDisplayDesktopFirst));
        Iterator it = desktopFirstListenerManager.listeners.iterator();
        while (it.hasNext()) {
            ((DesktopFirstRepository) it.next())._isDisplayDesktopFirst.put(Integer.valueOf(i), Boolean.valueOf(zIsDisplayDesktopFirst));
        }
    }

    @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
    public final void onDisplayAreaInfoChanged(DisplayAreaInfo displayAreaInfo) {
        int i = displayAreaInfo.displayId;
        DesktopFirstListenerManager desktopFirstListenerManager = this.this$0;
        boolean zIsDisplayDesktopFirst = DesktopFirstUtilsKt.isDisplayDesktopFirst(desktopFirstListenerManager.rootTaskDisplayAreaOrganizer, i);
        if (Intrinsics.areEqual(desktopFirstListenerManager.notifiedIsDesktopFirstByDisplayId.get(Integer.valueOf(i)), Boolean.valueOf(zIsDisplayDesktopFirst))) {
            return;
        }
        Iterator it = desktopFirstListenerManager.listeners.iterator();
        while (it.hasNext()) {
            ((DesktopFirstRepository) it.next())._isDisplayDesktopFirst.put(Integer.valueOf(i), Boolean.valueOf(zIsDisplayDesktopFirst));
        }
        desktopFirstListenerManager.notifiedIsDesktopFirstByDisplayId.put(Integer.valueOf(i), Boolean.valueOf(zIsDisplayDesktopFirst));
    }

    @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
    public final void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        this.this$0.notifiedIsDesktopFirstByDisplayId.remove(Integer.valueOf(displayAreaInfo.displayId));
    }
}
