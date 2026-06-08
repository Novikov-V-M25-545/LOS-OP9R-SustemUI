package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DemuxImpl {
    public DemuxLifecycle dmux;
    public NameData nameData;

    public final DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 eventsForKey(Object obj) {
        DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 demuxImpl$eventsForKey$$inlined$EventsImplCheap$1 = new DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1();
        demuxImpl$eventsForKey$$inlined$EventsImplCheap$1.this$0 = this;
        demuxImpl$eventsForKey$$inlined$EventsImplCheap$1.$key$inlined = obj;
        VarHandle.storeStoreFence();
        return demuxImpl$eventsForKey$$inlined$EventsImplCheap$1;
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }
}
