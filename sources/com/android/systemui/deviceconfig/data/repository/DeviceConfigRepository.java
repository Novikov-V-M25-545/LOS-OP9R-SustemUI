package com.android.systemui.deviceconfig.data.repository;

import com.android.systemui.util.DeviceConfigProxy;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceConfigRepository {
    public CoroutineDispatcher backgroundDispatcher;
    public Executor backgroundExecutor;
    public DeviceConfigProxy dataSource;
}
