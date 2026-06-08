package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceEntryFaceAuthRepositoryKt {
    public static final DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1 access$andAllFlows(List list, String str, TableLogBuffer tableLogBuffer) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((Flow) ((Pair) it.next()).getFirst());
        }
        Flow[] flowArr = (Flow[]) CollectionsKt.toList(arrayList).toArray(new Flow[0]);
        DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1 deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1 = new DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1();
        deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1.$flowArray$inlined = flowArr;
        deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1.$tableLogBuffer$inlined = tableLogBuffer;
        deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1.$combinedLoggingInfo$inlined = str;
        deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1.$this_andAllFlows$inlined = list;
        VarHandle.storeStoreFence();
        return deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1;
    }

    public static final DeviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1 access$isFalse(Flow flow) {
        DeviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1 deviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1 = new DeviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1();
        deviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return deviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1;
    }
}
