package androidx.compose.foundation;

import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ProgressSemanticsKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ ClosedFloatRange f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        ClosedFloatRange closedFloatRange = this.f$1;
        SemanticsPropertiesKt.setProgressBarRangeInfo((SemanticsConfiguration) obj, new ProgressBarRangeInfo(((Number) RangesKt.coerceIn(Float.valueOf(f), closedFloatRange)).floatValue(), closedFloatRange, this.f$2));
        return Unit.INSTANCE;
    }
}
