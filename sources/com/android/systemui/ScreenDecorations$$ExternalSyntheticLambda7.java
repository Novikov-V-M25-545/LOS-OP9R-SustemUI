package com.android.systemui;

import android.graphics.Point;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda7 implements Consumer {
    public /* synthetic */ ScreenDecorations f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.onFaceSensorLocationChanged((Point) obj);
    }
}
