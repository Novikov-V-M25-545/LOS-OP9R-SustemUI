package androidx.compose.foundation;

import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BorderKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SolidColor f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ DrawStyle f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SolidColor solidColor = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        DrawStyle drawStyle = this.f$3;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        DrawScope.m497drawRectAsUm42w$default(layoutNodeDrawScope, solidColor, j, j2, 0.0f, drawStyle, 104);
        return Unit.INSTANCE;
    }
}
