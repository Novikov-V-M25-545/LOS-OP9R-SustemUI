package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model.FakeWifiEventModel;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SubscriptionModel subscriptionModel = (SubscriptionModel) CollectionsKt.firstOrNull((Collection) obj2);
                return Integer.valueOf(subscriptionModel != null ? subscriptionModel.subscriptionId : -1);
            case 1:
                Set set = (Set) obj2;
                int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                if (iMapCapacity < 16) {
                    iMapCapacity = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                for (Object obj3 : set) {
                    linkedHashMap.put(obj3, new SubscriptionModel(((Number) obj3).intValue()));
                }
                return linkedHashMap;
            case 2:
                return ((Map) obj2).values();
            case 3:
                return Integer.valueOf(((Number) ((Pair) obj2).getFirst()).intValue());
            case 4:
                return Integer.valueOf(((FakeWifiEventModel.CarrierMerged) obj2).subscriptionId);
            case 5:
                return Integer.valueOf(((FakeWifiEventModel.CarrierMerged) obj2).subscriptionId);
            case 6:
                FakeWifiEventModel fakeWifiEventModel = (FakeWifiEventModel) obj2;
                return Boolean.valueOf((fakeWifiEventModel instanceof FakeWifiEventModel.Wifi) || (fakeWifiEventModel instanceof FakeWifiEventModel.WifiDisabled));
            case 7:
                return null;
            case 8:
                Pair pair = (Pair) obj2;
                return Collections.singletonMap(pair.getFirst(), pair.getSecond());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return Integer.valueOf(((FakeWifiEventModel.CarrierMerged) obj2).subscriptionId);
            default:
                FakeWifiEventModel fakeWifiEventModel2 = (FakeWifiEventModel) obj2;
                if (fakeWifiEventModel2 == null || (fakeWifiEventModel2 instanceof FakeWifiEventModel.CarrierMerged)) {
                    return null;
                }
                return fakeWifiEventModel2;
        }
    }
}
