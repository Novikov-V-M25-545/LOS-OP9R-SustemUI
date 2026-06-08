package com.android.wm.shell.startingsurface;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.function.IntSupplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplashscreenContentDrawer$$ExternalSyntheticLambda7 implements IntSupplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplashscreenContentDrawer f$0;
    public /* synthetic */ Object f$1;

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.estimateWindowBGColor((Drawable) this.f$1);
            default:
                SplashscreenContentDrawer splashscreenContentDrawer = this.f$0;
                return splashscreenContentDrawer.peekWindowBGColor((Context) this.f$1, splashscreenContentDrawer.mTmpAttrs);
        }
    }
}
