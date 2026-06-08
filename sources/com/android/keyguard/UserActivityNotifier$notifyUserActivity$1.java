package com.android.keyguard;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserActivityNotifier$notifyUserActivity$1 implements Runnable {
    public /* synthetic */ int $event;
    public /* synthetic */ long $timeOfActivity;
    public /* synthetic */ UserActivityNotifier this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.powerManager.userActivity(this.$timeOfActivity, this.$event, 0);
    }
}
