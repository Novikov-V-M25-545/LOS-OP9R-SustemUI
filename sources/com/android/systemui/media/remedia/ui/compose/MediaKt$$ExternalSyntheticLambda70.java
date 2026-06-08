package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RadialGradient;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import com.android.systemui.common.shared.model.Icon;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda70 implements Function1 {
    public /* synthetic */ Icon f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Icon icon = this.f$0;
        long j = this.f$1;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        if (icon != null) {
            Pair[] pairArr = {new Pair(Float.valueOf(0.0f), Color.m434boximpl(ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.65f, Color.m439getColorSpaceimpl(j)))), new Pair(Float.valueOf(1.0f), Color.m434boximpl(ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.75f, Color.m439getColorSpaceimpl(j))))};
            long jM405getCenteruvyYCjk = SizeKt.m405getCenteruvyYCjk(canvasDrawScope.mo504getSizeNHjbRc());
            float fMax = Math.max(Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() & 4294967295L))) / 2;
            ArrayList arrayList = new ArrayList(2);
            for (int i = 0; i < 2; i++) {
                arrayList.add(Color.m434boximpl(((Color) pairArr[i].getSecond()).value));
            }
            ArrayList arrayList2 = new ArrayList(2);
            for (int i2 = 0; i2 < 2; i2++) {
                arrayList2.add(Float.valueOf(((Number) pairArr[i2].getFirst()).floatValue()));
            }
            DrawScope.m497drawRectAsUm42w$default(layoutNodeDrawScope, new RadialGradient(arrayList, arrayList2, jM405getCenteruvyYCjk, fMax), 0L, 0L, 0.0f, null, 126);
        }
        return Unit.INSTANCE;
    }
}
