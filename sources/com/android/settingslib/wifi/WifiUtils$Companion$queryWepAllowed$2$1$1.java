package com.android.settingslib.wifi;

import java.util.function.Consumer;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WifiUtils$Companion$queryWepAllowed$2$1$1 implements Consumer {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.$continuation.resumeWith((Boolean) obj);
    }
}
