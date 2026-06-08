package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CommonTileKt$$ExternalSyntheticLambda15 implements Function2 {
    public /* synthetic */ Painter f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Alignment f$3;
    public /* synthetic */ ContentScale f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ BlendModeColorFilter f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        CommonTileKt.NonClippedImage(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(24577));
        return Unit.INSTANCE;
    }
}
