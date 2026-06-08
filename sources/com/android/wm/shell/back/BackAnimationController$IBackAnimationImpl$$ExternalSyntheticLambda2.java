package com.android.wm.shell.back;

import com.android.internal.view.AppearanceRegion;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda17;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ AppearanceRegion f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AppearanceRegion appearanceRegion = this.f$0;
        EdgeBackGestureHandler$$ExternalSyntheticLambda17 edgeBackGestureHandler$$ExternalSyntheticLambda17 = ((BackAnimationController) obj).mCustomizer;
        if (edgeBackGestureHandler$$ExternalSyntheticLambda17 != null) {
            edgeBackGestureHandler$$ExternalSyntheticLambda17.customizeStatusBarAppearance(appearanceRegion);
        }
    }
}
