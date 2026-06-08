package com.android.systemui.qs;

import android.content.Context;
import android.content.pm.UserInfo;
import com.android.systemui.settings.UserTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FgsManagerControllerImpl$userTrackerCallback$1 implements UserTracker.Callback {
    public /* synthetic */ FgsManagerControllerImpl this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
        FgsManagerControllerImpl fgsManagerControllerImpl = this.this$0;
        synchronized (fgsManagerControllerImpl.lock) {
            try {
                fgsManagerControllerImpl.currentProfileIds.clear();
                Set set = fgsManagerControllerImpl.currentProfileIds;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
                }
                set.addAll(arrayList);
                fgsManagerControllerImpl.lastNumberOfVisiblePackages = 0;
                fgsManagerControllerImpl.updateNumberOfVisibleRunningPackagesLocked();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
    }
}
