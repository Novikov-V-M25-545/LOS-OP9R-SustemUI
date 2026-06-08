package com.android.systemui.touch;

import com.android.systemui.touch.TouchInsetManager;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TouchInsetManager$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ TouchInsetManager f$0;
    public /* synthetic */ TouchInsetManager.TouchInsetSession f$1;
    public /* synthetic */ HashMap f$2;

    @Override // java.lang.Runnable
    public final void run() {
        TouchInsetManager touchInsetManager = this.f$0;
        TouchInsetManager.TouchInsetSession touchInsetSession = this.f$1;
        HashMap map = this.f$2;
        touchInsetManager.recycleRegions(touchInsetSession);
        touchInsetManager.mSessionRegions.put(touchInsetSession, map);
        touchInsetManager.updateTouchInsets();
    }
}
