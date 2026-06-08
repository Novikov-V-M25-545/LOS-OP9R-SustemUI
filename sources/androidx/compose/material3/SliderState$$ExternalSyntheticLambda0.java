package androidx.compose.material3;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderState$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SliderState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0;
        SliderState sliderState = this.f$0;
        if (!((Boolean) sliderState.isDragging$delegate.getValue()).booleanValue() && (function0 = sliderState.onValueChangeFinished) != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
