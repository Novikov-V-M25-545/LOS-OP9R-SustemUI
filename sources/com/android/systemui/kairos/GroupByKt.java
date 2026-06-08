package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.DemuxImpl;
import com.android.systemui.kairos.internal.DemuxKt;
import com.android.systemui.kairos.internal.PullNodesKt$mapImpl$$inlined$EventsImplCheap$1;
import com.android.systemui.kairos.internal.store.HashMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class GroupByKt {
    public static final KeyedEvents groupByKey(EventsInit eventsInit, NameData nameData, Integer num) {
        NameData fullNameTag;
        GroupByKt$$ExternalSyntheticLambda0 groupByKt$$ExternalSyntheticLambda0 = new GroupByKt$$ExternalSyntheticLambda0();
        groupByKt$$ExternalSyntheticLambda0.f$0 = eventsInit;
        VarHandle.storeStoreFence();
        String[] strArr = {"toMapHolder"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        PullNodesKt$mapImpl$$inlined$EventsImplCheap$1 pullNodesKt$mapImpl$$inlined$EventsImplCheap$1 = new PullNodesKt$mapImpl$$inlined$EventsImplCheap$1();
        pullNodesKt$mapImpl$$inlined$EventsImplCheap$1.$upstream$inlined = groupByKt$$ExternalSyntheticLambda0;
        pullNodesKt$mapImpl$$inlined$EventsImplCheap$1.$nameData$inlined = fullNameTag;
        VarHandle.storeStoreFence();
        DemuxImpl DemuxImpl = DemuxKt.DemuxImpl(nameData, pullNodesKt$mapImpl$$inlined$EventsImplCheap$1, num, new HashMapK.Factory());
        KeyedEvents keyedEvents = new KeyedEvents();
        keyedEvents.impl = DemuxImpl;
        VarHandle.storeStoreFence();
        return keyedEvents;
    }
}
