package com.android.systemui.statusbar.layout;

import android.view.View;
import com.android.systemui.util.ListenerSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarBoundsProvider {
    public ListenerSet changeListeners;
    public View endSideContent;
    public boolean isStarted;
    public StatusBarBoundsProvider$layoutListener$1 layoutListener;
    public BoundsPair previousBounds;
    public View startSideContent;

    public final void start() {
        StatusBarBoundsProvider$layoutListener$1 statusBarBoundsProvider$layoutListener$1 = this.layoutListener;
        if (this.isStarted) {
            return;
        }
        this.isStarted = true;
        this.startSideContent.addOnLayoutChangeListener(statusBarBoundsProvider$layoutListener$1);
        this.endSideContent.addOnLayoutChangeListener(statusBarBoundsProvider$layoutListener$1);
    }
}
