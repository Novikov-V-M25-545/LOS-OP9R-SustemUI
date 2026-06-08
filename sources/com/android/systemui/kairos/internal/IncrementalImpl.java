package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IncrementalImpl extends StateImpl {
    public final EventsImpl patches;

    public IncrementalImpl(NameData nameData, EventsImpl eventsImpl, EventsImpl eventsImpl2, StateStore stateStore) {
        super(nameData, eventsImpl, stateStore);
        this.patches = eventsImpl2;
    }
}
