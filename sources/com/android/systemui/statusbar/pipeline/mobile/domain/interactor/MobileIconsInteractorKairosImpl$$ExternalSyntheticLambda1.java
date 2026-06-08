package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.shared.data.model.ConnectivitySlot;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        State dataEnabled;
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(((MobileMappings.Config) obj2).alwaysShowCdmaRssi);
            case 1:
                BuildScope buildScope = (BuildScope) obj;
                return ((BuildScopeImpl) buildScope).stateScope.holdState(BuildScopeKt.asyncEvent(buildScope, TaggingKt.toNameData(TaggingKt.nameTag("MobileIconsInteractorKairos.delayForcingCellularValidation"), "BuildScope.asyncEvent"), new MobileIconsInteractorKairosImpl$forcingCellularValidation$1$1$1(2, null)), Boolean.TRUE, TaggingKt.nameTag("MobileIconsInteractorKairos.forcingCellularValidationInnerState"));
            case 2:
                Collection collectionValues = ((Map) obj2).values();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MobileIconInteractorKairosImpl) it.next()).getSignalLevelIcon());
                }
                return CombineKt.combine(arrayList, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(5));
            case 3:
                return Boolean.valueOf(((MobileMappings.Config) obj2).alwaysShowDataRatIcon);
            case 4:
                return Boolean.valueOf(((Set) obj2).contains(ConnectivitySlot.MOBILE));
            case 5:
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : (List) obj2) {
                    if (obj3 instanceof SignalIconModel.Cellular) {
                        arrayList2.add(obj3);
                    }
                }
                boolean z = false;
                if (arrayList2.size() == 2 && ((SignalIconModel.Cellular) arrayList2.get(0)).numberOfLevels == ((SignalIconModel.Cellular) arrayList2.get(1)).numberOfLevels) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                return SequencesKt.toSet(new TransformingSequence(CollectionsKt.asSequence((List) obj2), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda18(2)));
            case 7:
                return Boolean.valueOf(((List) obj2).size() == 1);
            default:
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj2;
                return (mobileConnectionRepositoryKairos == null || (dataEnabled = mobileConnectionRepositoryKairos.getDataEnabled()) == null) ? StateKt.stateOf(Boolean.FALSE) : dataEnabled;
        }
    }
}
