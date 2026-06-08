package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MutableArrayMapK;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.InitializedLazyImpl;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class StateImplKt {
    public static final StateImpl constState(NameData nameData, Object obj) {
        return new StateImpl(nameData, PullNodesKt.neverImpl, new StateSource(new InitializedLazyImpl(obj), nameData));
    }

    public static final StateImpl mapStateImpl(NameData nameData, Function1 function1, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        DerivedMap derivedMap = new DerivedMap(nameData, function1, function2);
        String[] strArr = {"mappedChanges"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag6 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag6;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        StateImplKt$$ExternalSyntheticLambda3 stateImplKt$$ExternalSyntheticLambda3 = new StateImplKt$$ExternalSyntheticLambda3(0);
        stateImplKt$$ExternalSyntheticLambda3.f$0 = function2;
        VarHandle.storeStoreFence();
        StateImplKt$zipStates$$inlined$mapImpl$1 stateImplKt$zipStates$$inlined$mapImpl$1 = new StateImplKt$zipStates$$inlined$mapImpl$1(5);
        stateImplKt$zipStates$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        stateImplKt$zipStates$$inlined$mapImpl$1.$transform$inlined = stateImplKt$$ExternalSyntheticLambda3;
        stateImplKt$zipStates$$inlined$mapImpl$1.$mergedChanges$inlined = function1;
        VarHandle.storeStoreFence();
        String[] strArr2 = {"mappedChanges", "cached"};
        if (!z) {
            fullNameTag2 = fullNameTag6;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
        }
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1Cached = PullNodesKt.cached(stateImplKt$zipStates$$inlined$mapImpl$1, fullNameTag2);
        String[] strArr3 = {"calm"};
        if (!z) {
            fullNameTag3 = fullNameTag6;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag3 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
        }
        String[] strArr4 = {"newValues"};
        if (!z) {
            fullNameTag4 = fullNameTag6;
        } else if (fullNameTag3 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag3;
        } else {
            if (!(fullNameTag3 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr4)), ((FullNameTag) fullNameTag3).operatorName);
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(derivedMap);
        StateImplKt$zipStates$$inlined$mapImpl$1 stateImplKt$zipStates$$inlined$mapImpl$12 = new StateImplKt$zipStates$$inlined$mapImpl$1(4);
        stateImplKt$zipStates$$inlined$mapImpl$12.$nameData$inlined = fullNameTag4;
        stateImplKt$zipStates$$inlined$mapImpl$12.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateImplKt$zipStates$$inlined$mapImpl$12.$mergedChanges$inlined = pullNodesKt$cached$$inlined$EventsImplCheap$1Cached;
        VarHandle.storeStoreFence();
        String[] strArr5 = {"newValues", "cached"};
        if (!z) {
            fullNameTag5 = fullNameTag6;
        } else if (fullNameTag3 instanceof NameTaggingDisabled) {
            fullNameTag5 = fullNameTag3;
        } else {
            if (!(fullNameTag3 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr5)), ((FullNameTag) fullNameTag3).operatorName);
        }
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1Cached2 = PullNodesKt.cached(stateImplKt$zipStates$$inlined$mapImpl$12, fullNameTag5);
        String[] strArr6 = {"toSingletonMap"};
        if (z) {
            if (fullNameTag3 instanceof NameTaggingDisabled) {
                fullNameTag6 = fullNameTag3;
            } else {
                if (!(fullNameTag3 instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr6)), ((FullNameTag) fullNameTag3).operatorName);
            }
        }
        return new StateImpl(nameData, DemuxKt.DemuxImpl(fullNameTag3, new StateImplKt$distinctChanges$$inlined$filterPresentImpl$1(fullNameTag6, pullNodesKt$cached$$inlined$EventsImplCheap$1Cached2), 1, new SingletonMapK.Factory()).eventsForKey(Unit.INSTANCE), derivedMap);
    }

    public static final StateImpl zipStateList(NameData nameData, int i, Init init) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        StateImpl stateImpl;
        int i2 = 0;
        StateImplKt$$ExternalSyntheticLambda6 stateImplKt$$ExternalSyntheticLambda6 = new StateImplKt$$ExternalSyntheticLambda6(i2);
        stateImplKt$$ExternalSyntheticLambda6.f$0 = init;
        VarHandle.storeStoreFence();
        Init init2 = new Init(nameData, stateImplKt$$ExternalSyntheticLambda6);
        MutableArrayMapK.Factory factory = new MutableArrayMapK.Factory();
        NameData fullNameTag4 = NameTaggingDisabled.INSTANCE;
        if (i == 0) {
            stateImpl = constState(nameData, factory.create(0));
        } else {
            DerivedZipped derivedZipped = new DerivedZipped();
            derivedZipped.nameData = nameData;
            derivedZipped.upstreamSize = i;
            derivedZipped.upstream = init2;
            derivedZipped.storeFactory = factory;
            TaggingKt.forceInit(nameData);
            VarHandle.storeStoreFence();
            String[] strArr = {"mergedChanges"};
            boolean z = TaggingKt.TaggingEnabled;
            if (!z) {
                fullNameTag = fullNameTag4;
            } else if (nameData instanceof NameTaggingDisabled) {
                fullNameTag = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
            }
            StateImplKt$$ExternalSyntheticLambda6 stateImplKt$$ExternalSyntheticLambda62 = new StateImplKt$$ExternalSyntheticLambda6(1);
            stateImplKt$$ExternalSyntheticLambda62.f$0 = init2;
            VarHandle.storeStoreFence();
            MuxLifecycle muxLifecycleSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, stateImplKt$$ExternalSyntheticLambda62, new StateImplKt$$ExternalSyntheticLambda12(0), factory);
            String[] strArr2 = {"changes"};
            if (!z) {
                fullNameTag2 = fullNameTag4;
            } else if (nameData instanceof NameTaggingDisabled) {
                fullNameTag2 = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
            }
            StateImplKt$$ExternalSyntheticLambda13 stateImplKt$$ExternalSyntheticLambda13 = new StateImplKt$$ExternalSyntheticLambda13();
            stateImplKt$$ExternalSyntheticLambda13.f$0 = factory;
            stateImplKt$$ExternalSyntheticLambda13.f$1 = i;
            stateImplKt$$ExternalSyntheticLambda13.f$2 = init2;
            stateImplKt$$ExternalSyntheticLambda13.f$3 = derivedZipped;
            VarHandle.storeStoreFence();
            StateImplKt$zipStates$$inlined$mapImpl$1 stateImplKt$zipStates$$inlined$mapImpl$1 = new StateImplKt$zipStates$$inlined$mapImpl$1(i2);
            stateImplKt$zipStates$$inlined$mapImpl$1.$nameData$inlined = fullNameTag2;
            stateImplKt$zipStates$$inlined$mapImpl$1.$transform$inlined = stateImplKt$$ExternalSyntheticLambda13;
            stateImplKt$zipStates$$inlined$mapImpl$1.$mergedChanges$inlined = muxLifecycleSwitchDeferredImpl;
            VarHandle.storeStoreFence();
            String[] strArr3 = {"cached"};
            if (!z) {
                fullNameTag3 = fullNameTag4;
            } else if (nameData instanceof NameTaggingDisabled) {
                fullNameTag3 = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
            }
            stateImpl = new StateImpl(nameData, PullNodesKt.cached(stateImplKt$zipStates$$inlined$mapImpl$1, fullNameTag3), derivedZipped);
        }
        String[] strArr4 = {"changes"};
        if (TaggingKt.TaggingEnabled) {
            if (nameData instanceof NameTaggingDisabled) {
                fullNameTag4 = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr4)), ((FullNameTag) nameData).operatorName);
            }
        }
        StateImplKt$$ExternalSyntheticLambda7 stateImplKt$$ExternalSyntheticLambda7 = new StateImplKt$$ExternalSyntheticLambda7(i2);
        StateImplKt$zipStates$$inlined$mapImpl$1 stateImplKt$zipStates$$inlined$mapImpl$12 = new StateImplKt$zipStates$$inlined$mapImpl$1(7);
        stateImplKt$zipStates$$inlined$mapImpl$12.$nameData$inlined = fullNameTag4;
        stateImplKt$zipStates$$inlined$mapImpl$12.$transform$inlined = stateImplKt$$ExternalSyntheticLambda7;
        stateImplKt$zipStates$$inlined$mapImpl$12.$mergedChanges$inlined = stateImpl;
        VarHandle.storeStoreFence();
        StateImplKt$$ExternalSyntheticLambda6 stateImplKt$$ExternalSyntheticLambda63 = new StateImplKt$$ExternalSyntheticLambda6(2);
        stateImplKt$$ExternalSyntheticLambda63.f$0 = stateImpl;
        VarHandle.storeStoreFence();
        return new StateImpl(nameData, stateImplKt$zipStates$$inlined$mapImpl$12, new DerivedMap(nameData, stateImplKt$$ExternalSyntheticLambda63, new StateImplKt$$ExternalSyntheticLambda8()));
    }
}
