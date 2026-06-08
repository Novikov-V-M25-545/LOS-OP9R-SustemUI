package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1;
import com.android.systemui.kairos.internal.DerivedMapCheap;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateSelector$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ StateSelector f$1;
    public /* synthetic */ Object f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        NameData nameData = this.f$0;
        StateSelector stateSelector = this.f$1;
        Object obj2 = this.f$2;
        DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey = stateSelector.groupedChanges.impl.eventsForKey(obj2);
        String[] strArr = {"checkEquality"};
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
        Init init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos = stateSelector.upstream.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos();
        StateSelector$$ExternalSyntheticLambda1 stateSelector$$ExternalSyntheticLambda1 = new StateSelector$$ExternalSyntheticLambda1();
        stateSelector$$ExternalSyntheticLambda1.f$0 = obj2;
        VarHandle.storeStoreFence();
        return new StateImpl(nameData, demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey, new DerivedMapCheap(fullNameTag, init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos, stateSelector$$ExternalSyntheticLambda1));
    }
}
