package com.android.systemui.recordissue;

import android.app.AlertDialog;
import android.widget.TextView;
import com.android.traceur.PresetTraceConfigs;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CustomTraceSettingsDialogDelegate$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ CustomTraceSettingsDialogDelegate f$0;
    public /* synthetic */ TextView f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CustomTraceSettingsDialogDelegate customTraceSettingsDialogDelegate = this.f$0;
        TextView textView = this.f$1;
        AlertDialog.Builder builder = (AlertDialog.Builder) obj;
        Set set = customTraceSettingsDialogDelegate.builder.tags;
        if (set == null) {
            set = PresetTraceConfigs.getDefaultConfig().tags;
        }
        Set<String> set2 = customTraceSettingsDialogDelegate.tagTitles;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (String str : set2) {
            linkedHashMap.put(str, Boolean.valueOf(set.contains(StringsKt.substringBefore$default(str, ": "))));
        }
        int i = 0;
        String[] strArr = (String[]) linkedHashMap.keySet().toArray(new String[0]);
        Collection collectionValues = linkedHashMap.values();
        boolean[] zArr = new boolean[collectionValues.size()];
        Iterator it = collectionValues.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            zArr[i2] = ((Boolean) it.next()).booleanValue();
            i2++;
        }
        Set setEntrySet = linkedHashMap.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setEntrySet) {
            if (((Boolean) ((Map.Entry) obj2).getValue()).booleanValue()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            arrayList2.add(StringsKt.substringAfter$default((String) ((Map.Entry) obj3).getKey(), ": "));
        }
        Set mutableSet = CollectionsKt.toMutableSet(arrayList2);
        set.getClass();
        Set mutableSet2 = CollectionsKt.toMutableSet(set);
        CustomTraceSettingsDialogDelegate$showCategorySelector$1$1 customTraceSettingsDialogDelegate$showCategorySelector$1$1 = new CustomTraceSettingsDialogDelegate$showCategorySelector$1$1();
        customTraceSettingsDialogDelegate$showCategorySelector$1$1.$titles = strArr;
        customTraceSettingsDialogDelegate$showCategorySelector$1$1.$newTags = mutableSet2;
        customTraceSettingsDialogDelegate$showCategorySelector$1$1.$checkedTitleSuffixes = mutableSet;
        VarHandle.storeStoreFence();
        builder.setMultiChoiceItems(strArr, zArr, customTraceSettingsDialogDelegate$showCategorySelector$1$1);
        CustomTraceSettingsDialogDelegate$showCategorySelector$1$2 customTraceSettingsDialogDelegate$showCategorySelector$1$2 = new CustomTraceSettingsDialogDelegate$showCategorySelector$1$2();
        customTraceSettingsDialogDelegate$showCategorySelector$1$2.$root = textView;
        customTraceSettingsDialogDelegate$showCategorySelector$1$2.$checkedTitleSuffixes = mutableSet;
        customTraceSettingsDialogDelegate$showCategorySelector$1$2.this$0 = customTraceSettingsDialogDelegate;
        customTraceSettingsDialogDelegate$showCategorySelector$1$2.$newTags = mutableSet2;
        VarHandle.storeStoreFence();
        builder.setPositiveButton(R.string.save, customTraceSettingsDialogDelegate$showCategorySelector$1$2);
        CustomTraceSettingsDialogDelegate$showCategorySelector$1$3 customTraceSettingsDialogDelegate$showCategorySelector$1$3 = new CustomTraceSettingsDialogDelegate$showCategorySelector$1$3();
        customTraceSettingsDialogDelegate$showCategorySelector$1$3.$root = textView;
        customTraceSettingsDialogDelegate$showCategorySelector$1$3.$this_showDialog = builder;
        customTraceSettingsDialogDelegate$showCategorySelector$1$3.this$0 = customTraceSettingsDialogDelegate;
        VarHandle.storeStoreFence();
        builder.setNeutralButton(R.string.restore_default, customTraceSettingsDialogDelegate$showCategorySelector$1$3);
        builder.setNegativeButton(R.string.cancel, CustomTraceSettingsDialogDelegate$showCategorySelector$1$4.INSTANCE);
        return Unit.INSTANCE;
    }
}
