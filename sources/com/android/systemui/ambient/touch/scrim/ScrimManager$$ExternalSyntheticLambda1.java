package com.android.systemui.ambient.touch.scrim;

import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler;
import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$scrimManagerCallback$1;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrimManager$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ ScrimManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ScrimController scrimController = this.f$0.mCurrentController;
        BouncerSwipeTouchHandler bouncerSwipeTouchHandler = ((BouncerSwipeTouchHandler$scrimManagerCallback$1) obj).this$0;
        ScrimController scrimController2 = bouncerSwipeTouchHandler.currentScrimController;
        if (scrimController2 != null) {
            scrimController2.reset$1();
        }
        bouncerSwipeTouchHandler.currentScrimController = scrimController;
    }
}
