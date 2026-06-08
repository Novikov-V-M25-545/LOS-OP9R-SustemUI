package com.android.systemui.notetask.quickaffordance;

import com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NoteTaskQuickAffordanceConfig$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NoteTaskQuickAffordanceConfig f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig = this.f$0;
        KeyguardQuickAffordanceRepository keyguardQuickAffordanceRepository = (KeyguardQuickAffordanceRepository) noteTaskQuickAffordanceConfig.lazyRepository.get();
        keyguardQuickAffordanceRepository.getClass();
        ReadonlyStateFlow readonlyStateFlow = keyguardQuickAffordanceRepository.selections;
        NoteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1 noteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1 = new NoteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1();
        noteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        CallbackFlowBuilder callbackFlowBuilderCallbackFlow = FlowKt.callbackFlow(new NoteTaskQuickAffordanceConfigKt$createStylusEverUsedFlow$1(noteTaskQuickAffordanceConfig.context, noteTaskQuickAffordanceConfig.stylusManager, null));
        return FlowKt.onEach(FlowKt.combine(FlowKt.callbackFlow(new NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1(noteTaskQuickAffordanceConfig.userManager, noteTaskQuickAffordanceConfig.keyguardMonitor, null)), callbackFlowBuilderCallbackFlow, noteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1, FlowKt.callbackFlow(new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1(noteTaskQuickAffordanceConfig.roleManager, noteTaskQuickAffordanceConfig.backgroundExecutor, noteTaskQuickAffordanceConfig.noteTaskInfoResolver, noteTaskQuickAffordanceConfig.controller, null)), new NoteTaskQuickAffordanceConfig$lockScreenState$2$1(noteTaskQuickAffordanceConfig, null)), new NoteTaskQuickAffordanceConfig$lockScreenState$2$2(noteTaskQuickAffordanceConfig, null));
    }
}
