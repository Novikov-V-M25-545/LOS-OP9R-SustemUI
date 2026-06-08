package com.android.systemui.temporarydisplay;

import com.android.internal.logging.InstanceId;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TemporaryViewInfo {
    public abstract String getId();

    public abstract InstanceId getInstanceId();

    public abstract ViewPriority getPriority();

    public int getTimeoutMs() {
        return 10000;
    }

    public abstract String getWakeReason();

    public abstract String getWindowTitle();
}
