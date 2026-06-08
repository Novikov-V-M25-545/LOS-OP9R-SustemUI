package com.android.systemui.clipboardoverlay;

import android.view.WindowInsets;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ ClipboardOverlayController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f$0.onInsetsChanged((WindowInsets) obj, ((Integer) obj2).intValue());
    }
}
