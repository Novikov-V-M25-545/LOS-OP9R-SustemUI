package com.android.systemui.statusbar.notification.row;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationGutsManager$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ExpandableNotificationRow f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        expandableNotificationRow.resetTranslation();
        expandableNotificationRow.updateContentAccessibilityImportanceForGuts(false);
    }
}
