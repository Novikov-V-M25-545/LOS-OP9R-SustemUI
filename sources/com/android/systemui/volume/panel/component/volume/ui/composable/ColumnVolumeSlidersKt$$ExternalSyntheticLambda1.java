package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.MutableState;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColumnVolumeSlidersKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderViewModel f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SliderViewModel sliderViewModel = this.f$0;
                MutableState mutableState = this.f$1;
                sliderViewModel.onValueChanged((SliderState) mutableState.getValue(), ((Float) obj).floatValue());
                break;
            default:
                SliderViewModel sliderViewModel2 = this.f$0;
                MutableState mutableState2 = this.f$1;
                sliderViewModel2.onValueChanged((SliderState) mutableState2.getValue(), ((Float) obj).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
