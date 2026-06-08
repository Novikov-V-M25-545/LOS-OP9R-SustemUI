package com.android.systemui.navigationbar.gestural;

import com.android.internal.view.AppearanceRegion;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda17 {
    public /* synthetic */ EdgeBackGestureHandler f$0;
    public /* synthetic */ Executor f$1;

    public void customizeStatusBarAppearance(AppearanceRegion appearanceRegion) {
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        Executor executor = this.f$1;
        edgeBackGestureHandler.getClass();
        EdgeBackGestureHandler$$ExternalSyntheticLambda16 edgeBackGestureHandler$$ExternalSyntheticLambda16 = new EdgeBackGestureHandler$$ExternalSyntheticLambda16(1);
        edgeBackGestureHandler$$ExternalSyntheticLambda16.f$0 = edgeBackGestureHandler;
        edgeBackGestureHandler$$ExternalSyntheticLambda16.f$1 = appearanceRegion;
        VarHandle.storeStoreFence();
        executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda16);
    }
}
