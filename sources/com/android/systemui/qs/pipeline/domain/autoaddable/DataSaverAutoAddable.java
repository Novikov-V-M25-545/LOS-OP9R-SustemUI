package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.statusbar.policy.DataSaverController$Listener;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DataSaverAutoAddable extends CallbackControllerAutoAddable {
    public final String description;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.DataSaverAutoAddable$getCallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DataSaverController$Listener {
        public /* synthetic */ ProducerScope $this_getCallback;
        public /* synthetic */ DataSaverAutoAddable this$0;

        @Override // com.android.systemui.statusbar.policy.DataSaverController$Listener
        public final void onDataSaverChanged(boolean z) {
            if (z) {
                this.this$0.sendAdd(this.$this_getCallback);
            }
        }
    }

    public DataSaverAutoAddable(DataSaverControllerImpl dataSaverControllerImpl) {
        super(dataSaverControllerImpl);
        this.description = "DataSaverAutoAddable (" + getAutoAddTracking() + ")";
    }

    @Override // com.android.systemui.qs.pipeline.domain.autoaddable.CallbackControllerAutoAddable
    public final Object getCallback(ProducerScope producerScope) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$this_getCallback = producerScope;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final String getDescription() {
        return this.description;
    }

    @Override // com.android.systemui.qs.pipeline.domain.autoaddable.CallbackControllerAutoAddable
    public final TileSpec getSpec() {
        return TileSpec.Companion.create("saver");
    }
}
