package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.service.controls.Control;
import com.android.systemui.controls.ControlStatus;
import com.android.systemui.controls.management.ControlsFavoritingActivity$loadControls$1$1;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl$seedFavorites$2;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsControllerImpl$refreshStatus$1 implements Runnable {
    public /* synthetic */ Object $componentName;
    public /* synthetic */ Object $control;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ControlsControllerImpl this$0;

    public /* synthetic */ ControlsControllerImpl$refreshStatus$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Map map = Favorites.favMap;
                if (Favorites.updateControls((ComponentName) this.$componentName, Collections.singletonList((Control) this.$control))) {
                    this.this$0.persistenceWrapper.storeFavorites(Favorites.getAllStructures());
                }
                break;
            case 1:
                Map map2 = Favorites.favMap;
                List structuresForComponent = Favorites.getStructuresForComponent((ComponentName) this.$componentName);
                ControlsControllerImpl controlsControllerImpl = this.this$0;
                ComponentName componentName = (ComponentName) this.$componentName;
                ArrayList arrayList = new ArrayList();
                Iterator it = structuresForComponent.iterator();
                while (true) {
                    int i = 0;
                    if (!it.hasNext()) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            arrayList2.add(((ControlStatus) obj).control.getControlId());
                        }
                        ControlsControllerKt$createLoadDataObject$1 controlsControllerKt$createLoadDataObject$1 = new ControlsControllerKt$createLoadDataObject$1();
                        controlsControllerKt$createLoadDataObject$1.allControls = arrayList;
                        controlsControllerKt$createLoadDataObject$1.favoritesIds = arrayList2;
                        controlsControllerKt$createLoadDataObject$1.errorOnLoad = true;
                        VarHandle.storeStoreFence();
                        ((ControlsFavoritingActivity$loadControls$1$1) this.$control).accept(controlsControllerKt$createLoadDataObject$1);
                    } else {
                        StructureInfo structureInfo = (StructureInfo) it.next();
                        List list = structureInfo.controls;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(controlsControllerImpl.createRemovedStatus(componentName, (ControlInfo) it2.next(), structureInfo.structure, false));
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList3, arrayList);
                    }
                    break;
                }
                break;
            default:
                this.this$0.seedFavoritesForComponents((List) this.$componentName, (DeviceControlsControllerImpl$seedFavorites$2) this.$control);
                break;
        }
    }
}
