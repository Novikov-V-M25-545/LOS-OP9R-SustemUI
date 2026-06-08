package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.compose.animation.scene.AnimatedState;
import com.android.compose.animation.scene.AnimatedStateImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowPrimitivesKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ AnimatedState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((ReusableGraphicsLayerScope) obj).setRotationZ(((Number) ((AnimatedStateImpl) this.f$0).getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
