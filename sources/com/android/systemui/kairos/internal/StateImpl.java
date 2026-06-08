package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class StateImpl {
    public final EventsImpl changes;
    public final NameData nameData;
    public final StateStore store;

    public StateImpl(NameData nameData, EventsImpl eventsImpl, StateStore stateStore) {
        this.nameData = nameData;
        this.changes = eventsImpl;
        this.store = stateStore;
        TaggingKt.forceInit(nameData);
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(getClass()).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
