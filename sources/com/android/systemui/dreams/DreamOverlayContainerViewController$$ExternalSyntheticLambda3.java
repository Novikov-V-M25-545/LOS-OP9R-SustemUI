package com.android.systemui.dreams;

import android.view.View;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamOverlayContainerViewController$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        float f = this.f$0;
        float f2 = this.f$1;
        View view = (View) obj;
        view.setAlpha(f);
        view.setTranslationY(f2);
    }
}
