package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconContainerViewBinderKt$iconViewStoreBy$1 implements NotificationIconContainerViewBinder.IconViewStore {
    public /* synthetic */ Function1 $block;
    public /* synthetic */ NotifPipeline $this_iconViewStoreBy;

    @Override // com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.IconViewStore
    public final StatusBarIconView iconView(String str) {
        IconPack iconPack;
        IconPack iconPack2;
        Function1 function1 = this.$block;
        NotifPipeline notifPipeline = this.$this_iconViewStoreBy;
        BundleEntry bundleEntry = (BundleEntry) notifPipeline.mShadeListBuilder.mIdToBundleEntry.get(str);
        if (bundleEntry == null) {
            String str2 = BundleCoordinator.debugBundleAppName;
        }
        if (bundleEntry == null) {
            NotificationEntry entry = notifPipeline.mNotifCollection.getEntry(str);
            if (entry == null || (iconPack = entry.mIcons) == null) {
                return null;
            }
            return (StatusBarIconView) function1.invoke(iconPack);
        }
        BundleEntry bundleEntry2 = (BundleEntry) notifPipeline.mShadeListBuilder.mIdToBundleEntry.get(str);
        if (bundleEntry2 == null) {
            String str3 = BundleCoordinator.debugBundleAppName;
        }
        if (bundleEntry2 == null || (iconPack2 = bundleEntry2.icons) == null) {
            return null;
        }
        return (StatusBarIconView) function1.invoke(iconPack2);
    }
}
