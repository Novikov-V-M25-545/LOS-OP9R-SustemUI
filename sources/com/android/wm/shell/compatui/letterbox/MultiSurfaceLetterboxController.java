package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiSurfaceLetterboxController implements LetterboxController {
    public final LetterboxSurfaceBuilder letterboxBuilder;
    public final Map letterboxMap = new LinkedHashMap();

    public MultiSurfaceLetterboxController(LetterboxSurfaceBuilder letterboxSurfaceBuilder) {
        this.letterboxBuilder = letterboxSurfaceBuilder;
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        Map map = this.letterboxMap;
        int i = letterboxKey.taskId;
        Integer numValueOf = Integer.valueOf(i);
        MultiSurfaceLetterboxController$$ExternalSyntheticLambda0 multiSurfaceLetterboxController$$ExternalSyntheticLambda0 = new MultiSurfaceLetterboxController$$ExternalSyntheticLambda0();
        multiSurfaceLetterboxController$$ExternalSyntheticLambda0.f$0 = this;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda0.f$1 = transaction;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, multiSurfaceLetterboxController$$ExternalSyntheticLambda0, null, 4);
        this.letterboxMap.remove(Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void dump() {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "%s: %s", new Object[]{"MultiSurfaceLetterboxController", String.valueOf(this.letterboxMap.keySet())});
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        Map map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.taskId);
        MultiSurfaceLetterboxController$$ExternalSyntheticLambda2 multiSurfaceLetterboxController$$ExternalSyntheticLambda2 = new MultiSurfaceLetterboxController$$ExternalSyntheticLambda2(1);
        multiSurfaceLetterboxController$$ExternalSyntheticLambda2.f$0 = this;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda2.f$1 = transaction;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda2.f$2 = rect;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda2.f$3 = rect2;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, multiSurfaceLetterboxController$$ExternalSyntheticLambda2, null, 4);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        Map map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.taskId);
        MultiSurfaceLetterboxController$$ExternalSyntheticLambda1 multiSurfaceLetterboxController$$ExternalSyntheticLambda1 = new MultiSurfaceLetterboxController$$ExternalSyntheticLambda1();
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$0 = this;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$1 = transaction;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$2 = z;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, multiSurfaceLetterboxController$$ExternalSyntheticLambda1, null, 4);
    }
}
