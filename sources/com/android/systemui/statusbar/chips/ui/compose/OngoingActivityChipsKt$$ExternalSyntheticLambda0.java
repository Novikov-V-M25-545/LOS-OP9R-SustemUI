package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OngoingActivityChipsKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ OngoingActivityChipModel.Active f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.invoke(this.f$1.key, RectHelper_androidKt.toAndroidRectF(LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj)));
        return Unit.INSTANCE;
    }
}
