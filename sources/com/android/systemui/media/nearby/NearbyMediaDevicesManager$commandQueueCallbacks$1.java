package com.android.systemui.media.nearby;

import android.media.INearbyMediaDevicesProvider;
import android.media.INearbyMediaDevicesUpdateCallback;
import android.os.RemoteException;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.CommandQueue;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NearbyMediaDevicesManager$commandQueueCallbacks$1 implements CommandQueue.Callbacks {
    public /* synthetic */ NearbyMediaDevicesManager this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void registerNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) throws RemoteException {
        NearbyMediaDevicesManager nearbyMediaDevicesManager = this.this$0;
        if (nearbyMediaDevicesManager.providers.contains(iNearbyMediaDevicesProvider)) {
            return;
        }
        Iterator it = nearbyMediaDevicesManager.activeCallbacks.iterator();
        while (it.hasNext()) {
            iNearbyMediaDevicesProvider.registerNearbyDevicesCallback((INearbyMediaDevicesUpdateCallback) it.next());
        }
        nearbyMediaDevicesManager.providers.add(iNearbyMediaDevicesProvider);
        NearbyMediaDevicesLogger nearbyMediaDevicesLogger = nearbyMediaDevicesManager.logger;
        int size = ((ArrayList) nearbyMediaDevicesManager.providers).size();
        LogBuffer logBuffer = nearbyMediaDevicesLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NearbyMediaDevices", LogLevel.DEBUG, new NearbyMediaDevicesLogger$$ExternalSyntheticLambda0(2), null);
        ((LogMessageImpl) logMessageObtain).int1 = size;
        logBuffer.commit(logMessageObtain);
        iNearbyMediaDevicesProvider.asBinder().linkToDeath(nearbyMediaDevicesManager.deathRecipient, 0);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void unregisterNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) {
        NearbyMediaDevicesManager nearbyMediaDevicesManager = this.this$0;
        if (nearbyMediaDevicesManager.providers.remove(iNearbyMediaDevicesProvider)) {
            NearbyMediaDevicesLogger nearbyMediaDevicesLogger = nearbyMediaDevicesManager.logger;
            int size = ((ArrayList) nearbyMediaDevicesManager.providers).size();
            LogBuffer logBuffer = nearbyMediaDevicesLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("NearbyMediaDevices", LogLevel.DEBUG, new NearbyMediaDevicesLogger$$ExternalSyntheticLambda0(1), null);
            ((LogMessageImpl) logMessageObtain).int1 = size;
            logBuffer.commit(logMessageObtain);
        }
    }
}
