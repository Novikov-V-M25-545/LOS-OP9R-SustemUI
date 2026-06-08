package com.android.wm.shell.desktopmode;

import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultDragToDesktopTransitionHandler extends DragToDesktopTransitionHandler {

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DefaultDragToDesktopTransitionHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Supplier {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new SurfaceControl.Transaction();
        }
    }

    @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler
    public final DragToDesktopTransitionHandler.DragToDesktopLayers calculateStartDragLayersWithDesktop(TransitionInfo transitionInfo) {
        return new DragToDesktopTransitionHandler.DragToDesktopLayers(transitionInfo.getChanges().size(), transitionInfo.getChanges().size() * 2, transitionInfo.getChanges().size() * 3, transitionInfo.getChanges().size() * 3);
    }
}
