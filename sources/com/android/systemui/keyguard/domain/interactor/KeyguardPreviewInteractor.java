package com.android.systemui.keyguard.domain.interactor;

import android.view.Display;
import com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPreviewInteractor {
    public final boolean isFullWidthShade;
    public final Flow previewClock;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 previewClockSize;
    public final KeyguardPreviewRepository repository;

    public KeyguardPreviewInteractor(KeyguardPreviewRepository keyguardPreviewRepository, KeyguardClockInteractor keyguardClockInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl) {
        this.repository = keyguardPreviewRepository;
        this.previewClock = keyguardPreviewRepository.previewClock;
        this.previewClockSize = FlowKt.flowCombine(keyguardPreviewRepository.requestedClockSize, keyguardClockInteractor.selectedClockSize, new KeyguardPreviewInteractor$previewClockSize$1(3, null));
        Display display = keyguardPreviewRepository.display;
        this.isFullWidthShade = (display == null || display.getDisplayId() == 0) ? ((Boolean) shadeModeInteractorImpl.isFullWidthShade.$$delegate_0.getValue()).booleanValue() : !Intrinsics.areEqual(keyguardPreviewRepository.display.getName(), "Inner Display");
    }
}
