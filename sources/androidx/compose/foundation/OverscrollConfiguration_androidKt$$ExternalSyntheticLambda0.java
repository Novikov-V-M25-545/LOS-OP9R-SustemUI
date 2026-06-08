package androidx.compose.foundation;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.ui.graphics.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OverscrollConfiguration_androidKt$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        long jColor = ColorKt.Color(4284900966L);
        PaddingValuesImpl paddingValuesImplM122PaddingValuesYgX7TsA$default = PaddingKt.m122PaddingValuesYgX7TsA$default(0.0f, 3);
        OverscrollConfiguration overscrollConfiguration = new OverscrollConfiguration();
        overscrollConfiguration.glowColor = jColor;
        overscrollConfiguration.drawPadding = paddingValuesImplM122PaddingValuesYgX7TsA$default;
        VarHandle.storeStoreFence();
        return overscrollConfiguration;
    }
}
