package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import android.os.Bundle;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepository;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileRepositorySwitcher$isDemoMode$1$callback$1 implements DemoMode {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ MobileRepositorySwitcher this$0;

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        DemoMobileConnectionsRepository demoMobileConnectionsRepository = this.this$0.demoMobileConnectionsRepository;
        Job job = demoMobileConnectionsRepository.mobileDemoCommandJob;
        if (job != null) {
            job.cancel(null);
        }
        Job job2 = demoMobileConnectionsRepository.wifiDemoCommandJob;
        if (job2 != null) {
            job2.cancel(null);
        }
        demoMobileConnectionsRepository._subscriptions.setValue(EmptyList.INSTANCE);
        demoMobileConnectionsRepository.connectionRepoCache.clear();
        demoMobileConnectionsRepository.subscriptionInfoCache.clear();
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.FALSE);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        this.this$0.demoMobileConnectionsRepository.startProcessingCommands();
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.TRUE);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(Bundle bundle, String str) {
    }
}
