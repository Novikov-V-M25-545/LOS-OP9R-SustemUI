package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateScopeImpl$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ StateScopeImpl f$1;
    public /* synthetic */ Events f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NameData fullNameTag;
        NameData fullNameTag2 = this.f$0;
        StateScopeImpl stateScopeImpl = this.f$1;
        Events events = this.f$2;
        String[] strArr = {"mergedDeathSignal"};
        boolean z = TaggingKt.TaggingEnabled;
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = nameTaggingDisabled;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr)), ((FullNameTag) fullNameTag2).operatorName);
        }
        EventsInit eventsInitMergeLeft = MergeKt.mergeLeft(fullNameTag, (Events) stateScopeImpl.deathSignalLazy.getValue(), events);
        String[] strArr2 = {"deathSignal"};
        if (!z) {
            fullNameTag2 = nameTaggingDisabled;
        } else if (!(fullNameTag2 instanceof NameTaggingDisabled)) {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr2)), ((FullNameTag) fullNameTag2).operatorName);
        }
        return StateScopeImplKt.nextOnlyUnsafe(eventsInitMergeLeft, fullNameTag2);
    }
}
