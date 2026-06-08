package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.State;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColumnVolumeSlidersKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) ((State) obj2).getValue();
                bool.getClass();
                ColumnVolumeSlidersMotionTestKeys.INSTANCE.getClass();
                ((MotionTestValuesProviderNode.AnonymousClass1) obj).exportAs(bool, ColumnVolumeSlidersMotionTestKeys.isSlidersTransitionIdle);
                break;
            default:
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, 2);
                SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, (String) obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
