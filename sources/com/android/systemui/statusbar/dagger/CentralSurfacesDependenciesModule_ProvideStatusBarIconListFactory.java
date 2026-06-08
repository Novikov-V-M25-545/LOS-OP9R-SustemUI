package com.android.systemui.statusbar.dagger;

import android.R;
import android.content.Context;
import com.android.systemui.statusbar.phone.ui.StatusBarIconList;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CentralSurfacesDependenciesModule_ProvideStatusBarIconListFactory implements Provider {
    public static StatusBarIconList provideStatusBarIconList(Context context) {
        String[] stringArray = context.getResources().getStringArray(R.array.config_toastCrossUserPackages);
        StatusBarIconList statusBarIconList = new StatusBarIconList();
        ArrayList arrayList = new ArrayList();
        statusBarIconList.mSlots = arrayList;
        statusBarIconList.mViewOnlySlots = Collections.unmodifiableList(arrayList);
        for (String str : stringArray) {
            statusBarIconList.mSlots.add(new StatusBarIconList.Slot(str));
        }
        VarHandle.storeStoreFence();
        return statusBarIconList;
    }
}
