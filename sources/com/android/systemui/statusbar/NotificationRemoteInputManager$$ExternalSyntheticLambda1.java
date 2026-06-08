package com.android.systemui.statusbar;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.view.View;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRemoteInputManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ NotificationRemoteInputManager f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ RemoteInput[] f$2;
    public /* synthetic */ RemoteInput f$3;
    public /* synthetic */ PendingIntent f$4;
    public /* synthetic */ NotificationEntry.EditedSuggestionInfo f$5;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.activateRemoteInputOnExpanded(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
    }
}
