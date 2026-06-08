package com.android.systemui.statusbar.notification.logging;

import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpsysTableLogger;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationMemoryDumper implements Dumpable {
    public final DumpManager dumpManager;
    public final NotifPipeline notificationPipeline;

    public NotificationMemoryDumper(DumpManager dumpManager, NotifPipeline notifPipeline) {
        this.dumpManager = dumpManager;
        this.notificationPipeline = notifPipeline;
    }

    public static String toKb(int i) {
        return i == 0 ? "--" : String.format("%.2f KB", Arrays.copyOf(new Object[]{Float.valueOf(i / 1024.0f)}, 1));
    }

    @Override // com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        Object next;
        String str;
        NotificationMemoryMeter notificationMemoryMeter = NotificationMemoryMeter.INSTANCE;
        Collection allNotifs = this.notificationPipeline.getAllNotifs();
        notificationMemoryMeter.getClass();
        final int i = 0;
        final int i2 = 1;
        List<NotificationMemoryUsage> listSortedWith = CollectionsKt.sortedWith(SequencesKt.toList(new TransformingSequence(CollectionsKt.asSequence(allNotifs), new NotificationMemoryMeter$$ExternalSyntheticLambda0())), ComparisonsKt___ComparisonsJvmKt.compareBy(new Function1() { // from class: com.android.systemui.statusbar.notification.logging.NotificationMemoryDumper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                NotificationMemoryUsage notificationMemoryUsage = (NotificationMemoryUsage) obj;
                switch (i) {
                    case 0:
                        return notificationMemoryUsage.packageName;
                    default:
                        return notificationMemoryUsage.notificationKey;
                }
            }
        }, new Function1() { // from class: com.android.systemui.statusbar.notification.logging.NotificationMemoryDumper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                NotificationMemoryUsage notificationMemoryUsage = (NotificationMemoryUsage) obj;
                switch (i2) {
                    case 0:
                        return notificationMemoryUsage.packageName;
                    default:
                        return notificationMemoryUsage.notificationKey;
                }
            }
        }));
        List listAsList = Arrays.asList("Package", "Small Icon", "Large Icon", "Style", "Style Icon", "Big Picture", "Extender", "Extras", "Custom View", "Key");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        for (NotificationMemoryUsage notificationMemoryUsage : listSortedWith) {
            String str2 = notificationMemoryUsage.packageName;
            NotificationObjectUsage notificationObjectUsage = notificationMemoryUsage.objectUsage;
            String kb = toKb(notificationObjectUsage.smallIcon);
            String kb2 = toKb(notificationObjectUsage.largeIcon);
            int i3 = notificationObjectUsage.style;
            if (i3 != -1000) {
                switch (i3) {
                    case 0:
                        str = "None";
                        break;
                    case 1:
                        str = "BigPicture";
                        break;
                    case 2:
                        str = "BigText";
                        break;
                    case 3:
                        str = "Call";
                        break;
                    case 4:
                        str = "DCustomView";
                        break;
                    case 5:
                        str = "Inbox";
                        break;
                    case 6:
                        str = "Media";
                        break;
                    case 7:
                        str = "Messaging";
                        break;
                    case 8:
                        str = "RankerGroup";
                        break;
                    default:
                        str = "Unknown";
                        break;
                }
            } else {
                str = "Unspecified";
            }
            arrayList.add(Arrays.asList(str2, kb, kb2, str, toKb(notificationObjectUsage.styleIcon), toKb(notificationObjectUsage.bigPicture), toKb(notificationObjectUsage.extender), toKb(notificationObjectUsage.extras), String.valueOf(notificationObjectUsage.hasCustomView), notificationMemoryUsage.notificationKey.replace('|', (char) 9474)));
        }
        Iterator it = listSortedWith.iterator();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (it.hasNext()) {
            NotificationObjectUsage notificationObjectUsage2 = ((NotificationMemoryUsage) it.next()).objectUsage;
            i4 += notificationObjectUsage2.smallIcon;
            i5 += notificationObjectUsage2.largeIcon;
            i6 += notificationObjectUsage2.styleIcon;
            i7 += notificationObjectUsage2.bigPicture;
            i8 += notificationObjectUsage2.extender;
            i9 += notificationObjectUsage2.extras;
        }
        new DumpsysTableLogger("Notification Object Usage", listAsList, CollectionsKt.plus((Iterable) Collections.singletonList(Arrays.asList("TOTALS", toKb(i4), toKb(i5), "", toKb(i6), toKb(i7), toKb(i8), toKb(i9), "", "")), (Collection) arrayList)).printTableData(printWriter);
        List listAsList2 = Arrays.asList("Package", "View Type", "Small Icon", "Large Icon", "Style Use", "Custom View", "Software Bitmaps", "Key");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listSortedWith) {
            if (!((NotificationMemoryUsage) obj).viewUsage.isEmpty()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            NotificationMemoryUsage notificationMemoryUsage2 = (NotificationMemoryUsage) obj2;
            List<NotificationViewUsage> list = notificationMemoryUsage2.viewUsage;
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (NotificationViewUsage notificationViewUsage : list) {
                arrayList4.add(Arrays.asList(notificationMemoryUsage2.packageName, notificationViewUsage.viewType.toString(), toKb(notificationViewUsage.smallIcon), toKb(notificationViewUsage.largeIcon), toKb(notificationViewUsage.style), toKb(notificationViewUsage.customViews), toKb(notificationViewUsage.softwareBitmapsPenalty), notificationMemoryUsage2.notificationKey.replace('|', (char) 9474)));
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList4, arrayList3);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : listSortedWith) {
            if (!((NotificationMemoryUsage) obj3).viewUsage.isEmpty()) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
        int size2 = arrayList5.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj4 = arrayList5.get(i11);
            i11++;
            Iterator it2 = ((NotificationMemoryUsage) obj4).viewUsage.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (((NotificationViewUsage) next).viewType == ViewType.TOTAL) {
                        break;
                    }
                } else {
                    next = null;
                }
            }
            arrayList6.add((NotificationViewUsage) next);
        }
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (NotificationViewUsage notificationViewUsage2 : CollectionsKt.filterNotNull(arrayList6)) {
            i13 += notificationViewUsage2.smallIcon;
            i16 += notificationViewUsage2.largeIcon;
            i12 += notificationViewUsage2.style;
            i14 += notificationViewUsage2.customViews;
            i15 += notificationViewUsage2.softwareBitmapsPenalty;
        }
        new DumpsysTableLogger("Notification View Usage", listAsList2, CollectionsKt.plus((Iterable) Collections.singletonList(Arrays.asList("TOTALS", "", toKb(i13), toKb(i16), toKb(i12), toKb(i14), toKb(i15), "")), (Collection) arrayList3)).printTableData(printWriter);
    }
}
