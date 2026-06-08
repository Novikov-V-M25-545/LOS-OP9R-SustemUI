package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheetKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DrawScope.m498drawRectnJ9OG0$default((DrawScope) obj, this.f$0, 0L, 0L, RangesKt.coerceIn(((Number) this.f$1.getValue()).floatValue(), 0.0f, 1.0f), null, 0, 118);
        return Unit.INSTANCE;
    }
}
