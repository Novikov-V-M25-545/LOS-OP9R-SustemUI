package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DemuxLifecycle {
    public volatile DemuxLifecycleState lifecycleState;
    public NameData nameData;

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }
}
