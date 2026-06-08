package com.android.systemui.statusbar.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRegionSamplingViewModel$_endSideBounds$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarRegionSamplingViewModel f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StatusBarRegionSamplingViewModel$_endSideBounds$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = this.f$0;
                statusBarRegionSamplingViewModel.endSideContainerView.removeOnLayoutChangeListener((StatusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1) this.f$1);
                break;
            default:
                StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel2 = this.f$0;
                statusBarRegionSamplingViewModel2.startSideContainerView.removeOnLayoutChangeListener((StatusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
