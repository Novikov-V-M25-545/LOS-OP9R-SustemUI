package com.android.wm.shell.desktopmode;

import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayTopologyGraph;
import android.util.SparseArray;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualIndicatorUpdateScheduler {
    public CoroutineScope bgScope;
    public DisplayController displayController;
    public DisplayTopologyGraph displayTopologyGraph;
    public VisualIndicatorUpdateScheduler$displayTopologyListener$1 displayTopologyListener;
    public HandlerContext mainDispatcher;
    public Rect previousBounds;
    public DesktopModeVisualIndicator.IndicatorType previousIndicatorType;
    public StandaloneCoroutine updateJob;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ VisualIndicatorUpdateScheduler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            VisualIndicatorUpdateScheduler visualIndicatorUpdateScheduler = this.this$0;
            visualIndicatorUpdateScheduler.displayController.addDisplayWindowListener(visualIndicatorUpdateScheduler.displayTopologyListener);
        }
    }

    public final boolean isCursorNearAdjacentDisplayEdge(float f, float f2, int i, int i2) {
        SparseArray displayNodes;
        DisplayTopologyGraph.DisplayNode displayNode;
        List adjacentEdges;
        Object next;
        DisplayTopologyGraph.DisplayNode displayNode2;
        DisplayLayout displayLayout;
        DisplayController displayController = this.displayController;
        DisplayTopologyGraph displayTopologyGraph = this.displayTopologyGraph;
        if (displayTopologyGraph == null || (displayNodes = displayTopologyGraph.getDisplayNodes()) == null || (displayNode = (DisplayTopologyGraph.DisplayNode) displayNodes.get(i)) == null || (adjacentEdges = displayNode.getAdjacentEdges()) == null) {
            return false;
        }
        Iterator it = adjacentEdges.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DisplayTopologyGraph.AdjacentEdge) next).getPosition() == i2) {
                break;
            }
        }
        DisplayTopologyGraph.AdjacentEdge adjacentEdge = (DisplayTopologyGraph.AdjacentEdge) next;
        if (adjacentEdge == null || (displayNode2 = adjacentEdge.getDisplayNode()) == null) {
            return false;
        }
        int displayId = displayNode2.getDisplayId();
        DisplayLayout displayLayout2 = displayController.getDisplayLayout(i);
        if (displayLayout2 == null || (displayLayout = displayController.getDisplayLayout(displayId)) == null) {
            return false;
        }
        RectF rectF = displayLayout2.mGlobalBoundsDp;
        RectF rectF2 = displayLayout.mGlobalBoundsDp;
        if (i2 == 1) {
            float fMax = Math.max(rectF.left, rectF2.left);
            float fMin = Math.min(rectF.right, rectF2.right);
            float fPxToDp = displayLayout2.pxToDp(Float.valueOf(f));
            if (fMax > fPxToDp || fPxToDp > fMin) {
                return false;
            }
        } else {
            float fMax2 = Math.max(rectF.top, rectF2.top);
            float fMin2 = Math.min(rectF.bottom, rectF2.bottom);
            float fPxToDp2 = displayLayout2.pxToDp(Float.valueOf(f2));
            if (fMax2 > fPxToDp2 || fPxToDp2 > fMin2) {
                return false;
            }
        }
        return true;
    }
}
