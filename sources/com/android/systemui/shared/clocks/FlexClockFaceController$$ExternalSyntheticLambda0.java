package com.android.systemui.shared.clocks;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import com.android.compose.animation.scene.MovableElementContentScope;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FlexClockFaceController$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FlexClockViewGroup f$0;
    public /* synthetic */ Ref$FloatRef f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FlexClockViewGroup flexClockViewGroup = this.f$0;
        Ref$FloatRef ref$FloatRef = this.f$1;
        Modifier.Companion companion = Modifier.Companion;
        FlexClockFaceController$$ExternalSyntheticLambda1 flexClockFaceController$$ExternalSyntheticLambda1 = new FlexClockFaceController$$ExternalSyntheticLambda1();
        flexClockFaceController$$ExternalSyntheticLambda1.f$0 = (MovableElementContentScope) obj;
        flexClockFaceController$$ExternalSyntheticLambda1.f$1 = flexClockViewGroup;
        flexClockFaceController$$ExternalSyntheticLambda1.f$2 = ref$FloatRef;
        VarHandle.storeStoreFence();
        return OnGloballyPositionedModifierKt.onGloballyPositioned(companion, flexClockFaceController$$ExternalSyntheticLambda1);
    }
}
