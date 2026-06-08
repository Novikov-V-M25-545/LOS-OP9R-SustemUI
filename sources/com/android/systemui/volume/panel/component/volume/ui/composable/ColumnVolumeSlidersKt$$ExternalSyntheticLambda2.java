package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.MutableState;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColumnVolumeSlidersKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderViewModel f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.toggleMuted((SliderState) this.f$1.getValue());
                break;
            default:
                this.f$0.toggleMuted((SliderState) this.f$1.getValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
