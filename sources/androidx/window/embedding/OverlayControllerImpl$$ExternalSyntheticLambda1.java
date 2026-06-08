package androidx.window.embedding;

import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OverlayControllerImpl$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ OverlayControllerImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OverlayControllerImpl overlayControllerImpl = this.f$0;
        List list = (List) obj;
        ReentrantLock reentrantLock = overlayControllerImpl.globalLock;
        reentrantLock.lock();
        try {
            Set setKeySet = overlayControllerImpl.overlayTagToContainerMap.keySet();
            overlayControllerImpl.overlayTagToContainerMap.clear();
            ArrayMap arrayMap = overlayControllerImpl.overlayTagToContainerMap;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((androidx.window.extensions.embedding.ActivityStack) obj2).getTag() != null) {
                    arrayList.add(obj2);
                }
            }
            List<androidx.window.extensions.embedding.ActivityStack> list2 = CollectionsKt.toList(arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (androidx.window.extensions.embedding.ActivityStack activityStack : list2) {
                String tag = activityStack.getTag();
                tag.getClass();
                arrayList2.add(new Pair(tag, activityStack));
            }
            MapsKt.putAll(arrayMap, arrayList2);
            overlayControllerImpl.cleanUpDismissedOverlayContainerRecords(setKeySet);
            reentrantLock.unlock();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
