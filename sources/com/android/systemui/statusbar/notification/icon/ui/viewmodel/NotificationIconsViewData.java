package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import androidx.collection.ArrayMap;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.collections.EmptyList;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconsViewData {
    public final int iconLimit;
    public final LimitType limitType;
    public final List visibleIcons;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static Diff computeDifference(NotificationIconsViewData notificationIconsViewData, NotificationIconsViewData notificationIconsViewData2) {
            NotificationIconInfo notificationIconInfo;
            final int i = 0;
            Set set = SequencesKt.toSet(new TransformingSequence(CollectionsKt.asSequence(notificationIconsViewData2.visibleIcons), new Function1() { // from class: com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    NotificationIconInfo notificationIconInfo2 = (NotificationIconInfo) obj;
                    switch (i) {
                        case 0:
                            return notificationIconInfo2.notifKey;
                        case 1:
                            return notificationIconInfo2.notifKey;
                        default:
                            return NotificationIconsViewDataKt.access$getGroupInfo(notificationIconInfo2);
                    }
                }
            }));
            final int i2 = 1;
            Set set2 = SequencesKt.toSet(new TransformingSequence(CollectionsKt.asSequence(notificationIconsViewData.visibleIcons), new Function1() { // from class: com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    NotificationIconInfo notificationIconInfo2 = (NotificationIconInfo) obj;
                    switch (i2) {
                        case 0:
                            return notificationIconInfo2.notifKey;
                        case 1:
                            return notificationIconInfo2.notifKey;
                        default:
                            return NotificationIconsViewDataKt.access$getGroupInfo(notificationIconInfo2);
                    }
                }
            }));
            ArrayList arrayList = new ArrayList();
            Iterator it = set2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                String str2 = set.contains(str) ? null : str;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            List list = notificationIconsViewData2.visibleIcons;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!set2.contains(((NotificationIconInfo) obj).notifKey)) {
                    arrayList2.add(obj);
                }
            }
            final int i3 = 2;
            Set set3 = SequencesKt.toSet(new TransformingSequence(CollectionsKt.asSequence(notificationIconsViewData.visibleIcons), new Function1() { // from class: com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    NotificationIconInfo notificationIconInfo2 = (NotificationIconInfo) obj2;
                    switch (i3) {
                        case 0:
                            return notificationIconInfo2.notifKey;
                        case 1:
                            return notificationIconInfo2.notifKey;
                        default:
                            return NotificationIconsViewDataKt.access$getGroupInfo(notificationIconInfo2);
                    }
                }
            }));
            CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(arrayList2);
            NotificationIconsViewData$Companion$$ExternalSyntheticLambda3 notificationIconsViewData$Companion$$ExternalSyntheticLambda3 = new NotificationIconsViewData$Companion$$ExternalSyntheticLambda3();
            notificationIconsViewData$Companion$$ExternalSyntheticLambda3.f$0 = set3;
            VarHandle.storeStoreFence();
            FilteringSequence filteringSequenceFilter = SequencesKt.filter(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence, notificationIconsViewData$Companion$$ExternalSyntheticLambda3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = filteringSequenceFilter.iterator();
            while (true) {
                FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it2;
                if (!anonymousClass1.hasNext()) {
                    break;
                }
                Object next = anonymousClass1.next();
                String str3 = NotificationIconsViewDataKt.access$getGroupInfo((NotificationIconInfo) next).groupKey;
                Object arrayList3 = linkedHashMap.get(str3);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap.put(str3, arrayList3);
                }
                ((List) arrayList3).add(next);
            }
            ArrayMap arrayMap = new ArrayMap(null);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                List list2 = (List) entry.getValue();
                if (list2.size() != 1) {
                    list2 = null;
                }
                String str4 = (list2 == null || (notificationIconInfo = (NotificationIconInfo) list2.get(0)) == null) ? null : notificationIconInfo.notifKey;
                if (str4 != null) {
                    arrayMap.put(entry.getKey(), str4);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            int size = arrayList2.size();
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                arrayList4.add(((NotificationIconInfo) obj2).notifKey);
            }
            Diff diff = new Diff();
            diff.added = arrayList;
            diff.removed = arrayList4;
            diff.groupReplacements = arrayMap;
            VarHandle.storeStoreFence();
            return diff;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Diff {
        public List added;
        public ArrayMap groupReplacements;
        public List removed;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Diff)) {
                return false;
            }
            Diff diff = (Diff) obj;
            return this.added.equals(diff.added) && this.removed.equals(diff.removed) && this.groupReplacements.equals(diff.groupReplacements);
        }

        public final int hashCode() {
            return this.groupReplacements.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.removed, this.added.hashCode() * 31, 31);
        }

        public final String toString() {
            return "Diff(added=" + this.added + ", removed=" + this.removed + ", groupReplacements=" + this.groupReplacements + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LimitType {
        public static final /* synthetic */ LimitType[] $VALUES;
        public static final LimitType MaximumAmount;
        public static final LimitType MaximumIndex;

        static {
            LimitType limitType = new LimitType("MaximumAmount", 0);
            MaximumAmount = limitType;
            LimitType limitType2 = new LimitType("MaximumIndex", 1);
            MaximumIndex = limitType2;
            LimitType[] limitTypeArr = {limitType, limitType2};
            $VALUES = limitTypeArr;
            EnumEntriesKt.enumEntries(limitTypeArr);
        }

        public static LimitType valueOf(String str) {
            return (LimitType) Enum.valueOf(LimitType.class, str);
        }

        public static LimitType[] values() {
            return (LimitType[]) $VALUES.clone();
        }
    }

    public NotificationIconsViewData(List list, int i, LimitType limitType) {
        this.visibleIcons = list;
        this.iconLimit = i;
        this.limitType = limitType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationIconsViewData)) {
            return false;
        }
        NotificationIconsViewData notificationIconsViewData = (NotificationIconsViewData) obj;
        return Intrinsics.areEqual(this.visibleIcons, notificationIconsViewData.visibleIcons) && this.iconLimit == notificationIconsViewData.iconLimit && this.limitType == notificationIconsViewData.limitType;
    }

    public final int hashCode() {
        return this.limitType.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.iconLimit, this.visibleIcons.hashCode() * 31, 31);
    }

    public final String toString() {
        return "NotificationIconsViewData(visibleIcons=" + this.visibleIcons + ", iconLimit=" + this.iconLimit + ", limitType=" + this.limitType + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NotificationIconsViewData(List list, int i, int i2) {
        list = (i2 & 1) != 0 ? EmptyList.INSTANCE : list;
        this(list, (i2 & 2) != 0 ? list.size() : i, LimitType.MaximumAmount);
    }
}
