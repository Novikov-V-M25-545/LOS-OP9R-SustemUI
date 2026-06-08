package com.android.systemui.flags;

import com.android.systemui.util.DeviceConfigProxy;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ServerFlagReaderImpl {
    public DeviceConfigProxy deviceConfig;
    public Executor executor;
    public boolean isTestHarness;
    public List listeners;
    public ServerFlagReaderImpl$onPropertiesChangedListener$1 onPropertiesChangedListener;
}
