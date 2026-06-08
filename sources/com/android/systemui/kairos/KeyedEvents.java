package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.DemuxImpl;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.util.TaggingKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyedEvents {
    public DemuxImpl impl;

    public final EventsInit get(Object obj) {
        return new EventsInit(new Init(TaggingKt.toNameData(TaggingKt.nameTag("KeyedEvents.eventsForKey"), "KeyedEvents.eventsForKey"), new InitKt$constInit$1(this.impl.eventsForKey(obj))));
    }
}
