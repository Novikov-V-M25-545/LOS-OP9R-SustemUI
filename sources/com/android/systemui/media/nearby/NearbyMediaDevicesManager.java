package com.android.systemui.media.nearby;

import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.CommandQueue;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NearbyMediaDevicesManager implements CoreStartable {
    public final CommandQueue commandQueue;
    public final NearbyMediaDevicesManager$commandQueueCallbacks$1 commandQueueCallbacks;
    public final NearbyMediaDevicesManager$deathRecipient$1 deathRecipient;
    public final NearbyMediaDevicesLogger logger;
    public final List providers = new ArrayList();
    public final List activeCallbacks = new ArrayList();

    public NearbyMediaDevicesManager(CommandQueue commandQueue, NearbyMediaDevicesLogger nearbyMediaDevicesLogger) {
        this.commandQueue = commandQueue;
        this.logger = nearbyMediaDevicesLogger;
        NearbyMediaDevicesManager$commandQueueCallbacks$1 nearbyMediaDevicesManager$commandQueueCallbacks$1 = new NearbyMediaDevicesManager$commandQueueCallbacks$1();
        nearbyMediaDevicesManager$commandQueueCallbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.commandQueueCallbacks = nearbyMediaDevicesManager$commandQueueCallbacks$1;
        NearbyMediaDevicesManager$deathRecipient$1 nearbyMediaDevicesManager$deathRecipient$1 = new NearbyMediaDevicesManager$deathRecipient$1();
        nearbyMediaDevicesManager$deathRecipient$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.deathRecipient = nearbyMediaDevicesManager$deathRecipient$1;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.commandQueue.addCallback((CommandQueue.Callbacks) this.commandQueueCallbacks);
    }
}
