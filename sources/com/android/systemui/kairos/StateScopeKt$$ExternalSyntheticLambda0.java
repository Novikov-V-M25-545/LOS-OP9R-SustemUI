package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Function;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StateScopeKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function3 function3 = (Function3) this.f$0;
                TransactionScope transactionScope = (TransactionScope) obj;
                Object obj3 = ((Ref$ObjectRef) this.f$1).element;
                return function3.invoke(transactionScope, obj2, transactionScope.sample(obj3 == null ? null : (State) obj3));
            default:
                MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10 = (MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10) this.f$0;
                NameData fullNameTag = (NameData) this.f$1;
                Map.Entry entry = (Map.Entry) obj2;
                State state = (State) mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10.invoke((KairosScope) obj, entry);
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag = NameTaggingDisabled.INSTANCE;
                } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
                    if (!(fullNameTag instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
                    StateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1 stateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1 = new StateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1();
                    stateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1.$this_mapName = fullNameTag;
                    stateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1.$entry$inlined = entry;
                    VarHandle.storeStoreFence();
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, stateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1), ((FullNameTag) fullNameTag).operatorName);
                }
                StateScopeKt$$ExternalSyntheticLambda2 stateScopeKt$$ExternalSyntheticLambda2 = new StateScopeKt$$ExternalSyntheticLambda2(1);
                stateScopeKt$$ExternalSyntheticLambda2.f$0 = entry;
                VarHandle.storeStoreFence();
                return StateKt.map(state, fullNameTag, stateScopeKt$$ExternalSyntheticLambda2);
        }
    }
}
