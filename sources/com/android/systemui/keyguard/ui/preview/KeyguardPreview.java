package com.android.systemui.keyguard.ui.preview;

import com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractor;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewViewModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPreview {
    public KeyguardPreviewClockViewModel clockModel;
    public Pair id;
    public KeyguardPreviewInteractor interactor;
    public KeyguardPreviewRenderer renderer;
    public KeyguardPreviewRepository repository;
    public KeyguardPreviewSmartspaceViewModel smartspaceModel;
    public KeyguardPreviewViewModel viewModel;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardPreview)) {
            return false;
        }
        KeyguardPreview keyguardPreview = (KeyguardPreview) obj;
        return Intrinsics.areEqual(this.repository, keyguardPreview.repository) && Intrinsics.areEqual(this.interactor, keyguardPreview.interactor) && Intrinsics.areEqual(this.viewModel, keyguardPreview.viewModel) && Intrinsics.areEqual(this.clockModel, keyguardPreview.clockModel) && Intrinsics.areEqual(this.smartspaceModel, keyguardPreview.smartspaceModel) && Intrinsics.areEqual(this.renderer, keyguardPreview.renderer);
    }

    public final int hashCode() {
        return this.renderer.hashCode() + ((this.smartspaceModel.hashCode() + ((this.clockModel.hashCode() + ((this.viewModel.hashCode() + ((this.interactor.hashCode() + (this.repository.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "KeyguardPreview(repository=" + this.repository + ", interactor=" + this.interactor + ", viewModel=" + this.viewModel + ", clockModel=" + this.clockModel + ", smartspaceModel=" + this.smartspaceModel + ", renderer=" + this.renderer + ")";
    }
}
