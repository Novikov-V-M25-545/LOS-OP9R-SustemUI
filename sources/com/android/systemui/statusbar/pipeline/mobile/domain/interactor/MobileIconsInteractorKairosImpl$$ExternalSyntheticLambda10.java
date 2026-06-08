package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.flags.Flags;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        int i2 = 1;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                Sequence sequenceAsSequence = CollectionsKt.asSequence((Collection) obj2);
                if (((MobileIconsInteractorKairosImpl) obj3).featureFlagsClassic.isEnabledInternal(Flags.FILTER_PROVISIONING_NETWORK_SUBSCRIPTIONS)) {
                    sequenceAsSequence = SequencesKt.filter(sequenceAsSequence, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda18(0));
                }
                return SequencesKt.toList(SequencesKt.filter(sequenceAsSequence, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda18(1)));
            case 1:
                Map.Entry entry = (Map.Entry) obj2;
                ((Number) entry.getKey()).intValue();
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) entry.getValue();
                MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11(i2);
                mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11.f$0 = (MobileIconsInteractorKairosImpl) obj3;
                mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11.f$1 = mobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                return mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11;
            default:
                int iIntValue = ((Number) ((Map.Entry) obj2).getKey()).intValue();
                MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda27 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda27 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda27();
                mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda27.f$0 = iIntValue;
                VarHandle.storeStoreFence();
                return StateKt.map((StateInit) obj3, mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda27);
        }
    }
}
