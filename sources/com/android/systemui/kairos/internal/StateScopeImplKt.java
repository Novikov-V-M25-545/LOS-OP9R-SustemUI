package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.EventsLoop;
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

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class StateScopeImplKt {
    public static final Events nextOnlyUnsafe(EventsInit eventsInit, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        if (eventsInit == EventsKt.emptyEvents) {
            return eventsInit;
        }
        EventsLoop eventsLoop = new EventsLoop();
        String[] strArr = {"switchOff"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag3 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag3;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        EventsInit eventsInitMapCheap = EventsKt.mapCheap(eventsLoop, fullNameTag, new StateScopeImpl$$ExternalSyntheticLambda0());
        String[] strArr2 = {"patches"};
        if (!z) {
            fullNameTag2 = fullNameTag3;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
        }
        StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1 stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1 = new StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1(1);
        stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1.$nameData$inlined = fullNameTag2;
        stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1.$turnOn$inlined = eventsInitMapCheap;
        VarHandle.storeStoreFence();
        StateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2 stateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2 = new StateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2();
        stateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2.$this_nextOnlyUnsafe$inlined = eventsInit;
        VarHandle.storeStoreFence();
        MuxLifecycle muxLifecycleSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, stateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2, new MuxDeferredKt$mergeNodes$switchNode$1(1, stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1), new SingletonMapK.Factory());
        String[] strArr3 = {"getResult"};
        if (z) {
            if (nameData instanceof NameTaggingDisabled) {
                fullNameTag3 = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
            }
        }
        eventsLoop.setLoopback(new EventsInit(new Init(nameData, new InitKt$constInit$1(new MuxDeferredKt$mergeNodes$$inlined$mapImpl$1(fullNameTag3, muxLifecycleSwitchDeferredImpl, 3)))));
        return eventsLoop;
    }
}
