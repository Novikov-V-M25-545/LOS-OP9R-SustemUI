package com.android.wm.shell.windowdecor;

import android.graphics.Rect;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface TaskPositioner {
    void addDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener);

    void close();

    boolean isResizingOrAnimating();

    Rect onDragPositioningEnd(int i, float f, float f2);

    Rect onDragPositioningMove(int i, float f, float f2);

    Rect onDragPositioningStart(float f, float f2, int i, int i2, int i3);

    void removeDragEventListener(DesktopTilingWindowDecoration desktopTilingWindowDecoration);
}
