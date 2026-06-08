package com.android.systemui.statusbar.notification.collection.notifcollection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotifEvent {
    public final String traceName;

    public NotifEvent(String str) {
        this.traceName = str;
    }

    public abstract void dispatchToListener(NotifCollectionListener notifCollectionListener);
}
