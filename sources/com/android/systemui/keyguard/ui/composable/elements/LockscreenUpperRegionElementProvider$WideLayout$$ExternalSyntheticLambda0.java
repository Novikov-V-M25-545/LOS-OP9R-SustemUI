package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardMediaViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.RegionLayout f$0;

    public /* synthetic */ LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LockscreenUpperRegionElementProvider.RegionLayout regionLayout = this.f$0;
        switch (i) {
            case 0:
                LockscreenUpperRegionViewModel lockscreenUpperRegionViewModel = ((LockscreenUpperRegionElementProvider.WideLayout) regionLayout).viewModel;
                if (!Intrinsics.areEqual((ShadeMode) lockscreenUpperRegionViewModel.shadeMode$delegate.getValue(), ShadeMode.Dual.INSTANCE)) {
                    if (!((Boolean) ((KeyguardMediaViewModel) lockscreenUpperRegionViewModel.keyguardMediaViewModel$delegate.getValue()).isMediaActive$delegate.getValue()).booleanValue()) {
                    }
                }
                break;
            default:
                LockscreenUpperRegionViewModel lockscreenUpperRegionViewModel2 = ((LockscreenUpperRegionElementProvider.NarrowLayout) regionLayout).viewModel;
                if (!((Boolean) lockscreenUpperRegionViewModel2.isNotificationStackActive$delegate.getValue()).booleanValue()) {
                    if (!((Boolean) ((KeyguardMediaViewModel) lockscreenUpperRegionViewModel2.keyguardMediaViewModel$delegate.getValue()).isMediaActive$delegate.getValue()).booleanValue()) {
                    }
                }
                break;
        }
        return ClockSize.LARGE;
    }
}
