package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.internal.StateImplKt;
import com.android.systemui.kairos.internal.StateImplKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.StateImplKt$$ExternalSyntheticLambda2;
import com.android.systemui.kairos.internal.StateImplKt$$ExternalSyntheticLambda6;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CombineKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ State f$3;
    public /* synthetic */ Function4 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        NameData nameData = this.f$0;
        State state = this.f$1;
        State state2 = this.f$2;
        State state3 = this.f$3;
        Function4 function4 = this.f$4;
        Init init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos = state.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos();
        Init init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos2 = state2.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos();
        Init init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos3 = state3.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos();
        CombineKt$$ExternalSyntheticLambda3 combineKt$$ExternalSyntheticLambda3 = new CombineKt$$ExternalSyntheticLambda3();
        combineKt$$ExternalSyntheticLambda3.f$0 = function4;
        VarHandle.storeStoreFence();
        String[] strArr = {"zippedList"};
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
        StateImplKt$$ExternalSyntheticLambda0 stateImplKt$$ExternalSyntheticLambda0 = new StateImplKt$$ExternalSyntheticLambda0();
        stateImplKt$$ExternalSyntheticLambda0.f$0 = init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos;
        stateImplKt$$ExternalSyntheticLambda0.f$1 = init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos2;
        stateImplKt$$ExternalSyntheticLambda0.f$2 = init$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos3;
        VarHandle.storeStoreFence();
        StateImpl stateImplZipStateList = StateImplKt.zipStateList(fullNameTag, 3, new Init(nameData, stateImplKt$$ExternalSyntheticLambda0));
        StateImplKt$$ExternalSyntheticLambda6 stateImplKt$$ExternalSyntheticLambda6 = new StateImplKt$$ExternalSyntheticLambda6(2);
        stateImplKt$$ExternalSyntheticLambda6.f$0 = stateImplZipStateList;
        VarHandle.storeStoreFence();
        StateImplKt$$ExternalSyntheticLambda2 stateImplKt$$ExternalSyntheticLambda2 = new StateImplKt$$ExternalSyntheticLambda2(0);
        stateImplKt$$ExternalSyntheticLambda2.f$0 = combineKt$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        return StateImplKt.mapStateImpl(nameData, stateImplKt$$ExternalSyntheticLambda6, stateImplKt$$ExternalSyntheticLambda2);
    }
}
