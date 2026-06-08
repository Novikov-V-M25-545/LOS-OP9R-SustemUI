package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.MuxDeferredKt;
import com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$$inlined$mapImpl$1;
import com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$$inlined$mapImpl$2;
import com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$switchNode$1;
import com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$switchNode$2;
import com.android.systemui.kairos.internal.MuxLifecycle;
import com.android.systemui.kairos.internal.PullNodesKt;
import com.android.systemui.kairos.internal.PullNodesKt$cached$$inlined$EventsImplCheap$1;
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
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MergeKt {
    public static final EventsInit mergeLeft(Events... eventsArr) {
        return mergeLeft(TaggingKt.toNameData(TaggingKt.nameTag("mergeLeftVarArg"), "mergeLeftVarArg"), (Events[]) Arrays.copyOf(eventsArr, eventsArr.length));
    }

    public static final EventsInit mergeWith(EventsInit eventsInit, NameData nameData, EventsInit eventsInit2, Function3 function3) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        String[] strArr = {"mergedThese"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag5 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag5;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        String[] strArr2 = {"firstMergeInput"};
        if (!z) {
            fullNameTag2 = fullNameTag5;
        } else if (fullNameTag instanceof NameTaggingDisabled) {
            fullNameTag2 = fullNameTag;
        } else {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr2)), ((FullNameTag) fullNameTag).operatorName);
        }
        MergeKt$mergeWith$$inlined$mergeNodes$1 mergeKt$mergeWith$$inlined$mergeNodes$1 = new MergeKt$mergeWith$$inlined$mergeNodes$1(0);
        mergeKt$mergeWith$$inlined$mergeNodes$1.$nameData$inlined = fullNameTag2;
        mergeKt$mergeWith$$inlined$mergeNodes$1.$this_mergeWith$inlined = eventsInit;
        VarHandle.storeStoreFence();
        String[] strArr3 = {"secondMergeInput"};
        if (!z) {
            fullNameTag3 = fullNameTag5;
        } else if (fullNameTag instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag;
        } else {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr3)), ((FullNameTag) fullNameTag).operatorName);
        }
        MergeKt$mergeWith$$inlined$mergeNodes$1 mergeKt$mergeWith$$inlined$mergeNodes$12 = new MergeKt$mergeWith$$inlined$mergeNodes$1(1);
        mergeKt$mergeWith$$inlined$mergeNodes$12.$nameData$inlined = fullNameTag3;
        mergeKt$mergeWith$$inlined$mergeNodes$12.$this_mergeWith$inlined = eventsInit2;
        VarHandle.storeStoreFence();
        MuxLifecycle muxLifecycleSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, new MuxDeferredKt$mergeNodes$switchNode$1(0, MuxDeferredKt.asIterableWithIndex(Arrays.asList(mergeKt$mergeWith$$inlined$mergeNodes$1, mergeKt$mergeWith$$inlined$mergeNodes$12))), MuxDeferredKt$mergeNodes$switchNode$2.INSTANCE, new MutableArrayMapK.Factory());
        String[] strArr4 = {"mergeResults"};
        if (!z) {
            fullNameTag4 = fullNameTag5;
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
            fullNameTag = fullNameTag5;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr5)), ((FullNameTag) fullNameTag).operatorName);
        }
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1Cached = PullNodesKt.cached(muxDeferredKt$mergeNodes$$inlined$mapImpl$1, fullNameTag);
        MergeKt$mergeWith$$inlined$mergeNodes$3 mergeKt$mergeWith$$inlined$mergeNodes$3 = new MergeKt$mergeWith$$inlined$mergeNodes$3();
        mergeKt$mergeWith$$inlined$mergeNodes$3.$transformCoincidence$inlined = function3;
        VarHandle.storeStoreFence();
        MuxDeferredKt$mergeNodes$$inlined$mapImpl$2 muxDeferredKt$mergeNodes$$inlined$mapImpl$2 = new MuxDeferredKt$mergeNodes$$inlined$mapImpl$2(nameData, mergeKt$mergeWith$$inlined$mergeNodes$3, pullNodesKt$cached$$inlined$EventsImplCheap$1Cached);
        String[] strArr6 = {"cached"};
        if (z) {
            if (nameData instanceof NameTaggingDisabled) {
                fullNameTag5 = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr6)), ((FullNameTag) nameData).operatorName);
            }
        }
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(muxDeferredKt$mergeNodes$$inlined$mapImpl$2, fullNameTag5))));
    }

    public static final EventsInit mergeLeft(NameData nameData, Events... eventsArr) {
        NameData fullNameTag;
        Iterable iterableAsIterable = ArraysKt.asIterable(eventsArr);
        MergeKt$merge$$inlined$mergeNodes$1 mergeKt$merge$$inlined$mergeNodes$1 = new MergeKt$merge$$inlined$mergeNodes$1(1);
        mergeKt$merge$$inlined$mergeNodes$1.$this_merge$inlined = iterableAsIterable;
        VarHandle.storeStoreFence();
        MuxLifecycle muxLifecycleSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, mergeKt$merge$$inlined$mergeNodes$1, MuxDeferredKt$mergeNodes$switchNode$2.INSTANCE$2, new MutableArrayMapK.Factory());
        String[] strArr = {"getLeftResult"};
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
        MuxDeferredKt$mergeNodes$$inlined$mapImpl$1 muxDeferredKt$mergeNodes$$inlined$mapImpl$1 = new MuxDeferredKt$mergeNodes$$inlined$mapImpl$1(2);
        muxDeferredKt$mergeNodes$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        muxDeferredKt$mergeNodes$$inlined$mapImpl$1.$switchNode$inlined = muxLifecycleSwitchDeferredImpl;
        VarHandle.storeStoreFence();
        String[] strArr2 = {"cached"};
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(muxDeferredKt$mergeNodes$$inlined$mapImpl$1, fullNameTag2))));
    }
}
