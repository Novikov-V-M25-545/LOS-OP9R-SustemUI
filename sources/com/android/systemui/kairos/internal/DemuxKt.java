package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.DemuxLifecycleState;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DemuxKt {
    public static final DemuxImpl DemuxImpl(NameData nameData, EventsImpl eventsImpl, Integer num, MutableMapK.Factory factory) {
        DemuxActivator demuxActivator = new DemuxActivator();
        demuxActivator.nameData = nameData;
        demuxActivator.numKeys = num;
        demuxActivator.upstream = eventsImpl;
        demuxActivator.storeFactory = factory;
        TaggingKt.forceInit(nameData);
        VarHandle.storeStoreFence();
        DemuxLifecycleState.Inactive inactive = new DemuxLifecycleState.Inactive(demuxActivator);
        DemuxLifecycle demuxLifecycle = new DemuxLifecycle();
        demuxLifecycle.nameData = nameData;
        demuxLifecycle.lifecycleState = inactive;
        TaggingKt.forceInit(nameData);
        VarHandle.storeStoreFence();
        DemuxImpl demuxImpl = new DemuxImpl();
        demuxImpl.nameData = nameData;
        demuxImpl.dmux = demuxLifecycle;
        VarHandle.storeStoreFence();
        return demuxImpl;
    }
}
