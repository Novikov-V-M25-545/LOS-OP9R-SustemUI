package com.android.systemui.statusbar.notification.interruption;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.statusbar.notification.interruption.AvalancheSuppressor;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AvalancheProvider {
    public final BroadcastDispatcher broadcastDispatcher;
    public long startTime;
    public final UiEventLogger uiEventLogger;
    public final Set avalancheTriggerIntents = SetsKt.mutableSetOf("android.intent.action.AIRPLANE_MODE", "android.intent.action.BOOT_COMPLETED", "android.intent.action.MANAGED_PROFILE_AVAILABLE", "android.intent.action.USER_SWITCHED");
    public final AvalancheProvider$broadcastReceiver$1 broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.notification.interruption.AvalancheProvider$broadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (CollectionsKt.contains(this.this$0.avalancheTriggerIntents, intent.getAction())) {
                if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.AIRPLANE_MODE") && intent.getBooleanExtra(WeatherData.STATE_KEY, false)) {
                    this.this$0.getClass();
                    Log.d("AvalancheProvider", "broadcastReceiver: ignore airplane mode on");
                    return;
                }
                this.this$0.getClass();
                FragmentManagerViewModel$$ExternalSyntheticOutline0.m("broadcastReceiver received intent.action=", intent.getAction(), "AvalancheProvider");
                this.this$0.uiEventLogger.log(AvalancheSuppressor.AvalancheEvent.AVALANCHE_SUPPRESSOR_RECEIVED_TRIGGERING_EVENT);
                this.this$0.startTime = System.currentTimeMillis();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r3v4, types: [com.android.systemui.statusbar.notification.interruption.AvalancheProvider$broadcastReceiver$1] */
    public AvalancheProvider(BroadcastDispatcher broadcastDispatcher, UiEventLogger uiEventLogger) {
        this.broadcastDispatcher = broadcastDispatcher;
        this.uiEventLogger = uiEventLogger;
    }
}
