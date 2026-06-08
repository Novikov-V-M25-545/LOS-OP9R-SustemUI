package com.android.systemui.screencapture.record.largescreen.ui.compose;

import android.graphics.Rect;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.common.shared.model.Icon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda10 implements Function2 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Icon f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Modifier f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        RegionBoxKt.RegionBox(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
