package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractor;
import com.android.systemui.statusbar.ui.SystemBarUtilsProxyImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPreviewSmartspaceViewModel {
    public final KeyguardPreviewClockViewModel clockViewModel;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 previewClockSize;
    public final Flow shouldHideSmartspace;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 showSmartspace;
    public final SystemBarUtilsProxyImpl systemBarUtils;

    public KeyguardPreviewSmartspaceViewModel(KeyguardPreviewInteractor keyguardPreviewInteractor, KeyguardClockInteractor keyguardClockInteractor, KeyguardPreviewClockViewModel keyguardPreviewClockViewModel, SystemBarUtilsProxyImpl systemBarUtilsProxyImpl) {
        this.clockViewModel = keyguardPreviewClockViewModel;
        this.systemBarUtils = systemBarUtilsProxyImpl;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = keyguardPreviewClockViewModel.previewClockSize;
        this.previewClockSize = flowKt__ZipKt$combine$$inlined$unsafeFlow$1;
        boolean z = keyguardPreviewInteractor.repository.shouldHighlightSelectedAffordance;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$unsafeFlow$1, keyguardClockInteractor.currentClockId, new KeyguardPreviewSmartspaceViewModel$shouldHideSmartspace$1(3, null)));
        this.shouldHideSmartspace = flowDistinctUntilChanged;
        this.showSmartspace = FlowKt.flowCombine(keyguardPreviewClockViewModel.showClock, flowDistinctUntilChanged, new KeyguardPreviewSmartspaceViewModel$showSmartspace$1(3, null));
    }
}
