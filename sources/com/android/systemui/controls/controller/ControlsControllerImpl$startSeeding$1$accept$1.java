package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.service.controls.Control;
import android.util.ArrayMap;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl$seedFavorites$2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsControllerImpl$startSeeding$1$accept$1 implements Runnable {
    public /* synthetic */ DeviceControlsControllerImpl$seedFavorites$2 $callback;
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ List $controls;
    public /* synthetic */ boolean $didAnyFail;
    public /* synthetic */ List $remaining;
    public /* synthetic */ ControlsControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ArrayMap arrayMap = new ArrayMap();
        for (Control control : this.$controls) {
            CharSequence structure = control.getStructure();
            if (structure == null) {
                structure = "";
            }
            List arrayList = (List) arrayMap.get(structure);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (arrayList.size() < 6) {
                arrayList.add(new ControlInfo(control.getControlId(), control.getTitle(), control.getSubtitle(), control.getDeviceType()));
                arrayMap.put(structure, arrayList);
            }
        }
        ComponentName componentName = this.$componentName;
        for (Map.Entry entry : arrayMap.entrySet()) {
            CharSequence charSequence = (CharSequence) entry.getKey();
            List list = (List) entry.getValue();
            Map map = Favorites.favMap;
            charSequence.getClass();
            list.getClass();
            Favorites.replaceControls(new StructureInfo(componentName, charSequence, list));
        }
        this.this$0.persistenceWrapper.storeFavorites(Favorites.getAllStructures());
        this.$callback.accept(new SeedResponse(this.$componentName.getPackageName(), true));
        this.this$0.startSeeding(this.$remaining, this.$callback, this.$didAnyFail);
    }
}
