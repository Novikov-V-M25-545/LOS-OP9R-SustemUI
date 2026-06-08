package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.MuxDeferredKt;
import com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$$inlined$mapImpl$1;
import com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$switchNode$1;
import com.android.systemui.kairos.internal.MuxLifecycle;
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
public abstract class SwitchKt {
    public static final EventsInit switchEvents(State state, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"patches"};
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
        int i = 0;
        SwitchKt$$ExternalSyntheticLambda0 switchKt$$ExternalSyntheticLambda0 = new SwitchKt$$ExternalSyntheticLambda0(i);
        SwitchKt$switchEvents$$inlined$mapImpl$1 switchKt$switchEvents$$inlined$mapImpl$1 = new SwitchKt$switchEvents$$inlined$mapImpl$1(i);
        switchKt$switchEvents$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        switchKt$switchEvents$$inlined$mapImpl$1.$transform$inlined = switchKt$$ExternalSyntheticLambda0;
        switchKt$switchEvents$$inlined$mapImpl$1.$this_switchEvents$inlined = state;
        VarHandle.storeStoreFence();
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
        SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1 switchKt$switchEvents$$inlined$switchDeferredImplSingle$1 = new SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1(i);
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$1.$nameData$inlined = fullNameTag2;
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$1.$patches$inlined = switchKt$switchEvents$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2 switchKt$switchEvents$$inlined$switchDeferredImplSingle$2 = new SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2(i);
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$2.$this_switchEvents$inlined = state;
        VarHandle.storeStoreFence();
        MuxLifecycle muxLifecycleSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, switchKt$switchEvents$$inlined$switchDeferredImplSingle$2, new MuxDeferredKt$mergeNodes$switchNode$1(1, switchKt$switchEvents$$inlined$switchDeferredImplSingle$1), new SingletonMapK.Factory());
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(new MuxDeferredKt$mergeNodes$$inlined$mapImpl$1(fullNameTag3, muxLifecycleSwitchDeferredImpl, 3))));
    }
}
