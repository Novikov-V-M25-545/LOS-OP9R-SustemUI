package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import com.android.systemui.statusbar.notification.collection.ListEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultNotifBundler extends NotifBundler {
    public static final DefaultNotifBundler INSTANCE = new DefaultNotifBundler("DefaultNotifBundler");

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler
    public final String getBundleIdOrNull(ListEntry listEntry) {
        return null;
    }
}
