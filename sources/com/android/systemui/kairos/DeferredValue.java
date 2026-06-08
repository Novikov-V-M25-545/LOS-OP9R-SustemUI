package com.android.systemui.kairos;

import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeferredValue {
    public final Lazy unwrapped;

    public DeferredValue(Lazy lazy) {
        this.unwrapped = lazy;
    }
}
