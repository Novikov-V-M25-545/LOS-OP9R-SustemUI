package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.util.MapPatchKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.WithPrev;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class IncrementalKt {
    public static Incremental asIncremental$default(StateInit stateInit) {
        boolean z = TaggingKt.TaggingEnabled;
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        if (z && !(nameTaggingDisabled instanceof NameTaggingDisabled)) {
            throw new NoWhenBranchMatchedException();
        }
        final int i = 0;
        StateInit map = StateKt.map(stateInit, nameTaggingDisabled, new Function2() { // from class: com.android.systemui.kairos.IncrementalKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        Map map2 = (Map) obj2;
                        return map2 instanceof HashMap ? (HashMap) map2 : new HashMap(map2);
                    default:
                        WithPrev withPrev = (WithPrev) obj2;
                        Map mapMapPatchFromFullDiff = MapPatchKt.mapPatchFromFullDiff((Map) withPrev.previousValue, (Map) withPrev.newValue);
                        if (mapMapPatchFromFullDiff.isEmpty()) {
                            return null;
                        }
                        return mapMapPatchFromFullDiff;
                }
            }
        });
        EventsInit eventsInitTransitions = StateKt.transitions(stateInit, TaggingKt.toNameData(TaggingKt.nameTag("State.transitions"), "State.transitions"));
        if (z && !(nameTaggingDisabled instanceof NameTaggingDisabled)) {
            throw new NoWhenBranchMatchedException();
        }
        final int i2 = 1;
        Function2 function2 = new Function2() { // from class: com.android.systemui.kairos.IncrementalKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        Map map2 = (Map) obj2;
                        return map2 instanceof HashMap ? (HashMap) map2 : new HashMap(map2);
                    default:
                        WithPrev withPrev = (WithPrev) obj2;
                        Map mapMapPatchFromFullDiff = MapPatchKt.mapPatchFromFullDiff((Map) withPrev.previousValue, (Map) withPrev.newValue);
                        if (mapMapPatchFromFullDiff.isEmpty()) {
                            return null;
                        }
                        return mapMapPatchFromFullDiff;
                }
            }
        };
        EventsKt$$ExternalSyntheticLambda0 eventsKt$$ExternalSyntheticLambda0 = new EventsKt$$ExternalSyntheticLambda0(i2);
        eventsKt$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        EventsInit eventsInitMapMaybe = EventsKt.mapMaybe(eventsInitTransitions, nameTaggingDisabled, eventsKt$$ExternalSyntheticLambda0);
        IncrementalKt$$ExternalSyntheticLambda0 incrementalKt$$ExternalSyntheticLambda0 = new IncrementalKt$$ExternalSyntheticLambda0(i2);
        incrementalKt$$ExternalSyntheticLambda0.f$1 = map;
        incrementalKt$$ExternalSyntheticLambda0.f$0 = nameTaggingDisabled;
        incrementalKt$$ExternalSyntheticLambda0.f$2 = eventsInitMapMaybe;
        VarHandle.storeStoreFence();
        return new IncrementalInit(new Init(nameTaggingDisabled, incrementalKt$$ExternalSyntheticLambda0));
    }

    public static final IncrementalInit mapValues(Incremental incremental, Function2 function2) {
        return mapValues(incremental, TaggingKt.toNameData(TaggingKt.nameTag("Incremental.mapValues"), "Incremental.mapValues"), function2);
    }

    public static final IncrementalInit mapValues(Incremental incremental, NameData nameData, Function2 function2) {
        IncrementalKt$$ExternalSyntheticLambda0 incrementalKt$$ExternalSyntheticLambda0 = new IncrementalKt$$ExternalSyntheticLambda0(0);
        incrementalKt$$ExternalSyntheticLambda0.f$0 = nameData;
        incrementalKt$$ExternalSyntheticLambda0.f$1 = incremental;
        incrementalKt$$ExternalSyntheticLambda0.f$2 = function2;
        VarHandle.storeStoreFence();
        return new IncrementalInit(new Init(nameData, incrementalKt$$ExternalSyntheticLambda0));
    }
}
