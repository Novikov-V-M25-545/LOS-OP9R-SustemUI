package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.Intent;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.kairos.CombineKt$$ExternalSyntheticLambda2;
import com.android.systemui.kairos.CombineKt$$ExternalSyntheticLambda6;
import com.android.systemui.kairos.CombineKt$$ExternalSyntheticLambda7;
import com.android.systemui.kairos.CombineKt$combine$lambda$6$$inlined$plus$1;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.StateKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.kairos.util.WithPrev;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                return Boolean.valueOf(((DefaultConnectionModel) obj2).mobile.isDefault);
            case 1:
                return Boolean.valueOf(((Integer) obj2) != null);
            case 2:
                return Boolean.valueOf(((DefaultConnectionModel) obj2).isValidated);
            case 3:
                return Boolean.valueOf(!((Collection) ((Pair) obj2).getSecond()).isEmpty());
            case 4:
                List list = (List) obj2;
                int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                if (iMapCapacity < 16) {
                    iMapCapacity = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                for (Object obj3 : list) {
                    linkedHashMap.put(Integer.valueOf(((SubscriptionModel) obj3).subscriptionId), obj3);
                }
                return linkedHashMap;
            case 5:
                return (Integer) ((Pair) obj2).getFirst();
            case 6:
                WithPrev withPrev = (WithPrev) obj2;
                Integer num = (Integer) withPrev.previousValue;
                Integer num2 = (Integer) withPrev.newValue;
                if (num == null || num2 == null) {
                    return null;
                }
                return new WithPrev(num, num2);
            case 7:
                ((Intent) obj).getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                return unit;
            case 8:
                Map map = (Map) obj2;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap2.put(entry.getKey(), ((MobileConnectionRepositoryKairos) entry.getValue()).isInEcmMode());
                }
                NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("Map<K, State>.combine"), "Map<K, State>.combine");
                Set setEntrySet = linkedHashMap2.entrySet();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
                Iterator it = setEntrySet.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    NameData fullNameTag = NameTaggingDisabled.INSTANCE;
                    if (!zHasNext) {
                        CombineKt$$ExternalSyntheticLambda2 combineKt$$ExternalSyntheticLambda2 = new CombineKt$$ExternalSyntheticLambda2();
                        combineKt$$ExternalSyntheticLambda2.f$0 = arrayList;
                        combineKt$$ExternalSyntheticLambda2.f$1 = nameData;
                        VarHandle.storeStoreFence();
                        StateInit stateInit = new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda2));
                        String[] strArr = {"toMap"};
                        if (!TaggingKt.TaggingEnabled) {
                            nameData = fullNameTag;
                        } else if (!(nameData instanceof NameTaggingDisabled)) {
                            if (!(nameData instanceof FullNameTag)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
                        }
                        return StateKt.map(StateKt.map(stateInit, nameData, new CombineKt$$ExternalSyntheticLambda7()), new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(11));
                    }
                    Map.Entry entry2 = (Map.Entry) it.next();
                    Object key = entry2.getKey();
                    State state = (State) entry2.getValue();
                    if (TaggingKt.TaggingEnabled) {
                        if (nameData instanceof NameTaggingDisabled) {
                            fullNameTag = nameData;
                        } else {
                            if (!(nameData instanceof FullNameTag)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
                            CombineKt$combine$lambda$6$$inlined$plus$1 combineKt$combine$lambda$6$$inlined$plus$1 = new CombineKt$combine$lambda$6$$inlined$plus$1();
                            FullNameTag fullNameTag2 = (FullNameTag) nameData;
                            combineKt$combine$lambda$6$$inlined$plus$1.$this_mapName = fullNameTag2;
                            combineKt$combine$lambda$6$$inlined$plus$1.$k$inlined = key;
                            VarHandle.storeStoreFence();
                            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, combineKt$combine$lambda$6$$inlined$plus$1), fullNameTag2.operatorName);
                        }
                    }
                    CombineKt$$ExternalSyntheticLambda6 combineKt$$ExternalSyntheticLambda6 = new CombineKt$$ExternalSyntheticLambda6();
                    combineKt$$ExternalSyntheticLambda6.f$0 = key;
                    VarHandle.storeStoreFence();
                    StateKt$$ExternalSyntheticLambda0 stateKt$$ExternalSyntheticLambda0 = new StateKt$$ExternalSyntheticLambda0(2);
                    stateKt$$ExternalSyntheticLambda0.f$1 = state;
                    stateKt$$ExternalSyntheticLambda0.f$0 = fullNameTag;
                    stateKt$$ExternalSyntheticLambda0.f$2 = combineKt$$ExternalSyntheticLambda6;
                    VarHandle.storeStoreFence();
                    arrayList.add(new StateInit(new Init(fullNameTag, stateKt$$ExternalSyntheticLambda0)));
                }
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                int intExtra = ((Intent) obj).getIntExtra("subscription", -1);
                Integer numValueOf = Integer.valueOf(intExtra);
                if (intExtra != -1) {
                    return numValueOf;
                }
                return null;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                Map map2 = (Map) obj2;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                Iterator it2 = map2.entrySet().iterator();
                while (it2.hasNext()) {
                    linkedHashMap3.put(((Map.Entry) it2.next()).getKey(), unit);
                }
                return linkedHashMap3;
            default:
                Collection collectionValues = ((Map) obj2).values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it3 = collectionValues.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((Boolean) it3.next()).booleanValue()) {
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
