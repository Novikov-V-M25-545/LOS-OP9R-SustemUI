package com.android.systemui.qs.composefragment;

import android.os.Trace;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.Placeable;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((Placeable.PlacementScope) obj).place((Placeable) obj2, 0, 0, 0.0f);
                break;
            case 1:
                TransitionState.Transition transition = (TransitionState.Transition) obj;
                String strConcat = "CollapsableQuickSettingsSTL ".concat(SceneKeys.getDebugName(transition));
                Integer num = (Integer) ((Map) obj2).remove(transition);
                Trace.endAsyncSection(strConcat, num != null ? num.intValue() : -1);
                break;
            default:
                return Boolean.valueOf(((Number) ((MutableState) obj2).getValue()).floatValue() < 1.0f);
        }
        return Unit.INSTANCE;
    }
}
