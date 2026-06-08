package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.wm.shell.windowdecor.viewholder.AppHandleIdentifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandlesViewModel$_appHandleBounds$1$listener$1 {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ int $thisDisplayId;

    public final void onAppHandlesUpdated(Map map) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Collection collectionValues = map.values();
        int i = this.$thisDisplayId;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((AppHandleIdentifier) obj).displayId == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((AppHandleIdentifier) obj2).rect);
        }
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(arrayList2);
    }
}
