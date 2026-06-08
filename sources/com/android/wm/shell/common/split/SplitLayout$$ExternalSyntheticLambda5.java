package com.android.wm.shell.common.split;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda5 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        OffscreenTouchZone offscreenTouchZone = (OffscreenTouchZone) obj;
        TouchInterceptLayer touchInterceptLayer = offscreenTouchZone.mInterceptLayer;
        if (touchInterceptLayer != null) {
            touchInterceptLayer.release();
            offscreenTouchZone.mInterceptLayer = null;
        }
    }
}
