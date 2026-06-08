package com.android.systemui.volume.panel.component.volume.ui.composable;

import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GridVolumeSlidersKt$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ SliderViewModel f$0;
    public /* synthetic */ SliderState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.toggleMuted(this.f$1);
        return Unit.INSTANCE;
    }
}
