package com.android.wifitrackerlib;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BaseWifiTracker$WifiTrackerLifecycleObserver implements LifecycleObserver {
    public /* synthetic */ WifiPickerTracker this$0;

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        this.this$0.onStart();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        this.this$0.onStop();
    }
}
