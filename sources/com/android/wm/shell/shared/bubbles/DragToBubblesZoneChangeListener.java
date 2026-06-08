package com.android.wm.shell.shared.bubbles;

import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.bar.DragToBubbleController;
import com.android.wm.shell.bubbles.bar.DragToBubbleController$createDragZoneChangedListener$1;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragToBubblesZoneChangeListener {
    public DragToBubbleController$createDragZoneChangedListener$1 callback;
    public boolean isRtl;
    public BubbleBarLocation lastUpdateLocation;

    public final void processLocationUpdate(BubbleBarLocation bubbleBarLocation) {
        boolean z = this.isRtl;
        DragToBubbleController dragToBubbleController = this.callback.this$0;
        boolean z2 = this.lastUpdateLocation != null;
        dragToBubbleController.bubbleController.getClass();
        BubbleBarLocation.Companion companion = BubbleBarLocation.Companion;
        BubbleController bubbleController = dragToBubbleController.bubbleController;
        BubbleBarLocation bubbleBarLocation2 = BubbleBarLocation.DEFAULT;
        BubbleBarLocation.Companion companion2 = BubbleBarLocation.Companion;
        BubbleBarLocation bubbleBarLocation3 = this.lastUpdateLocation;
        companion2.getClass();
        boolean zIsDifferentSides = BubbleBarLocation.Companion.isDifferentSides(bubbleBarLocation3, bubbleBarLocation, z);
        BubbleBarLocation bubbleBarLocation4 = this.lastUpdateLocation;
        if ((bubbleBarLocation4 == null) != (bubbleBarLocation == null) || BubbleBarLocation.Companion.isDifferentSides(bubbleBarLocation4, bubbleBarLocation, z)) {
            bubbleController.getClass();
        }
        if (bubbleController.hasBubbles()) {
            if (bubbleBarLocation == null) {
                BubbleBarLocation bubbleBarLocation5 = this.lastUpdateLocation;
                if (bubbleBarLocation5 != null) {
                    dragToBubbleController.bubbleController.getClass();
                    BubbleBarLocation.Companion.isDifferentSides(bubbleBarLocation5, bubbleBarLocation2, z);
                }
            } else if ((!z2 || !zIsDifferentSides) && !z2) {
                BubbleBarLocation.Companion.isDifferentSides(bubbleBarLocation2, bubbleBarLocation, z);
            }
        }
        this.lastUpdateLocation = bubbleBarLocation;
    }
}
