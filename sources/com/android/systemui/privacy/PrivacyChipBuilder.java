package com.android.systemui.privacy;

import android.content.Context;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyChipBuilder {
    public final Context context;
    public final String lastSeparator;
    public final String separator;
    public final List types;

    public PrivacyChipBuilder(Context context, List list) {
        this.context = context;
        this.separator = context.getString(R.string.ongoing_privacy_dialog_separator);
        this.lastSeparator = context.getString(R.string.ongoing_privacy_dialog_last_separator);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PrivacyItem privacyItem = (PrivacyItem) it.next();
            PrivacyApplication privacyApplication = privacyItem.application;
            Object arrayList = linkedHashMap.get(privacyApplication);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(privacyApplication, arrayList);
            }
            ((List) arrayList).add(privacyItem.privacyType);
        }
        final int i = 0;
        final int i2 = 1;
        CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap), ComparisonsKt___ComparisonsJvmKt.compareBy(new Function1() { // from class: com.android.systemui.privacy.PrivacyChipBuilder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pair = (Pair) obj;
                switch (i) {
                    case 0:
                        return Integer.valueOf(-((List) pair.getSecond()).size());
                    default:
                        return CollectionsKt.minOrNull((Iterable) pair.getSecond());
                }
            }
        }, new Function1() { // from class: com.android.systemui.privacy.PrivacyChipBuilder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pair = (Pair) obj;
                switch (i2) {
                    case 0:
                        return Integer.valueOf(-((List) pair.getSecond()).size());
                    default:
                        return CollectionsKt.minOrNull((Iterable) pair.getSecond());
                }
            }
        }));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((PrivacyItem) it2.next()).privacyType);
        }
        this.types = CollectionsKt.sorted(CollectionsKt.distinct(arrayList2));
    }

    public final String joinTypes() {
        int size = this.types.size();
        if (size == 0) {
            return "";
        }
        if (size == 1) {
            return ((PrivacyType) this.types.get(0)).getName(this.context);
        }
        List list = this.types;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PrivacyType) it.next()).getName(this.context));
        }
        List listSubList = arrayList.subList(0, arrayList.size() - 1);
        StringBuilder sb = new StringBuilder();
        CollectionsKt.joinTo$default(listSubList, sb, this.separator, null, 124);
        sb.append(this.lastSeparator);
        sb.append(CollectionsKt.last(arrayList));
        return sb.toString();
    }
}
