package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.statusbar.policy.CastController$Callback;
import com.android.systemui.statusbar.policy.CastControllerImpl;
import com.android.systemui.statusbar.policy.CastDevice;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CastAutoAddable extends CallbackControllerAutoAddable {
    public final CastControllerImpl controller;
    public final String description;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.CastAutoAddable$getCallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements CastController$Callback {
        public /* synthetic */ ProducerScope $this_getCallback;
        public /* synthetic */ CastAutoAddable this$0;

        @Override // com.android.systemui.statusbar.policy.CastController$Callback
        public final void onCastDevicesChanged() {
            CastAutoAddable castAutoAddable = this.this$0;
            List castDevices = castAutoAddable.controller.getCastDevices();
            if (castDevices.isEmpty()) {
                return;
            }
            Iterator it = castDevices.iterator();
            while (it.hasNext()) {
                if (((CastDevice) it.next()).isCasting) {
                    castAutoAddable.sendAdd(this.$this_getCallback);
                    return;
                }
            }
        }
    }

    public CastAutoAddable(CastControllerImpl castControllerImpl) {
        super(castControllerImpl);
        this.controller = castControllerImpl;
        this.description = "CastAutoAddable (" + getAutoAddTracking() + ")";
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
        return TileSpec.Companion.create("cast");
    }
}
