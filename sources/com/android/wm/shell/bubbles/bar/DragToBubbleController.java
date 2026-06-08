package com.android.wm.shell.bubbles.bar;

import android.content.Context;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.shared.bubbles.DeviceConfig;
import com.android.wm.shell.shared.bubbles.DragZoneFactory;
import com.android.wm.shell.shared.bubbles.DropTargetManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragToBubbleController implements DragAndDropController.DragAndDropListener {
    public BubbleController bubbleController;
    public FrameLayout containerView;
    public Context context;
    public DropTargetManager dropTargetManager;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.bar.DragToBubbleController$createDragZoneFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();
        public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1();
    }

    public final DragZoneFactory createDragZoneFactory() {
        Context context = this.context;
        Object systemService = context.getSystemService((Class<Object>) WindowManager.class);
        systemService.getClass();
        return new DragZoneFactory(this.context, DeviceConfig.Companion.create(context, (WindowManager) systemService), AnonymousClass1.INSTANCE, AnonymousClass1.INSTANCE$1, new AnonymousClass1());
    }

    @Override // com.android.wm.shell.draganddrop.DragAndDropController.DragAndDropListener
    public final void onConfigurationChanged() {
        createDragZoneFactory();
    }

    @Override // com.android.wm.shell.draganddrop.DragAndDropController.DragAndDropListener
    public final void onDragEnded() {
        this.dropTargetManager.getClass();
    }

    public static /* synthetic */ void getDragZoneFactory$annotations() {
    }

    public static /* synthetic */ void getDropTargetManager$annotations() {
    }

    public static /* synthetic */ void isDropHandled$annotations() {
    }

    @Override // com.android.wm.shell.draganddrop.DragAndDropController.DragAndDropListener
    public final void onDragStarted() {
    }
}
