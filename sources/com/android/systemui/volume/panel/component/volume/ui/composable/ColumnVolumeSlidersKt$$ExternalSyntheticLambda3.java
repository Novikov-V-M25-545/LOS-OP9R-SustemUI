package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.animation.AnimatedVisibilityScope;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColumnVolumeSlidersKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((SliderViewModel) obj).onValueChangeFinished();
                break;
            case 1:
                ((SliderViewModel) obj).onValueChangeFinished();
                break;
            default:
                AnimatedVisibilityScope animatedVisibilityScope = (AnimatedVisibilityScope) obj;
                return Boolean.valueOf(animatedVisibilityScope.getTransition().getCurrentState() == animatedVisibilityScope.getTransition().targetState$delegate.getValue() && !animatedVisibilityScope.getTransition().isRunning());
        }
        return Unit.INSTANCE;
    }
}
