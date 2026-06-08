package com.android.wm.shell.shared.bubbles;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DragZone$Bubble {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Left extends DragZone$Bubble {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Right extends DragZone$Bubble {
    }

    public abstract DragZone$Bounds getBounds();

    public abstract DragZone$DropTargetRect getDropTarget();

    public abstract DragZone$DropTargetRect getSecondDropTarget();
}
