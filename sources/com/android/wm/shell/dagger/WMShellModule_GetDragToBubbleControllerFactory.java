package com.android.wm.shell.dagger;

import android.content.Context;
import android.graphics.RectF;
import android.widget.FrameLayout;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.bar.DragToBubbleController;
import com.android.wm.shell.bubbles.bar.DragToBubbleController$createDragZoneChangedListener$1;
import com.android.wm.shell.shared.bubbles.ContextUtils;
import com.android.wm.shell.shared.bubbles.DragToBubblesZoneChangeListener;
import com.android.wm.shell.shared.bubbles.DropTargetManager;
import com.android.wm.shell.shared.bubbles.DropTargetView;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_GetDragToBubbleControllerFactory implements Provider {
    public static DragToBubbleController getDragToBubbleController(Context context, BubbleController bubbleController) {
        DragToBubbleController dragToBubbleController = new DragToBubbleController();
        dragToBubbleController.context = context;
        dragToBubbleController.bubbleController = bubbleController;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        dragToBubbleController.containerView = frameLayout;
        boolean zIsRtl = ContextUtils.isRtl(context);
        DragToBubbleController$createDragZoneChangedListener$1 dragToBubbleController$createDragZoneChangedListener$1 = new DragToBubbleController$createDragZoneChangedListener$1();
        dragToBubbleController$createDragZoneChangedListener$1.this$0 = dragToBubbleController;
        VarHandle.storeStoreFence();
        DragToBubblesZoneChangeListener dragToBubblesZoneChangeListener = new DragToBubblesZoneChangeListener();
        dragToBubblesZoneChangeListener.isRtl = zIsRtl;
        dragToBubblesZoneChangeListener.callback = dragToBubbleController$createDragZoneChangedListener$1;
        VarHandle.storeStoreFence();
        DropTargetManager dropTargetManager = new DropTargetManager();
        dropTargetManager.context = context;
        dropTargetManager.container = frameLayout;
        dropTargetManager.dragZoneChangedListener = dragToBubblesZoneChangeListener;
        dropTargetManager.dropTargetView = new DropTargetView(context);
        dropTargetManager.morphRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        frameLayout.isLayoutRtl();
        dropTargetManager.viewAnimatorsMap = new LinkedHashMap();
        VarHandle.storeStoreFence();
        dragToBubbleController.dropTargetManager = dropTargetManager;
        dragToBubbleController.createDragZoneFactory();
        VarHandle.storeStoreFence();
        return dragToBubbleController;
    }
}
