package com.android.systemui.keyboard.shortcut.domain.interactor;

import com.android.systemui.keyboard.shortcut.extensions.ShortcutKeyExtensionsKt;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ShortcutHelperCategoriesInteractor$shortcutCategories$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ShortcutHelperCategoriesInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperCategoriesInteractor$shortcutCategories$1(ShortcutHelperCategoriesInteractor shortcutHelperCategoriesInteractor, Continuation continuation) {
        super(5, continuation);
        this.this$0 = shortcutHelperCategoriesInteractor;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        ShortcutHelperCategoriesInteractor$shortcutCategories$1 shortcutHelperCategoriesInteractor$shortcutCategories$1 = new ShortcutHelperCategoriesInteractor$shortcutCategories$1(this.this$0, (Continuation) obj5);
        shortcutHelperCategoriesInteractor$shortcutCategories$1.L$0 = (List) obj;
        shortcutHelperCategoriesInteractor$shortcutCategories$1.L$1 = (List) obj2;
        shortcutHelperCategoriesInteractor$shortcutCategories$1.L$2 = (List) obj3;
        shortcutHelperCategoriesInteractor$shortcutCategories$1.Z$0 = zBooleanValue;
        return shortcutHelperCategoriesInteractor$shortcutCategories$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        List list2 = (List) this.L$1;
        Iterable iterable = (List) this.L$2;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ShortcutHelperCategoriesInteractor shortcutHelperCategoriesInteractor = this.this$0;
        List listPlus = CollectionsKt.plus((Iterable) list2, (Collection) list);
        if (!z) {
            iterable = EmptyList.INSTANCE;
        }
        List listPlus2 = CollectionsKt.plus(iterable, listPlus);
        shortcutHelperCategoriesInteractor.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : listPlus2) {
            ShortcutCategoryType shortcutCategoryType = ((ShortcutCategory) obj2).type;
            Object arrayList = linkedHashMap.get(shortcutCategoryType);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(shortcutCategoryType, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        Set setEntrySet = linkedHashMap.entrySet();
        int i = 10;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ShortcutCategoryType shortcutCategoryType2 = (ShortcutCategoryType) entry.getKey();
            List list3 = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(((ShortcutCategory) it2.next()).subCategories, arrayList3);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int size = arrayList3.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                String str = ((ShortcutSubCategory) obj3).label;
                Object arrayList4 = linkedHashMap2.get(str);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap2.put(str, arrayList4);
                }
                ((List) arrayList4).add(obj3);
            }
            Set setEntrySet2 = linkedHashMap2.entrySet();
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet2, i));
            Iterator it3 = setEntrySet2.iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                String str2 = (String) entry2.getKey();
                List list4 = (List) entry2.getValue();
                ArrayList arrayList6 = new ArrayList();
                Iterator it4 = list4.iterator();
                while (it4.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(((ShortcutSubCategory) it4.next()).shortcuts, arrayList6);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                int size2 = arrayList6.size();
                int i4 = i2;
                while (i4 < size2) {
                    Object obj4 = arrayList6.get(i4);
                    i4++;
                    String str3 = ((Shortcut) obj4).label;
                    Object arrayList7 = linkedHashMap3.get(str3);
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        linkedHashMap3.put(str3, arrayList7);
                    }
                    ((List) arrayList7).add(obj4);
                }
                Set<Map.Entry> setEntrySet3 = linkedHashMap3.entrySet();
                ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet3, i));
                for (Map.Entry entry3 : setEntrySet3) {
                    String str4 = (String) entry3.getKey();
                    List list5 = (List) entry3.getValue();
                    Shortcut shortcut = (Shortcut) list5.get(i2);
                    ArrayList arrayList9 = new ArrayList();
                    Iterator it5 = list5.iterator();
                    while (it5.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.addAll(((Shortcut) it5.next()).commands, arrayList9);
                    }
                    List listSortedWith = CollectionsKt.sortedWith(arrayList9, new ShortcutHelperCategoriesInteractor$groupShortcutsInSubcategory$lambda$10$$inlined$sortedBy$1());
                    ArrayList arrayList10 = new ArrayList();
                    Iterator it6 = list5.iterator();
                    while (it6.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.addAll(((Shortcut) it6.next()).commands, arrayList10);
                    }
                    String string = shortcutHelperCategoriesInteractor.context.getString(R.string.shortcut_helper_add_shortcut_dialog_placeholder);
                    String string2 = shortcutHelperCategoriesInteractor.context.getString(R.string.shortcut_helper_key_combinations_and_conjunction);
                    String string3 = shortcutHelperCategoriesInteractor.context.getString(R.string.shortcut_helper_key_combinations_or_separator);
                    StringBuilder sb = new StringBuilder();
                    Iterator it7 = it;
                    sb.append(str4 + ", " + string);
                    int size3 = arrayList10.size();
                    Iterator it8 = it3;
                    int i5 = 0;
                    int i6 = 0;
                    while (i5 < size3) {
                        Object obj5 = arrayList10.get(i5);
                        i5++;
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                            throw null;
                        }
                        int i8 = size3;
                        ShortcutCommand shortcutCommand = (ShortcutCommand) obj5;
                        if (i6 > 0) {
                            sb.append(", " + string3);
                        }
                        Iterator it9 = shortcutCommand.keys.iterator();
                        int i9 = 0;
                        while (it9.hasNext()) {
                            Object next = it9.next();
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                throw null;
                            }
                            Iterator it10 = it9;
                            ShortcutKey shortcutKey = (ShortcutKey) next;
                            ArrayList arrayList11 = arrayList10;
                            if (i9 > 0) {
                                sb.append(" " + string2);
                            }
                            String contentDescription = ShortcutKeyExtensionsKt.toContentDescription(shortcutKey, shortcutHelperCategoriesInteractor.context);
                            if (contentDescription != null) {
                                sb.append(" ".concat(contentDescription));
                            }
                            arrayList10 = arrayList11;
                            i9 = i10;
                            it9 = it10;
                        }
                        i6 = i7;
                        size3 = i8;
                    }
                    arrayList8.add(new Shortcut(shortcut.label, listSortedWith, shortcut.icon, sb.toString(), shortcut.isCustomizable, shortcut.pkgName, shortcut.className));
                    it = it7;
                    it3 = it8;
                    i2 = 0;
                }
                arrayList5.add(new ShortcutSubCategory(str2, arrayList8));
                it = it;
                i = 10;
                i2 = 0;
            }
            arrayList2.add(new ShortcutCategory(shortcutCategoryType2, arrayList5));
            it = it;
            i = 10;
        }
        return arrayList2;
    }
}
