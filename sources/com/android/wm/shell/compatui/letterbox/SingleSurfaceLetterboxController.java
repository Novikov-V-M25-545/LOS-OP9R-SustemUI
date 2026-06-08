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
public final class SingleSurfaceLetterboxController implements LetterboxController {
    public final LetterboxSurfaceBuilder letterboxBuilder;
    public final Map letterboxMap = new LinkedHashMap();

    public SingleSurfaceLetterboxController(LetterboxSurfaceBuilder letterboxSurfaceBuilder) {
        this.letterboxBuilder = letterboxSurfaceBuilder;
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        Map map = this.letterboxMap;
        int i = letterboxKey.taskId;
        Integer numValueOf = Integer.valueOf(i);
        SingleSurfaceLetterboxController$$ExternalSyntheticLambda0 singleSurfaceLetterboxController$$ExternalSyntheticLambda0 = new SingleSurfaceLetterboxController$$ExternalSyntheticLambda0();
        singleSurfaceLetterboxController$$ExternalSyntheticLambda0.f$0 = transaction;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, singleSurfaceLetterboxController$$ExternalSyntheticLambda0, null, 4);
        this.letterboxMap.remove(Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void dump() {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "%s: %s", new Object[]{"SingleSurfaceLetterboxController", String.valueOf(this.letterboxMap.keySet())});
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        Map map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.taskId);
        SingleSurfaceLetterboxController$$ExternalSyntheticLambda2 singleSurfaceLetterboxController$$ExternalSyntheticLambda2 = new SingleSurfaceLetterboxController$$ExternalSyntheticLambda2();
        singleSurfaceLetterboxController$$ExternalSyntheticLambda2.f$0 = transaction;
        singleSurfaceLetterboxController$$ExternalSyntheticLambda2.f$1 = rect;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, singleSurfaceLetterboxController$$ExternalSyntheticLambda2, null, 4);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        Map map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.taskId);
        SingleSurfaceLetterboxController$$ExternalSyntheticLambda3 singleSurfaceLetterboxController$$ExternalSyntheticLambda3 = new SingleSurfaceLetterboxController$$ExternalSyntheticLambda3();
        singleSurfaceLetterboxController$$ExternalSyntheticLambda3.f$0 = transaction;
        singleSurfaceLetterboxController$$ExternalSyntheticLambda3.f$1 = z;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, singleSurfaceLetterboxController$$ExternalSyntheticLambda3, null, 4);
    }
}
