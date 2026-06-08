package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CombineKt {
    public static final StateInit combine(Iterable iterable, Function2 function2) {
        NameData fullNameTag;
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("Iterable<State>.combine"), "Iterable<State>.combine");
        String[] strArr = {"combineToList"};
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
        CombineKt$$ExternalSyntheticLambda2 combineKt$$ExternalSyntheticLambda2 = new CombineKt$$ExternalSyntheticLambda2();
        combineKt$$ExternalSyntheticLambda2.f$0 = iterable;
        combineKt$$ExternalSyntheticLambda2.f$1 = fullNameTag;
        VarHandle.storeStoreFence();
        return StateKt.map(new StateInit(new Init(fullNameTag, combineKt$$ExternalSyntheticLambda2)), nameData, function2);
    }

    public static final StateInit combine(State state, State state2, Function3 function3) {
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("combine2"), "combine2");
        CombineKt$$ExternalSyntheticLambda1 combineKt$$ExternalSyntheticLambda1 = new CombineKt$$ExternalSyntheticLambda1();
        combineKt$$ExternalSyntheticLambda1.f$0 = nameData;
        combineKt$$ExternalSyntheticLambda1.f$1 = state;
        combineKt$$ExternalSyntheticLambda1.f$2 = state2;
        combineKt$$ExternalSyntheticLambda1.f$3 = function3;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda1));
    }

    public static final StateInit combine(State state, State state2, State state3, Function4 function4) {
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("combine3"), "combine3");
        CombineKt$$ExternalSyntheticLambda0 combineKt$$ExternalSyntheticLambda0 = new CombineKt$$ExternalSyntheticLambda0();
        combineKt$$ExternalSyntheticLambda0.f$0 = nameData;
        combineKt$$ExternalSyntheticLambda0.f$1 = state;
        combineKt$$ExternalSyntheticLambda0.f$2 = state2;
        combineKt$$ExternalSyntheticLambda0.f$3 = state3;
        combineKt$$ExternalSyntheticLambda0.f$4 = function4;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda0));
    }

    public static final StateInit combine(State state, State state2, State state3, State state4, Function5 function5) {
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("combine4"), "combine4");
        CombineKt$$ExternalSyntheticLambda8 combineKt$$ExternalSyntheticLambda8 = new CombineKt$$ExternalSyntheticLambda8();
        combineKt$$ExternalSyntheticLambda8.f$0 = nameData;
        combineKt$$ExternalSyntheticLambda8.f$1 = state;
        combineKt$$ExternalSyntheticLambda8.f$2 = state2;
        combineKt$$ExternalSyntheticLambda8.f$3 = state3;
        combineKt$$ExternalSyntheticLambda8.f$4 = state4;
        combineKt$$ExternalSyntheticLambda8.f$5 = function5;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda8));
    }
}
