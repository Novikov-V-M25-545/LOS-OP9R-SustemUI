package com.android.systemui.navigationbar.gestural;

import android.graphics.Region;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ EdgeBackGestureHandler.AnonymousClass1 f$0;
    public /* synthetic */ Region f$1;
    public /* synthetic */ Region f$2;

    @Override // java.lang.Runnable
    public final void run() {
        EdgeBackGestureHandler.AnonymousClass1 anonymousClass1 = this.f$0;
        Region region = this.f$1;
        Region region2 = this.f$2;
        EdgeBackGestureHandler.this.mExcludeRegion.set(region);
        Region region3 = EdgeBackGestureHandler.this.mUnrestrictedExcludeRegion;
        if (region2 != null) {
            region = region2;
        }
        region3.set(region);
    }
}
