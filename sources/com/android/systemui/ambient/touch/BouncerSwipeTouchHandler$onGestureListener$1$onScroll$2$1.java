package com.android.systemui.ambient.touch;

import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerSwipeTouchHandler$onGestureListener$1$onScroll$2$1 implements Runnable {
    public /* synthetic */ BouncerSwipeTouchHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((CentralSurfacesImpl) ((CentralSurfaces) this.this$0.centralSurfaces.get())).awakenDreams();
    }
}
