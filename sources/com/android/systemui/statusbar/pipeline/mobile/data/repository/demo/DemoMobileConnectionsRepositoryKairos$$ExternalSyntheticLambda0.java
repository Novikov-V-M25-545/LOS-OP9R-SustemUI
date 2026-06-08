package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DemoMobileConnectionsRepositoryKairos f$0;

    public /* synthetic */ DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos = this.f$0;
        switch (i) {
            case 0:
                TransactionScope transactionScope = (TransactionScope) obj;
                FakeNetworkEventModel fakeNetworkEventModel = (FakeNetworkEventModel) obj2;
                if (fakeNetworkEventModel == null) {
                    return null;
                }
                Integer subId = fakeNetworkEventModel.getSubId();
                if (subId == null) {
                    subId = (Integer) transactionScope.sample(demoMobileConnectionsRepositoryKairos.lastSeenSubId);
                }
                if (subId != null) {
                    return new Pair(Integer.valueOf(subId.intValue()), fakeNetworkEventModel);
                }
                return null;
            case 1:
                TransactionScope transactionScope2 = (TransactionScope) obj;
                FakeNetworkEventModel fakeNetworkEventModel2 = (FakeNetworkEventModel) obj2;
                if (fakeNetworkEventModel2 == null) {
                    return null;
                }
                if (fakeNetworkEventModel2 instanceof FakeNetworkEventModel.Mobile) {
                    Integer num = ((FakeNetworkEventModel.Mobile) fakeNetworkEventModel2).subId;
                    if (num == null) {
                        return null;
                    }
                    int iIntValue = num.intValue();
                    DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21(0);
                    demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21.f$0 = iIntValue;
                    VarHandle.storeStoreFence();
                    return demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21;
                }
                if (!(fakeNetworkEventModel2 instanceof FakeNetworkEventModel.MobileDisabled)) {
                    throw new NoWhenBranchMatchedException();
                }
                Integer num2 = ((FakeNetworkEventModel.MobileDisabled) fakeNetworkEventModel2).subId;
                if (num2 == null) {
                    Set set = (Set) transactionScope2.sample(demoMobileConnectionsRepositoryKairos.activeMobileSubscriptions);
                    if (set.size() == 1) {
                        num2 = (Integer) CollectionsKt.first(set);
                    } else {
                        BluetoothUtils$$ExternalSyntheticOutline0.m("processDisabledMobileState: Unable to infer subscription to disable. Specify subId using '-e slot <subId>'. Known subIds: [", CollectionsKt.joinToString$default(set, ",", null, null, null, 62), "]", "DemoMobileConnectionsRepo");
                        num2 = null;
                    }
                }
                if (num2 == null) {
                    return null;
                }
                int iIntValue2 = num2.intValue();
                DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda212 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21(1);
                demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda212.f$0 = iIntValue2;
                VarHandle.storeStoreFence();
                return demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda212;
            case 2:
                int iIntValue3 = ((Number) ((Map.Entry) obj2).getKey()).intValue();
                DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23();
                demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23.f$0 = demoMobileConnectionsRepositoryKairos;
                demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23.f$1 = iIntValue3;
                VarHandle.storeStoreFence();
                return demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23;
            default:
                demoMobileConnectionsRepositoryKairos.getClass();
                Set<Map.Entry> setEntrySet = ((Map) obj2).entrySet();
                int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
                if (iMapCapacity < 16) {
                    iMapCapacity = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                for (Map.Entry entry : setEntrySet) {
                    Pair pair = new Pair(entry.getValue(), entry.getKey());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                return linkedHashMap;
        }
    }
}
