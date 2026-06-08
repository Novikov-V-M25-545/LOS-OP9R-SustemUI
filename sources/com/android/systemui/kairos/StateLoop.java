package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.CompletableLazy;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.util.NameTaggingDisabled;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateLoop extends State {
    public CompletableLazy deferred;
    public Init init;
    public NameTaggingDisabled nameData;

    @Override // com.android.systemui.kairos.State
    public final Init getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos() {
        return this.init;
    }

    public final String toString() {
        return super.toString() + "[" + NameTaggingDisabled.INSTANCE + "]";
    }
}
