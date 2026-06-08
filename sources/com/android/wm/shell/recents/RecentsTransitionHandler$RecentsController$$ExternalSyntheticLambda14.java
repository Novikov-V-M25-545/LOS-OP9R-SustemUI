package com.android.wm.shell.recents;

import android.graphics.Color;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda14 implements Consumer {
    public /* synthetic */ RecentsTransitionHandler.RecentsController f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        RecentsTransitionHandler.RecentsController recentsController = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        int i = this.f$2;
        SurfaceControl surfaceControl = (SurfaceControl) obj;
        if (RecentsTransitionHandler.this.mBackgroundColor == null) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 812426231714299700L, 1, Long.valueOf(i));
        }
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("recents_background").setColorLayer().setOpaque(true).setParent(surfaceControl).build();
        Color color = RecentsTransitionHandler.this.mBackgroundColor;
        transaction.setColor(surfaceControlBuild, new float[]{color.red(), color.green(), color.blue()});
        transaction.setLayer(surfaceControlBuild, i);
        transaction.setAlpha(surfaceControlBuild, 1.0f);
        transaction.show(surfaceControlBuild);
    }
}
