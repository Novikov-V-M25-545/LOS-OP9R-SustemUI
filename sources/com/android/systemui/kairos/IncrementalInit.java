package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IncrementalInit extends Incremental {
    public final Init init;

    public IncrementalInit(Init init) {
        this.init = init;
    }

    @Override // com.android.systemui.kairos.State
    public final Init getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos() {
        return this.init;
    }
}
