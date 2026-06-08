package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.DemuxKt;
import com.android.systemui.kairos.internal.DerivedFlatten;
import com.android.systemui.kairos.internal.DerivedMapCheap;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.MuxLifecycle;
import com.android.systemui.kairos.internal.MuxPromptKt;
import com.android.systemui.kairos.internal.MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1;
import com.android.systemui.kairos.internal.MuxPromptKt$switchPromptImplSingle$switchPromptImpl$2;
import com.android.systemui.kairos.internal.PullNodesKt;
import com.android.systemui.kairos.internal.PullNodesKt$cached$$inlined$EventsImplCheap$1;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.internal.StateImplKt;
import com.android.systemui.kairos.internal.StateImplKt$$ExternalSyntheticLambda10;
import com.android.systemui.kairos.internal.StateImplKt$$ExternalSyntheticLambda3;
import com.android.systemui.kairos.internal.StateImplKt$$ExternalSyntheticLambda6;
import com.android.systemui.kairos.internal.StateImplKt$$ExternalSyntheticLambda7;
import com.android.systemui.kairos.internal.StateImplKt$distinctChanges$$inlined$filterPresentImpl$1;
import com.android.systemui.kairos.internal.StateImplKt$distinctChanges$newValues$1;
import com.android.systemui.kairos.internal.StateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$2;
import com.android.systemui.kairos.internal.StateImplKt$zipStates$$inlined$mapImpl$1;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ Function2 f$2;

    public /* synthetic */ StateKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        NameData fullNameTag6;
        NameData fullNameTag7;
        NameData fullNameTag8;
        int i = this.$r8$classId;
        NameData fullNameTag9 = NameTaggingDisabled.INSTANCE;
        int i2 = 2;
        int i3 = 1;
        switch (i) {
            case 0:
                NameData nameData = this.f$0;
                State state = this.f$1;
                Function2 function2 = this.f$2;
                StateKt$$ExternalSyntheticLambda2 stateKt$$ExternalSyntheticLambda2 = new StateKt$$ExternalSyntheticLambda2(2);
                stateKt$$ExternalSyntheticLambda2.f$0 = state;
                VarHandle.storeStoreFence();
                StateKt$$ExternalSyntheticLambda3 stateKt$$ExternalSyntheticLambda3 = new StateKt$$ExternalSyntheticLambda3(2);
                stateKt$$ExternalSyntheticLambda3.f$0 = function2;
                VarHandle.storeStoreFence();
                return StateImplKt.mapStateImpl(nameData, stateKt$$ExternalSyntheticLambda2, stateKt$$ExternalSyntheticLambda3);
            case 1:
                NameData nameData2 = this.f$0;
                State state2 = this.f$1;
                Function2 function22 = this.f$2;
                StateKt$$ExternalSyntheticLambda2 stateKt$$ExternalSyntheticLambda22 = new StateKt$$ExternalSyntheticLambda2(0);
                stateKt$$ExternalSyntheticLambda22.f$0 = state2;
                VarHandle.storeStoreFence();
                StateKt$$ExternalSyntheticLambda3 stateKt$$ExternalSyntheticLambda32 = new StateKt$$ExternalSyntheticLambda3(0);
                stateKt$$ExternalSyntheticLambda32.f$0 = function22;
                VarHandle.storeStoreFence();
                String[] strArr = {"mapStatePreFlatten"};
                boolean z = TaggingKt.TaggingEnabled;
                if (!z) {
                    fullNameTag = fullNameTag9;
                } else if (nameData2 instanceof NameTaggingDisabled) {
                    fullNameTag = nameData2;
                } else {
                    if (!(nameData2 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr)), ((FullNameTag) nameData2).operatorName);
                }
                StateImpl stateImplMapStateImpl = StateImplKt.mapStateImpl(fullNameTag, stateKt$$ExternalSyntheticLambda22, stateKt$$ExternalSyntheticLambda32);
                StateImplKt$$ExternalSyntheticLambda6 stateImplKt$$ExternalSyntheticLambda6 = new StateImplKt$$ExternalSyntheticLambda6(i2);
                stateImplKt$$ExternalSyntheticLambda6.f$0 = stateImplMapStateImpl;
                VarHandle.storeStoreFence();
                String[] strArr2 = {"switchEvents"};
                if (!z) {
                    fullNameTag2 = fullNameTag9;
                } else if (nameData2 instanceof NameTaggingDisabled) {
                    fullNameTag2 = nameData2;
                } else {
                    if (!(nameData2 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr2)), ((FullNameTag) nameData2).operatorName);
                }
                StateImplKt$$ExternalSyntheticLambda7 stateImplKt$$ExternalSyntheticLambda7 = new StateImplKt$$ExternalSyntheticLambda7(i3);
                StateImplKt$zipStates$$inlined$mapImpl$1 stateImplKt$zipStates$$inlined$mapImpl$1 = new StateImplKt$zipStates$$inlined$mapImpl$1(i2);
                stateImplKt$zipStates$$inlined$mapImpl$1.$nameData$inlined = fullNameTag2;
                stateImplKt$zipStates$$inlined$mapImpl$1.$transform$inlined = stateImplKt$$ExternalSyntheticLambda7;
                stateImplKt$zipStates$$inlined$mapImpl$1.$mergedChanges$inlined = stateImplKt$$ExternalSyntheticLambda6;
                VarHandle.storeStoreFence();
                String[] strArr3 = {"innerChanges"};
                if (!z) {
                    fullNameTag3 = fullNameTag9;
                } else if (nameData2 instanceof NameTaggingDisabled) {
                    fullNameTag3 = nameData2;
                } else {
                    if (!(nameData2 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr3)), ((FullNameTag) nameData2).operatorName);
                }
                StateImplKt$$ExternalSyntheticLambda10 stateImplKt$$ExternalSyntheticLambda10 = new StateImplKt$$ExternalSyntheticLambda10();
                stateImplKt$$ExternalSyntheticLambda10.f$0 = nameData2;
                stateImplKt$$ExternalSyntheticLambda10.f$1 = stateImplKt$zipStates$$inlined$mapImpl$1;
                VarHandle.storeStoreFence();
                StateImplKt$zipStates$$inlined$mapImpl$1 stateImplKt$zipStates$$inlined$mapImpl$12 = new StateImplKt$zipStates$$inlined$mapImpl$1(3);
                stateImplKt$zipStates$$inlined$mapImpl$12.$nameData$inlined = fullNameTag3;
                stateImplKt$zipStates$$inlined$mapImpl$12.$transform$inlined = stateImplKt$$ExternalSyntheticLambda10;
                stateImplKt$zipStates$$inlined$mapImpl$12.$mergedChanges$inlined = stateImplKt$$ExternalSyntheticLambda6;
                VarHandle.storeStoreFence();
                String[] strArr4 = {"switchedChanges"};
                if (!z) {
                    fullNameTag4 = fullNameTag9;
                } else if (nameData2 instanceof NameTaggingDisabled) {
                    fullNameTag4 = nameData2;
                } else {
                    if (!(nameData2 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr4)), ((FullNameTag) nameData2).operatorName);
                }
                String[] strArr5 = {"patches"};
                if (!z) {
                    fullNameTag5 = fullNameTag9;
                } else if (fullNameTag4 instanceof NameTaggingDisabled) {
                    fullNameTag5 = fullNameTag4;
                } else {
                    if (!(fullNameTag4 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr5)), ((FullNameTag) fullNameTag4).operatorName);
                }
                StateImplKt$distinctChanges$$inlined$filterPresentImpl$1 stateImplKt$distinctChanges$$inlined$filterPresentImpl$1 = new StateImplKt$distinctChanges$$inlined$filterPresentImpl$1(i3);
                stateImplKt$distinctChanges$$inlined$filterPresentImpl$1.$nameData$inlined = fullNameTag5;
                stateImplKt$distinctChanges$$inlined$filterPresentImpl$1.$newValues$inlined = stateImplKt$zipStates$$inlined$mapImpl$12;
                VarHandle.storeStoreFence();
                StateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$2 stateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$2 = new StateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$2();
                stateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$2.$stateImpl$inlined = stateImplKt$$ExternalSyntheticLambda6;
                VarHandle.storeStoreFence();
                MuxLifecycle muxLifecycleSwitchPromptImpl = MuxPromptKt.switchPromptImpl(fullNameTag4, stateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$2, new MuxPromptKt$switchPromptImplSingle$switchPromptImpl$2(stateImplKt$distinctChanges$$inlined$filterPresentImpl$1), new SingletonMapK.Factory());
                String[] strArr6 = {"getResult"};
                if (!z) {
                    fullNameTag4 = fullNameTag9;
                } else if (!(fullNameTag4 instanceof NameTaggingDisabled)) {
                    if (!(fullNameTag4 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr6)), ((FullNameTag) fullNameTag4).operatorName);
                }
                MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1 muxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1 = new MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1(fullNameTag4, muxLifecycleSwitchPromptImpl);
                DerivedFlatten derivedFlatten = new DerivedFlatten();
                derivedFlatten.nameData = nameData2;
                derivedFlatten.upstream = stateImplKt$$ExternalSyntheticLambda6;
                TaggingKt.forceInit(nameData2);
                VarHandle.storeStoreFence();
                String[] strArr7 = {"calm"};
                if (!z) {
                    fullNameTag6 = fullNameTag9;
                } else if (nameData2 instanceof NameTaggingDisabled) {
                    fullNameTag6 = nameData2;
                } else {
                    if (!(nameData2 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr7)), ((FullNameTag) nameData2).operatorName);
                }
                String[] strArr8 = {"newValues"};
                if (!z) {
                    fullNameTag7 = fullNameTag9;
                } else if (fullNameTag6 instanceof NameTaggingDisabled) {
                    fullNameTag7 = fullNameTag6;
                } else {
                    if (!(fullNameTag6 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag7 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag6, strArr8)), ((FullNameTag) fullNameTag6).operatorName);
                }
                StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(derivedFlatten);
                StateImplKt$zipStates$$inlined$mapImpl$1 stateImplKt$zipStates$$inlined$mapImpl$13 = new StateImplKt$zipStates$$inlined$mapImpl$1(i3);
                stateImplKt$zipStates$$inlined$mapImpl$13.$nameData$inlined = fullNameTag7;
                stateImplKt$zipStates$$inlined$mapImpl$13.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
                stateImplKt$zipStates$$inlined$mapImpl$13.$mergedChanges$inlined = muxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1;
                VarHandle.storeStoreFence();
                String[] strArr9 = {"newValues", "cached"};
                if (!z) {
                    fullNameTag8 = fullNameTag9;
                } else if (fullNameTag6 instanceof NameTaggingDisabled) {
                    fullNameTag8 = fullNameTag6;
                } else {
                    if (!(fullNameTag6 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag8 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag6, strArr9)), ((FullNameTag) fullNameTag6).operatorName);
                }
                PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1Cached = PullNodesKt.cached(stateImplKt$zipStates$$inlined$mapImpl$13, fullNameTag8);
                String[] strArr10 = {"toSingletonMap"};
                if (z) {
                    if (fullNameTag6 instanceof NameTaggingDisabled) {
                        fullNameTag9 = fullNameTag6;
                    } else {
                        if (!(fullNameTag6 instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag9 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag6, strArr10)), ((FullNameTag) fullNameTag6).operatorName);
                    }
                }
                return new StateImpl(nameData2, DemuxKt.DemuxImpl(fullNameTag6, new StateImplKt$distinctChanges$$inlined$filterPresentImpl$1(fullNameTag9, pullNodesKt$cached$$inlined$EventsImplCheap$1Cached), 1, new SingletonMapK.Factory()).eventsForKey(Unit.INSTANCE), derivedFlatten);
            default:
                State state3 = this.f$1;
                NameData nameData3 = this.f$0;
                Function2 function23 = this.f$2;
                Init init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos = state3.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos();
                StateKt$$ExternalSyntheticLambda3 stateKt$$ExternalSyntheticLambda33 = new StateKt$$ExternalSyntheticLambda3(1);
                stateKt$$ExternalSyntheticLambda33.f$0 = function23;
                VarHandle.storeStoreFence();
                String[] strArr11 = {"mappedCheapChanges"};
                if (TaggingKt.TaggingEnabled) {
                    if (nameData3 instanceof NameTaggingDisabled) {
                        fullNameTag9 = nameData3;
                    } else {
                        if (!(nameData3 instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag9 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData3, strArr11)), ((FullNameTag) nameData3).operatorName);
                    }
                }
                StateImplKt$$ExternalSyntheticLambda3 stateImplKt$$ExternalSyntheticLambda3 = new StateImplKt$$ExternalSyntheticLambda3(1);
                stateImplKt$$ExternalSyntheticLambda3.f$0 = stateKt$$ExternalSyntheticLambda33;
                VarHandle.storeStoreFence();
                StateImplKt$zipStates$$inlined$mapImpl$1 stateImplKt$zipStates$$inlined$mapImpl$14 = new StateImplKt$zipStates$$inlined$mapImpl$1(6);
                stateImplKt$zipStates$$inlined$mapImpl$14.$nameData$inlined = fullNameTag9;
                stateImplKt$zipStates$$inlined$mapImpl$14.$transform$inlined = stateImplKt$$ExternalSyntheticLambda3;
                stateImplKt$zipStates$$inlined$mapImpl$14.$mergedChanges$inlined = init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos;
                VarHandle.storeStoreFence();
                return new StateImpl(nameData3, stateImplKt$zipStates$$inlined$mapImpl$14, new DerivedMapCheap(nameData3, init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos, stateKt$$ExternalSyntheticLambda33));
        }
    }
}
