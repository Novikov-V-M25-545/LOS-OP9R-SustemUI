package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRootKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StatusBarRootKt$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((HomeStatusBarViewModelImpl) ((HomeStatusBarViewModel) obj)).unifiedBatteryViewModel.create();
            case 1:
                return (IsAreaDark) ((HomeStatusBarViewModelImpl) ((HomeStatusBarViewModel) obj)).areaDark$delegate.getValue();
            default:
                return ((DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass5) ((HomeStatusBarViewModel.HomeStatusBarViewModelFactory) obj)).create();
        }
    }
}
