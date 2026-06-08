package com.android.systemui.dreams;

import com.android.systemui.dreams.DreamOverlayStateController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamOverlayStateController$isLowLightActive$1 implements Consumer {
    public static final DreamOverlayStateController$isLowLightActive$1 INSTANCE = new DreamOverlayStateController$isLowLightActive$1();

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DreamOverlayStateController.Callback) obj).onExitLowLight();
    }
}
