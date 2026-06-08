package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.animation.Expandable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputComponent$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaOutputComponent$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((MediaOutputComponent) obj2).viewModel.onBarClick((Expandable) obj);
                break;
            default:
                Boolean bool = (Boolean) ((State) obj2).getValue();
                bool.getClass();
                MediaOutputComponentMotionTestKeys.INSTANCE.getClass();
                ((MotionTestValuesProviderNode.AnonymousClass1) obj).exportAs(bool, MediaOutputComponentMotionTestKeys.isIconTransitionIdle);
                break;
        }
        return Unit.INSTANCE;
    }
}
