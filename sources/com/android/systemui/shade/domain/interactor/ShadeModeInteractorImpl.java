package com.android.systemui.shade.domain.interactor;

import android.util.Log;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.shade.data.repository.ShadeConfigRepository;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.wm.shell.R;
import kotlin.Pair;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeModeInteractorImpl {
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isDualShadeSettingEnabled;
    public final ReadonlyStateFlow isFullWidthShade;
    public final ShadeConfigRepository shadeConfigRepository;
    public final ReadonlyStateFlow shadeMode;

    public ShadeModeInteractorImpl(CoroutineScope coroutineScope, ShadeRepository shadeRepository, ShadeConfigRepository shadeConfigRepository, TableLogBuffer tableLogBuffer) {
        this.shadeConfigRepository = shadeConfigRepository;
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(Boolean.FALSE);
        this.isDualShadeSettingEnabled = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf;
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, new ShadeModeInteractorImpl$special$$inlined$flatMapLatest$1(null, this, shadeRepository)), tableLogBuffer, "", "isFullWidthShade", shadeConfigRepository.resources.getBoolean(R.bool.config_isFullWidthShade));
        Boolean boolValueOf = Boolean.valueOf(shadeConfigRepository.resources.getBoolean(R.bool.config_isFullWidthShade));
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(safeFlowLogDiffsForTable, coroutineScope, startedEagerly, boolValueOf);
        this.isFullWidthShade = readonlyStateFlowStateIn;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, readonlyStateFlowStateIn, new ShadeModeInteractorImpl$shadeMode$1(3, this, ShadeModeInteractorImpl.class, "determineShadeMode", "determineShadeMode(ZZ)Lcom/android/systemui/shade/shared/model/ShadeMode;", 4));
        StateFlow stateFlow = readonlyStateFlowStateIn.$$delegate_0;
        this.shadeMode = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, tableLogBuffer, "", determineShadeMode(false, ((Boolean) stateFlow.getValue()).booleanValue())), coroutineScope, startedEagerly, determineShadeMode(false, ((Boolean) stateFlow.getValue()).booleanValue()));
    }

    public final ShadeMode determineShadeMode(boolean z, boolean z2) {
        Pair pair;
        if (z) {
            pair = new Pair(ShadeMode.Dual.INSTANCE, "the setting is 'separate'");
        } else if (z2) {
            pair = new Pair(ShadeMode.Single.INSTANCE, "the setting is 'combined', and the device is a phone (in any orientation) or large screen in portrait");
        } else {
            this.shadeConfigRepository.getClass();
            pair = new Pair(ShadeMode.Split.INSTANCE, "the setting is 'combined', split shade is enabled, and the device has a large screen in landscape orientation");
        }
        ShadeMode shadeMode = (ShadeMode) pair.component1();
        Log.d("ShadeModeInteractorImpl", "Shade mode is " + shadeMode + " because " + ((String) pair.component2()));
        return shadeMode;
    }

    public boolean isDualShade() {
        return this.shadeMode.$$delegate_0.getValue() instanceof ShadeMode.Dual;
    }

    public boolean isSplitShade() {
        return this.shadeMode.$$delegate_0.getValue() instanceof ShadeMode.Split;
    }
}
