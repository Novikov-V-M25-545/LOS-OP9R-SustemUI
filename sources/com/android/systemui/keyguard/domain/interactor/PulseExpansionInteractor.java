package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.data.repository.PulseExpansionRepository;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PulseExpansionInteractor extends FlowDumperImpl {
    public final ReadonlyStateFlow isPulseExpanding;
    public final PulseExpansionRepository repository;

    public PulseExpansionInteractor(PulseExpansionRepository pulseExpansionRepository, DumpManager dumpManager) {
        super(dumpManager);
        this.repository = pulseExpansionRepository;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(pulseExpansionRepository.isPulseExpanding);
        dumpValue("isPulseExpanding", readonlyStateFlow);
        this.isPulseExpanding = readonlyStateFlow;
    }
}
