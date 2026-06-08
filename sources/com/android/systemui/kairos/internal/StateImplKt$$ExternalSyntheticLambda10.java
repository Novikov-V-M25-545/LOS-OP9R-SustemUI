package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MutableArrayMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda10 implements Function3 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ StateImplKt$zipStates$$inlined$mapImpl$1 f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5 = this.f$0;
        StateImplKt$zipStates$$inlined$mapImpl$1 stateImplKt$zipStates$$inlined$mapImpl$1 = this.f$1;
        StateImpl stateImpl = (StateImpl) obj2;
        ((Integer) obj3).getClass();
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag6 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag5 = fullNameTag6;
        } else if (!(fullNameTag5 instanceof NameTaggingDisabled)) {
            if (!(fullNameTag5 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
            StateImplKt$flattenStateImpl$lambda$15$$inlined$plus$1 stateImplKt$flattenStateImpl$lambda$15$$inlined$plus$1 = new StateImplKt$flattenStateImpl$lambda$15$$inlined$plus$1();
            stateImplKt$flattenStateImpl$lambda$15$$inlined$plus$1.$this_mapName = fullNameTag5;
            stateImplKt$flattenStateImpl$lambda$15$$inlined$plus$1.$newInner$inlined = stateImpl;
            VarHandle.storeStoreFence();
            fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, stateImplKt$flattenStateImpl$lambda$15$$inlined$plus$1), ((FullNameTag) fullNameTag5).operatorName);
        }
        String[] strArr = {"mergedThese"};
        if (!z) {
            fullNameTag = fullNameTag6;
        } else if (fullNameTag5 instanceof NameTaggingDisabled) {
            fullNameTag = fullNameTag5;
        } else {
            if (!(fullNameTag5 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag5, strArr)), ((FullNameTag) fullNameTag5).operatorName);
        }
        String[] strArr2 = {"firstMergeInput"};
        if (!z) {
            fullNameTag2 = fullNameTag6;
        } else if (fullNameTag instanceof NameTaggingDisabled) {
            fullNameTag2 = fullNameTag;
        } else {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr2)), ((FullNameTag) fullNameTag).operatorName);
        }
        StateImplKt$distinctChanges$$inlined$filterPresentImpl$1 stateImplKt$distinctChanges$$inlined$filterPresentImpl$1 = new StateImplKt$distinctChanges$$inlined$filterPresentImpl$1(2);
        stateImplKt$distinctChanges$$inlined$filterPresentImpl$1.$nameData$inlined = fullNameTag2;
        stateImplKt$distinctChanges$$inlined$filterPresentImpl$1.$newValues$inlined = stateImplKt$zipStates$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        String[] strArr3 = {"secondMergeInput"};
        if (!z) {
            fullNameTag3 = fullNameTag6;
        } else if (fullNameTag instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag;
        } else {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr3)), ((FullNameTag) fullNameTag).operatorName);
        }
        StateImplKt$distinctChanges$$inlined$filterPresentImpl$1 stateImplKt$distinctChanges$$inlined$filterPresentImpl$12 = new StateImplKt$distinctChanges$$inlined$filterPresentImpl$1(3);
        stateImplKt$distinctChanges$$inlined$filterPresentImpl$12.$nameData$inlined = fullNameTag3;
        stateImplKt$distinctChanges$$inlined$filterPresentImpl$12.$newValues$inlined = stateImpl;
        VarHandle.storeStoreFence();
        MuxLifecycle muxLifecycleSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, new MuxDeferredKt$mergeNodes$switchNode$1(0, MuxDeferredKt.asIterableWithIndex(Arrays.asList(stateImplKt$distinctChanges$$inlined$filterPresentImpl$1, stateImplKt$distinctChanges$$inlined$filterPresentImpl$12))), MuxDeferredKt$mergeNodes$switchNode$2.INSTANCE, new MutableArrayMapK.Factory());
        String[] strArr4 = {"mergeResults"};
        if (!z) {
            fullNameTag4 = fullNameTag6;
        } else if (fullNameTag instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag;
        } else {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr4)), ((FullNameTag) fullNameTag).operatorName);
        }
        MuxDeferredKt$mergeNodes$$inlined$mapImpl$1 muxDeferredKt$mergeNodes$$inlined$mapImpl$1 = new MuxDeferredKt$mergeNodes$$inlined$mapImpl$1(fullNameTag4, muxLifecycleSwitchDeferredImpl, 0);
        String[] strArr5 = {"cached"};
        if (!z) {
            fullNameTag = fullNameTag6;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr5)), ((FullNameTag) fullNameTag).operatorName);
        }
        MuxDeferredKt$mergeNodes$$inlined$mapImpl$2 muxDeferredKt$mergeNodes$$inlined$mapImpl$2 = new MuxDeferredKt$mergeNodes$$inlined$mapImpl$2(fullNameTag5, new StateImplKt$flattenStateImpl$lambda$15$$inlined$mergeNodes$3(), PullNodesKt.cached(muxDeferredKt$mergeNodes$$inlined$mapImpl$1, fullNameTag));
        String[] strArr6 = {"cached"};
        if (z) {
            if (fullNameTag5 instanceof NameTaggingDisabled) {
                fullNameTag6 = fullNameTag5;
            } else {
                if (!(fullNameTag5 instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag5, strArr6)), ((FullNameTag) fullNameTag5).operatorName);
            }
        }
        return PullNodesKt.cached(muxDeferredKt$mergeNodes$$inlined$mapImpl$2, fullNameTag6);
    }
}
