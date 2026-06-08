package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.data.repository.KeyguardBypassRepository;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBypassInteractor extends FlowDumperImpl {
    public final SafeFlow canBypass;
    public final SafeFlow isBypassAvailable;

    public KeyguardBypassInteractor(KeyguardBypassRepository keyguardBypassRepository, AlternateBouncerInteractor alternateBouncerInteractor, KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor, PulseExpansionInteractor pulseExpansionInteractor, SceneInteractor sceneInteractor, ShadeInteractor shadeInteractor, DumpManager dumpManager) {
        super(dumpManager);
        Flow flowDumpWhileCollecting = dumpWhileCollecting(keyguardBypassRepository.isBypassAvailable, "isBypassAvailable");
        this.isBypassAvailable = (SafeFlow) flowDumpWhileCollecting;
        this.canBypass = (SafeFlow) dumpWhileCollecting(FlowKt.transformLatest(flowDumpWhileCollecting, new KeyguardBypassInteractor$special$$inlined$flatMapLatest$1(null, sceneInteractor, alternateBouncerInteractor, keyguardQuickAffordanceInteractor, pulseExpansionInteractor, shadeInteractor)), "canBypass");
    }
}
