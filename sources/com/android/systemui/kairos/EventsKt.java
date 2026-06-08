package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.InputNode;
import com.android.systemui.kairos.internal.InputsKt$activated$$inlined$EventsImplCheap$1;
import com.android.systemui.kairos.internal.PullNodesKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class EventsKt {
    public static final EmptyEvents emptyEvents = EmptyEvents.INSTANCE;

    public static final Init getInit(Events events) {
        if (events instanceof EmptyEvents) {
            return new Init(TaggingKt.toNameData(TaggingKt.nameTag("neverEvents"), "neverEvents"), new InitKt$constInit$1(PullNodesKt.neverImpl));
        }
        if (events instanceof EventsInit) {
            return ((EventsInit) events).init;
        }
        if (events instanceof EventsLoop) {
            return ((EventsLoop) events).init;
        }
        if (events instanceof CoalescingMutableEvents) {
            CoalescingMutableEvents coalescingMutableEvents = (CoalescingMutableEvents) events;
            NameData nameData = coalescingMutableEvents.nameData;
            InputNode inputNode = coalescingMutableEvents.impl;
            InputsKt$activated$$inlined$EventsImplCheap$1 inputsKt$activated$$inlined$EventsImplCheap$1 = new InputsKt$activated$$inlined$EventsImplCheap$1();
            inputsKt$activated$$inlined$EventsImplCheap$1.$this_activated$inlined = inputNode;
            VarHandle.storeStoreFence();
            return new Init(nameData, new InitKt$constInit$1(inputsKt$activated$$inlined$EventsImplCheap$1));
        }
        if (!(events instanceof MutableEvents)) {
            throw new NoWhenBranchMatchedException();
        }
        MutableEvents mutableEvents = (MutableEvents) events;
        NameData nameData2 = mutableEvents.nameData;
        InputNode inputNode2 = mutableEvents.impl;
        InputsKt$activated$$inlined$EventsImplCheap$1 inputsKt$activated$$inlined$EventsImplCheap$12 = new InputsKt$activated$$inlined$EventsImplCheap$1();
        inputsKt$activated$$inlined$EventsImplCheap$12.$this_activated$inlined = inputNode2;
        VarHandle.storeStoreFence();
        return new Init(nameData2, new InitKt$constInit$1(inputsKt$activated$$inlined$EventsImplCheap$12));
    }

    public static final EventsInit map(Events events, Function2 function2) {
        return map(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.map"), "Events.map"), function2);
    }

    public static final EventsInit mapCheap(Events events, Function2 function2) {
        return mapCheap(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapCheap"), "Events.mapCheap"), function2);
    }

    public static final EventsInit mapMaybe(Events events, NameData nameData, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"map"};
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
        return FilterKt.filterPresent(map(events, fullNameTag, function2), nameData);
    }

    public static final EventsInit mapNotNull(Events events, Function2 function2) {
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("Events.mapNotNull"), "Events.mapNotNull");
        EventsKt$$ExternalSyntheticLambda0 eventsKt$$ExternalSyntheticLambda0 = new EventsKt$$ExternalSyntheticLambda0(1);
        eventsKt$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        return mapMaybe(events, nameData, eventsKt$$ExternalSyntheticLambda0);
    }

    public static final EventsInit map(Events events, NameData nameData, Function2 function2) {
        NameData fullNameTag;
        EventsKt$$ExternalSyntheticLambda1 eventsKt$$ExternalSyntheticLambda1 = new EventsKt$$ExternalSyntheticLambda1(1);
        eventsKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        EventsKt$map$$inlined$mapImpl$1 eventsKt$map$$inlined$mapImpl$1 = new EventsKt$map$$inlined$mapImpl$1(0);
        eventsKt$map$$inlined$mapImpl$1.$nameData$inlined = nameData;
        eventsKt$map$$inlined$mapImpl$1.$transform$inlined = eventsKt$$ExternalSyntheticLambda1;
        eventsKt$map$$inlined$mapImpl$1.$this_map$inlined = events;
        VarHandle.storeStoreFence();
        String[] strArr = {"cached"};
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(eventsKt$map$$inlined$mapImpl$1, fullNameTag))));
    }

    public static final EventsInit mapCheap(Events events, NameData nameData, Function2 function2) {
        EventsKt$$ExternalSyntheticLambda1 eventsKt$$ExternalSyntheticLambda1 = new EventsKt$$ExternalSyntheticLambda1(0);
        eventsKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        EventsKt$map$$inlined$mapImpl$1 eventsKt$map$$inlined$mapImpl$1 = new EventsKt$map$$inlined$mapImpl$1(1);
        eventsKt$map$$inlined$mapImpl$1.$nameData$inlined = nameData;
        eventsKt$map$$inlined$mapImpl$1.$transform$inlined = eventsKt$$ExternalSyntheticLambda1;
        eventsKt$map$$inlined$mapImpl$1.$this_map$inlined = events;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(eventsKt$map$$inlined$mapImpl$1)));
    }
}
