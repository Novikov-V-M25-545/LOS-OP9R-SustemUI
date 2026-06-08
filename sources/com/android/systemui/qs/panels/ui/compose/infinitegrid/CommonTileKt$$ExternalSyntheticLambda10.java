package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CommonTileKt$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CommonTileKt$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                if (((ParcelableSnapshotMutableIntState) ((MutableIntState) obj2)).getIntValue() > Float.intBitsToFloat((int) (reusableGraphicsLayerScope.size >> 32))) {
                    reusableGraphicsLayerScope.m459setCompositingStrategyaDBOjCE(1);
                }
                return Unit.INSTANCE;
            case 1:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
                layoutNodeDrawScope.drawContent();
                float intValue = ((ParcelableSnapshotMutableIntState) ((MutableIntState) obj2)).getIntValue();
                CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                if (intValue > Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32))) {
                    float fMo58toPx0680j_4 = layoutNodeDrawScope.mo58toPx0680j_4(CommonTileDefaults.TileLabelBlurWidth);
                    if (layoutNodeDrawScope.getLayoutDirection() == LayoutDirection.Rtl) {
                        CommonTileKt.drawFadedEdge(layoutNodeDrawScope, 0.0f, fMo58toPx0680j_4, Arrays.asList(Color.m434boximpl(Color.Transparent), Color.m434boximpl(Color.Black)));
                    } else {
                        CommonTileKt.drawFadedEdge(layoutNodeDrawScope, Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32)) - fMo58toPx0680j_4, Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32)), Arrays.asList(Color.m434boximpl(Color.Black), Color.m434boximpl(Color.Transparent)));
                    }
                }
                return Unit.INSTANCE;
            case 2:
                ((ParcelableSnapshotMutableIntState) ((MutableIntState) obj2)).setIntValue((int) (((TextLayoutResult) obj).size >> 32));
                break;
            default:
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, (String) obj2);
                SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, 5);
                break;
        }
        return Unit.INSTANCE;
    }
}
