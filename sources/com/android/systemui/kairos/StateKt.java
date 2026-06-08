package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.StateImplKt;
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
public abstract class StateKt {
    public static final EventsInit changes(State state, NameData nameData) {
        StateKt$$ExternalSyntheticLambda2 stateKt$$ExternalSyntheticLambda2 = new StateKt$$ExternalSyntheticLambda2(1);
        stateKt$$ExternalSyntheticLambda2.f$0 = state;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, stateKt$$ExternalSyntheticLambda2));
    }

    public static final StateInit flatMap(State state, Function2 function2) {
        return flatMap(state, TaggingKt.toNameData(TaggingKt.nameTag("State.flatMap"), "State.flatMap"), function2);
    }

    public static final EventsInit getChanges(State state) {
        return changes(state, TaggingKt.toNameData(TaggingKt.nameTag("State.changes"), "State.changes"));
    }

    public static final StateInit map(State state, Function2 function2) {
        return map(state, TaggingKt.toNameData(TaggingKt.nameTag("State.map"), "State.map"), function2);
    }

    public static final StateInit stateOf(Object obj) {
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("stateOf"), "stateOf");
        return new StateInit(new Init(nameData, new InitKt$constInit$1(StateImplKt.constState(nameData, obj))));
    }

    public static final EventsInit transitions(State state, NameData nameData) {
        NameData fullNameTag;
        String[] strArr = {"changes"};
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
        EventsInit eventsInitChanges = changes(state, fullNameTag);
        StateKt$$ExternalSyntheticLambda3 stateKt$$ExternalSyntheticLambda3 = new StateKt$$ExternalSyntheticLambda3(3);
        stateKt$$ExternalSyntheticLambda3.f$0 = state;
        VarHandle.storeStoreFence();
        return EventsKt.map(eventsInitChanges, nameData, stateKt$$ExternalSyntheticLambda3);
    }

    public static final StateInit flatMap(State state, NameData nameData, Function2 function2) {
        StateKt$$ExternalSyntheticLambda0 stateKt$$ExternalSyntheticLambda0 = new StateKt$$ExternalSyntheticLambda0(1);
        stateKt$$ExternalSyntheticLambda0.f$0 = nameData;
        stateKt$$ExternalSyntheticLambda0.f$1 = state;
        stateKt$$ExternalSyntheticLambda0.f$2 = function2;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, stateKt$$ExternalSyntheticLambda0));
    }

    public static final StateInit map(State state, NameData nameData, Function2 function2) {
        StateKt$$ExternalSyntheticLambda0 stateKt$$ExternalSyntheticLambda0 = new StateKt$$ExternalSyntheticLambda0(0);
        stateKt$$ExternalSyntheticLambda0.f$0 = nameData;
        stateKt$$ExternalSyntheticLambda0.f$1 = state;
        stateKt$$ExternalSyntheticLambda0.f$2 = function2;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, stateKt$$ExternalSyntheticLambda0));
    }
}
