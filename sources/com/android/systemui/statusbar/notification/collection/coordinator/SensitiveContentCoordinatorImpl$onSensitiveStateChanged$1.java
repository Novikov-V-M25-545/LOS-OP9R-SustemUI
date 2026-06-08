package com.android.systemui.statusbar.notification.collection.coordinator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensitiveContentCoordinatorImpl$onSensitiveStateChanged$1 implements Runnable {
    public /* synthetic */ SensitiveContentCoordinatorImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.invalidateList("onSensitiveStateChanged");
    }
}
