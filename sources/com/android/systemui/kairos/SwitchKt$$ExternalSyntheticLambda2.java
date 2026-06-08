package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.MuxDeferredKt;
import com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$$inlined$mapImpl$1;
import com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$switchNode$2;
import com.android.systemui.kairos.internal.MuxLifecycle;
import com.android.systemui.kairos.internal.PullNodesKt;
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
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SwitchKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ EventsInit f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4 = this.f$0;
        EventsInit eventsInit = this.f$1;
        Incremental incremental = (Incremental) obj2;
        String[] strArr = {"mergeCoincidentalPatches"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag5 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag5;
        } else if (fullNameTag4 instanceof NameTaggingDisabled) {
            fullNameTag = fullNameTag4;
        } else {
            if (!(fullNameTag4 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr)), ((FullNameTag) fullNameTag4).operatorName);
        }
        String[] strArr2 = {"innerUpdates"};
        if (!z) {
            fullNameTag4 = fullNameTag5;
        } else if (!(fullNameTag4 instanceof NameTaggingDisabled)) {
            if (!(fullNameTag4 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr2)), ((FullNameTag) fullNameTag4).operatorName);
        }
        IncrementalKt$$ExternalSyntheticLambda4 incrementalKt$$ExternalSyntheticLambda4 = new IncrementalKt$$ExternalSyntheticLambda4(0);
        incrementalKt$$ExternalSyntheticLambda4.f$0 = incremental;
        VarHandle.storeStoreFence();
        Events[] eventsArr = {eventsInit, new EventsInit(new Init(fullNameTag4, incrementalKt$$ExternalSyntheticLambda4))};
        SwitchKt$$ExternalSyntheticLambda1 switchKt$$ExternalSyntheticLambda1 = new SwitchKt$$ExternalSyntheticLambda1(1);
        Iterable iterableAsIterable = ArraysKt.asIterable((Events[]) Arrays.copyOf(eventsArr, 2));
        MergeKt$merge$$inlined$mergeNodes$1 mergeKt$merge$$inlined$mergeNodes$1 = new MergeKt$merge$$inlined$mergeNodes$1(0);
        mergeKt$merge$$inlined$mergeNodes$1.$this_merge$inlined = iterableAsIterable;
        VarHandle.storeStoreFence();
        MuxLifecycle muxLifecycleSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, mergeKt$merge$$inlined$mergeNodes$1, MuxDeferredKt$mergeNodes$switchNode$2.INSTANCE$1, new MutableArrayMapK.Factory());
        String[] strArr3 = {"getMergeResults"};
        if (!z) {
            fullNameTag2 = fullNameTag5;
        } else if (fullNameTag instanceof NameTaggingDisabled) {
            fullNameTag2 = fullNameTag;
        } else {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr3)), ((FullNameTag) fullNameTag).operatorName);
        }
        MuxDeferredKt$mergeNodes$$inlined$mapImpl$1 muxDeferredKt$mergeNodes$$inlined$mapImpl$1 = new MuxDeferredKt$mergeNodes$$inlined$mapImpl$1(1);
        muxDeferredKt$mergeNodes$$inlined$mapImpl$1.$nameData$inlined = fullNameTag2;
        muxDeferredKt$mergeNodes$$inlined$mapImpl$1.$switchNode$inlined = muxLifecycleSwitchDeferredImpl;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"cached"};
        if (!z) {
            fullNameTag3 = fullNameTag5;
        } else if (fullNameTag instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag;
        } else {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr4)), ((FullNameTag) fullNameTag).operatorName);
        }
        EventsInit eventsInit2 = new EventsInit(new Init(fullNameTag, new InitKt$constInit$1(PullNodesKt.cached(muxDeferredKt$mergeNodes$$inlined$mapImpl$1, fullNameTag3))));
        String[] strArr5 = {"reduceCoincidences"};
        if (z) {
            if (fullNameTag instanceof NameTaggingDisabled) {
                fullNameTag5 = fullNameTag;
            } else {
                if (!(fullNameTag instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr5)), ((FullNameTag) fullNameTag).operatorName);
            }
        }
        MergeKt$$ExternalSyntheticLambda0 mergeKt$$ExternalSyntheticLambda0 = new MergeKt$$ExternalSyntheticLambda0();
        mergeKt$$ExternalSyntheticLambda0.f$0 = switchKt$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        return EventsKt.map(eventsInit2, fullNameTag5, mergeKt$$ExternalSyntheticLambda0);
    }
}
