package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.DemuxKt;
import com.android.systemui.kairos.internal.FilterNodeKt$filterImpl$$inlined$filterPresentImpl$1;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FilterKt {
    public static final EventsInit filter(Events events, NameData nameData, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"toMaybe"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag2 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag2;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        FilterKt$filter$$inlined$filterImpl$1 filterKt$filter$$inlined$filterImpl$1 = new FilterKt$filter$$inlined$filterImpl$1();
        filterKt$filter$$inlined$filterImpl$1.$predicate$inlined = function2;
        VarHandle.storeStoreFence();
        FilterKt$filter$$inlined$filterImpl$2 filterKt$filter$$inlined$filterImpl$2 = new FilterKt$filter$$inlined$filterImpl$2();
        filterKt$filter$$inlined$filterImpl$2.$nameData$inlined = fullNameTag;
        filterKt$filter$$inlined$filterImpl$2.$transform$inlined = filterKt$filter$$inlined$filterImpl$1;
        filterKt$filter$$inlined$filterImpl$2.$this_filter$inlined = events;
        VarHandle.storeStoreFence();
        String[] strArr2 = {"toSingletonMap"};
        if (z) {
            if (nameData instanceof NameTaggingDisabled) {
                fullNameTag2 = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
            }
        }
        FilterNodeKt$filterImpl$$inlined$filterPresentImpl$1 filterNodeKt$filterImpl$$inlined$filterPresentImpl$1 = new FilterNodeKt$filterImpl$$inlined$filterPresentImpl$1();
        filterNodeKt$filterImpl$$inlined$filterPresentImpl$1.$nameData$inlined = fullNameTag2;
        filterNodeKt$filterImpl$$inlined$filterPresentImpl$1.$mapped$inlined = filterKt$filter$$inlined$filterImpl$2;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(DemuxKt.DemuxImpl(nameData, filterNodeKt$filterImpl$$inlined$filterPresentImpl$1, 1, new SingletonMapK.Factory()).eventsForKey(Unit.INSTANCE))));
    }

    public static final EventsInit filterNotNull(EventsInit eventsInit) {
        NameData fullNameTag;
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("Events.filterNotNull"), "Events.filterNotNull");
        String[] strArr = {"mapToMaybe"};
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
        return filterPresent(EventsKt.mapCheap(eventsInit, fullNameTag, new FilterKt$$ExternalSyntheticLambda0()), nameData);
    }

    public static final EventsInit filterPresent(EventsInit eventsInit, NameData nameData) {
        NameData fullNameTag;
        String[] strArr = {"toSingletonMap"};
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
        FilterKt$filterPresent$$inlined$filterPresentImpl$1 filterKt$filterPresent$$inlined$filterPresentImpl$1 = new FilterKt$filterPresent$$inlined$filterPresentImpl$1();
        filterKt$filterPresent$$inlined$filterPresentImpl$1.$nameData$inlined = fullNameTag;
        filterKt$filterPresent$$inlined$filterPresentImpl$1.$this_filterPresent$inlined = eventsInit;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(DemuxKt.DemuxImpl(nameData, filterKt$filterPresent$$inlined$filterPresentImpl$1, 1, new SingletonMapK.Factory()).eventsForKey(Unit.INSTANCE))));
    }
}
