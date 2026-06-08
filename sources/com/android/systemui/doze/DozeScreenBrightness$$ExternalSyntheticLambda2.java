package com.android.systemui.doze;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeScreenBrightness$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ DozeScreenBrightness f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DozeScreenBrightness dozeScreenBrightness = this.f$0;
        dozeScreenBrightness.getClass();
        dozeScreenBrightness.mWallpaperSupportsAmbientMode = ((Boolean) obj).booleanValue();
    }
}
