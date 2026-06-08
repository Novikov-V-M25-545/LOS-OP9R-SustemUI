package androidx.compose.foundation;

import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BorderModifierNode$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ SolidColor f$1;

    public /* synthetic */ BorderModifierNode$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                AndroidPath androidPath = (AndroidPath) this.f$0;
                SolidColor solidColor = this.f$1;
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
                layoutNodeDrawScope.drawContent();
                DrawScope.m495drawPathGBMwjPU$default(layoutNodeDrawScope, androidPath, solidColor, 0.0f, null, 60);
                break;
            default:
                Outline.Generic generic = (Outline.Generic) this.f$0;
                SolidColor solidColor2 = this.f$1;
                LayoutNodeDrawScope layoutNodeDrawScope2 = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
                layoutNodeDrawScope2.drawContent();
                DrawScope.m495drawPathGBMwjPU$default(layoutNodeDrawScope2, generic.path, solidColor2, 0.0f, null, 60);
                break;
        }
        return Unit.INSTANCE;
    }
}
