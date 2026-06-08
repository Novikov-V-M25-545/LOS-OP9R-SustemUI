package androidx.compose.ui.graphics;

import java.util.function.DoubleUnaryOperator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ColorSpaceVerificationHelper$$ExternalSyntheticLambda0 implements DoubleUnaryOperator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    @Override // java.util.function.DoubleUnaryOperator
    public final double applyAsDouble(double d) {
        int i = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (i) {
        }
        return ((Number) function1.invoke(Double.valueOf(d))).doubleValue();
    }
}
