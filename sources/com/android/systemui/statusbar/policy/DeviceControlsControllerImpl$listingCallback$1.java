package com.android.systemui.statusbar.policy;

import android.content.ComponentName;
import android.content.SharedPreferences;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceControlsControllerImpl$listingCallback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ DeviceControlsControllerImpl this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        if (list.isEmpty()) {
            return;
        }
        DeviceControlsControllerImpl deviceControlsControllerImpl = this.this$0;
        String[] stringArray = deviceControlsControllerImpl.context.getResources().getStringArray(R.array.config_controlsPreferredPackages);
        SharedPreferences sharedPreferences = ((UserTrackerImpl) deviceControlsControllerImpl.userContextProvider).getUserContext().getSharedPreferences("controls_prefs", 0);
        Set<String> set = EmptySet.INSTANCE;
        Set<String> stringSet = sharedPreferences.getStringSet("SeedingCompleted", set);
        if (stringSet != null) {
            set = stringSet;
        }
        ControlsController controlsController = (ControlsController) deviceControlsControllerImpl.controlsComponent.controlsController.get();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < Math.min(2, stringArray.length); i++) {
            String str = stringArray[i];
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) it.next();
                if (str.equals(controlsServiceInfo.componentName.getPackageName()) && !set.contains(str)) {
                    ComponentName componentName = controlsServiceInfo.componentName;
                    ((ControlsControllerImpl) controlsController).getClass();
                    if (((ArrayList) Favorites.getControlsForComponent(componentName)).size() > 0) {
                        DeviceControlsControllerImpl.addPackageToSeededSet(sharedPreferences, str);
                    } else if (controlsServiceInfo.panelActivity != null) {
                        DeviceControlsControllerImpl.addPackageToSeededSet(sharedPreferences, str);
                    } else {
                        arrayList.add(controlsServiceInfo.componentName);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        DeviceControlsControllerImpl$seedFavorites$2 deviceControlsControllerImpl$seedFavorites$2 = new DeviceControlsControllerImpl$seedFavorites$2();
        deviceControlsControllerImpl$seedFavorites$2.this$0 = deviceControlsControllerImpl;
        deviceControlsControllerImpl$seedFavorites$2.$prefs = sharedPreferences;
        VarHandle.storeStoreFence();
        ((ControlsControllerImpl) controlsController).seedFavoritesForComponents(arrayList, deviceControlsControllerImpl$seedFavorites$2);
    }
}
