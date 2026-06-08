package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.data.model.AppData;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleCoordinator$bundleCountUpdater$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BundleCoordinator$bundleCountUpdater$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BundleEntry bundleEntry = (BundleEntry) obj;
        switch (this.$r8$classId) {
            case 0:
                BundleRepository bundleRepository = bundleEntry.bundleRepository;
                int size = 0;
                for (ListEntry listEntry : bundleEntry.children) {
                    if (listEntry instanceof NotificationEntry) {
                        size++;
                    } else {
                        if (!(listEntry instanceof GroupEntry)) {
                            throw new IllegalStateException(("bundleCountUpdater: Unexpected ListEntry type: " + Reflection.getOrCreateKotlinClass(listEntry.getClass()).getSimpleName() + " found in bundle (key: " + bundleEntry.key + ")").toString());
                        }
                        size += ((GroupEntry) listEntry).mUnmodifiableChildren.size();
                    }
                }
                bundleRepository.numberOfChildren$delegate.setValue(Integer.valueOf(size));
                break;
            default:
                ArrayList arrayList = new ArrayList();
                BundleCoordinator$bundleAppDataUpdater$1.onBeforeRenderList$lambda$5$collectAppData(arrayList, bundleEntry, bundleEntry.children);
                StateFlowImpl stateFlowImpl = bundleEntry.bundleRepository.appDataList;
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    if (((AppData) obj2).timeAddedToBundle > 0) {
                        arrayList2.add(obj2);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    AppData appData = (AppData) obj3;
                    Pair pair = new Pair(appData.packageName, appData.user);
                    Object arrayList3 = linkedHashMap.get(pair);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(pair, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it = linkedHashMap.entrySet().iterator();
                while (true) {
                    Object next = null;
                    if (!it.hasNext()) {
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, arrayList4);
                        break;
                    } else {
                        Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (it2.hasNext()) {
                                long j = ((AppData) next).timeAddedToBundle;
                                do {
                                    Object next2 = it2.next();
                                    long j2 = ((AppData) next2).timeAddedToBundle;
                                    if (j < j2) {
                                        next = next2;
                                        j = j2;
                                    }
                                } while (it2.hasNext());
                            }
                        }
                        AppData appData2 = (AppData) next;
                        if (appData2 != null) {
                            arrayList4.add(appData2);
                        }
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
