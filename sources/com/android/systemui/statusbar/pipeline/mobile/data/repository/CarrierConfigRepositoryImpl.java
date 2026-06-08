package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import android.content.IntentFilter;
import android.os.PersistableBundle;
import android.telephony.CarrierConfigManager;
import android.util.SparseArray;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig$$ExternalSyntheticLambda0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CarrierConfigRepositoryImpl implements Dumpable {
    public final CarrierConfigManager carrierConfigManager;
    public final CarrierConfigRepositoryImpl$special$$inlined$mapNotNull$1 carrierConfigStream;
    public final SparseArray configs;
    public final Lazy defaultConfig$delegate = LazyKt__LazyJVMKt.lazy(new CarrierConfigRepositoryImpl$$ExternalSyntheticLambda0());
    public final Lazy defaultConfigForLogs$delegate;
    public boolean isListening;

    public CarrierConfigRepositoryImpl(BroadcastDispatcher broadcastDispatcher, CarrierConfigManager carrierConfigManager, DumpManager dumpManager, MobileInputLogger mobileInputLogger) {
        this.carrierConfigManager = carrierConfigManager;
        CarrierConfigRepositoryImpl$$ExternalSyntheticLambda1 carrierConfigRepositoryImpl$$ExternalSyntheticLambda1 = new CarrierConfigRepositoryImpl$$ExternalSyntheticLambda1();
        carrierConfigRepositoryImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.defaultConfigForLogs$delegate = LazyKt__LazyJVMKt.lazy(carrierConfigRepositoryImpl$$ExternalSyntheticLambda1);
        this.configs = new SparseArray();
        dumpManager.registerNormalDumpable(this);
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.telephony.action.CARRIER_CONFIG_CHANGED"), null, new CarrierConfigRepositoryImpl$$ExternalSyntheticLambda2(), 14), new CarrierConfigRepositoryImpl$carrierConfigStream$2(mobileInputLogger, null));
        CarrierConfigRepositoryImpl$special$$inlined$filter$1 carrierConfigRepositoryImpl$special$$inlined$filter$1 = new CarrierConfigRepositoryImpl$special$$inlined$filter$1();
        carrierConfigRepositoryImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        VarHandle.storeStoreFence();
        CarrierConfigRepositoryImpl$special$$inlined$mapNotNull$1 carrierConfigRepositoryImpl$special$$inlined$mapNotNull$1 = new CarrierConfigRepositoryImpl$special$$inlined$mapNotNull$1();
        carrierConfigRepositoryImpl$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = carrierConfigRepositoryImpl$special$$inlined$filter$1;
        carrierConfigRepositoryImpl$special$$inlined$mapNotNull$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.carrierConfigStream = carrierConfigRepositoryImpl$special$$inlined$mapNotNull$1;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "isListening: ", this.isListening);
        if (this.configs.size() == 0) {
            printWriter.println("no carrier configs loaded");
            return;
        }
        printWriter.println("Carrier configs by subId");
        SparseArray sparseArray = this.configs;
        int i = 0;
        while (true) {
            if (!(i < sparseArray.size())) {
                printWriter.println("Default config:");
                printWriter.println("  " + ((SystemUiCarrierConfig) this.defaultConfigForLogs$delegate.getValue()));
                return;
            }
            int i2 = i + 1;
            int iKeyAt = sparseArray.keyAt(i);
            printWriter.println("  subId=" + iKeyAt);
            SystemUiCarrierConfig systemUiCarrierConfig = (SystemUiCarrierConfig) this.configs.get(iKeyAt);
            if (systemUiCarrierConfig == null) {
                printWriter.println("    config=null (config was removed during dump)");
            } else {
                printWriter.println("    config=".concat(systemUiCarrierConfig.isUsingDefault ? "using defaults" : CollectionsKt.joinToString$default(systemUiCarrierConfig.trackedConfigs, null, null, null, new SystemUiCarrierConfig$$ExternalSyntheticLambda0(1), 31)));
            }
            i = i2;
        }
    }

    public final SystemUiCarrierConfig getOrCreateConfigForSubId(Integer num) {
        int iIntValue = num != null ? num.intValue() : -1;
        Object obj = this.configs.get(iIntValue);
        Object obj2 = obj;
        if (obj == null) {
            SystemUiCarrierConfig systemUiCarrierConfig = new SystemUiCarrierConfig((PersistableBundle) this.defaultConfig$delegate.getValue());
            CarrierConfigManager carrierConfigManager = this.carrierConfigManager;
            PersistableBundle configForSubId = carrierConfigManager != null ? carrierConfigManager.getConfigForSubId(iIntValue) : null;
            if (configForSubId != null) {
                systemUiCarrierConfig.processNewCarrierConfig(configForSubId);
            }
            this.configs.put(iIntValue, systemUiCarrierConfig);
            obj2 = systemUiCarrierConfig;
        }
        return (SystemUiCarrierConfig) obj2;
    }

    public static /* synthetic */ void getCarrierConfigStream$annotations() {
    }
}
