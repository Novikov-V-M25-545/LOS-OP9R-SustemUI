package com.android.systemui;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl;
import com.android.systemui.process.ProcessWrapper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class SystemUISecondaryUserService extends Service {
    public final ProcessWrapper mProcessWrapper;

    public SystemUISecondaryUserService(ProcessWrapper processWrapper) {
        this.mProcessWrapper = processWrapper;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.mProcessWrapper.getClass();
        if (!ProcessWrapper.isSystemUser()) {
            ((SystemUIApplicationImpl) getApplication()).startSecondaryUserServicesIfNeeded();
        } else {
            Log.w("SysUISecondaryService", "SecondaryServices started for System User. Stopping it.");
            stopSelf();
        }
    }
}
