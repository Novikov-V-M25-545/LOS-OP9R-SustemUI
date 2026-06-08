package com.android.wm.shell.compatui.letterbox;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.suppliers.WindowSessionSupplier;
import com.android.wm.shell.compatui.letterbox.events.ReachabilityGestureListenerFactory;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxInputController implements LetterboxController {
    public final Context context;
    public final Handler handler;
    public final Map inputDetectorMap = new LinkedHashMap();
    public final LetterboxInputSurfaceBuilder inputSurfaceBuilder;
    public final ReachabilityGestureListenerFactory listenerFactory;
    public final WindowSessionSupplier windowSessionSupplier;

    public LetterboxInputController(Context context, Handler handler, LetterboxInputSurfaceBuilder letterboxInputSurfaceBuilder, ReachabilityGestureListenerFactory reachabilityGestureListenerFactory, WindowSessionSupplier windowSessionSupplier) {
        this.context = context;
        this.handler = handler;
        this.inputSurfaceBuilder = letterboxInputSurfaceBuilder;
        this.listenerFactory = reachabilityGestureListenerFactory;
        this.windowSessionSupplier = windowSessionSupplier;
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        Map map = this.inputDetectorMap;
        int i = letterboxKey.taskId;
        Integer numValueOf = Integer.valueOf(i);
        LetterboxInputController$$ExternalSyntheticLambda0 letterboxInputController$$ExternalSyntheticLambda0 = new LetterboxInputController$$ExternalSyntheticLambda0();
        letterboxInputController$$ExternalSyntheticLambda0.f$0 = transaction;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, letterboxInputController$$ExternalSyntheticLambda0, null, 4);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void dump() {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "%s: %s", new Object[]{"LetterboxInputController", String.valueOf(this.inputDetectorMap.keySet())});
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        Map map = this.inputDetectorMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.taskId);
        LetterboxInputController$$ExternalSyntheticLambda1 letterboxInputController$$ExternalSyntheticLambda1 = new LetterboxInputController$$ExternalSyntheticLambda1();
        letterboxInputController$$ExternalSyntheticLambda1.f$0 = transaction;
        letterboxInputController$$ExternalSyntheticLambda1.f$1 = rect;
        letterboxInputController$$ExternalSyntheticLambda1.f$2 = rect2;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, letterboxInputController$$ExternalSyntheticLambda1, null, 4);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        Map map = this.inputDetectorMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.taskId);
        LetterboxInputController$$ExternalSyntheticLambda3 letterboxInputController$$ExternalSyntheticLambda3 = new LetterboxInputController$$ExternalSyntheticLambda3();
        letterboxInputController$$ExternalSyntheticLambda3.f$0 = transaction;
        letterboxInputController$$ExternalSyntheticLambda3.f$1 = z;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, letterboxInputController$$ExternalSyntheticLambda3, null, 4);
    }
}
