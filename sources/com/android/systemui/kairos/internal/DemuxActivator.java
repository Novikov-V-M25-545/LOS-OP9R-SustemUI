package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DemuxActivator {
    public NameData nameData;
    public Integer numKeys;
    public MutableMapK.Factory storeFactory;
    public EventsImpl upstream;

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }
}
