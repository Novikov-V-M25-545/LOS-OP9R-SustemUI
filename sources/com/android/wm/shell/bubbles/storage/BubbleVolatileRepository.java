package com.android.wm.shell.bubbles.storage;

import android.content.pm.LauncherApps;
import android.os.UserHandle;
import android.util.SparseArray;
import com.android.wm.shell.bubbles.ShortcutKey;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleVolatileRepository {
    public int capacity;
    public SparseArray entitiesByUser;
    public LauncherApps launcherApps;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.storage.BubbleVolatileRepository$removeBubblesForUserWithParent$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ int $userId;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return ((BubbleEntity) obj).userId == this.$userId;
        }
    }

    public final synchronized void addBubbles(int i, List list) {
        try {
            if (list.isEmpty()) {
                return;
            }
            List entities = getEntities(i);
            List listTakeLast = CollectionsKt.takeLast(this.capacity, list);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listTakeLast) {
                BubbleVolatileRepository$removeBubbles$1$1 bubbleVolatileRepository$removeBubbles$1$1 = new BubbleVolatileRepository$removeBubbles$1$1(1);
                bubbleVolatileRepository$removeBubbles$1$1.$b = (BubbleEntity) obj;
                VarHandle.storeStoreFence();
                if (!entities.removeIf(bubbleVolatileRepository$removeBubbles$1$1)) {
                    arrayList.add(obj);
                }
            }
            int size = (entities.size() + listTakeLast.size()) - this.capacity;
            if (size > 0) {
                uncache(CollectionsKt.take(entities, size));
                entities = new ArrayList(CollectionsKt.drop(entities, size));
            }
            entities.addAll(listTakeLast);
            this.entitiesByUser.put(i, entities);
            cache(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void cache(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            BubbleEntity bubbleEntity = (BubbleEntity) obj;
            ShortcutKey shortcutKey = new ShortcutKey(bubbleEntity.userId, bubbleEntity.packageName);
            Object arrayList = linkedHashMap.get(shortcutKey);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(shortcutKey, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ShortcutKey shortcutKey2 = (ShortcutKey) entry.getKey();
            List list2 = (List) entry.getValue();
            LauncherApps launcherApps = this.launcherApps;
            String str = shortcutKey2.pkg;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((BubbleEntity) it.next()).shortcutId);
            }
            launcherApps.cacheShortcuts(str, arrayList2, UserHandle.of(shortcutKey2.userId), 1);
        }
    }

    public final synchronized List getEntities(int i) {
        List arrayList;
        arrayList = (List) this.entitiesByUser.get(i);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.entitiesByUser.put(i, arrayList);
        }
        return arrayList;
    }

    public final synchronized boolean removeBubblesForUserWithParent(int i, int i2) {
        if (this.entitiesByUser.get(i2) == null) {
            return false;
        }
        List list = (List) this.entitiesByUser.get(i2);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$userId = i;
        VarHandle.storeStoreFence();
        return list.removeIf(anonymousClass1);
    }

    public final void uncache(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            BubbleEntity bubbleEntity = (BubbleEntity) obj;
            ShortcutKey shortcutKey = new ShortcutKey(bubbleEntity.userId, bubbleEntity.packageName);
            Object arrayList = linkedHashMap.get(shortcutKey);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(shortcutKey, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ShortcutKey shortcutKey2 = (ShortcutKey) entry.getKey();
            List list2 = (List) entry.getValue();
            LauncherApps launcherApps = this.launcherApps;
            String str = shortcutKey2.pkg;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((BubbleEntity) it.next()).shortcutId);
            }
            launcherApps.uncacheShortcuts(str, arrayList2, UserHandle.of(shortcutKey2.userId), 1);
        }
    }

    public static /* synthetic */ void getCapacity$annotations() {
    }
}
