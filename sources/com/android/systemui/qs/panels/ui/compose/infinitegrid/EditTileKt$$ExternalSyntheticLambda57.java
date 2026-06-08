package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda57 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;

    public /* synthetic */ EditTileKt$$ExternalSyntheticLambda57(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function0 function0 = this.f$0;
        switch (i) {
            case 0:
                DrawScope.m498drawRectnJ9OG0$default((DrawScope) obj, ((Color) function0.invoke()).value, 0L, 0L, 0.0f, null, 0, 126);
                break;
            default:
                ((ReusableGraphicsLayerScope) obj).setAlpha(((Number) function0.invoke()).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
