package com.android.systemui.development.ui.compose;

import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.development.ui.viewmodel.BuildNumberViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildNumberKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ BuildNumberViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 0;
        switch (i) {
            case 0:
                String str = (String) this.f$0;
                BuildNumberViewModel buildNumberViewModel = this.f$1;
                BuildNumberKt$$ExternalSyntheticLambda2 buildNumberKt$$ExternalSyntheticLambda2 = new BuildNumberKt$$ExternalSyntheticLambda2(i2);
                buildNumberKt$$ExternalSyntheticLambda2.f$0 = buildNumberViewModel;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.onLongClick((SemanticsConfiguration) obj, str, buildNumberKt$$ExternalSyntheticLambda2);
                break;
            default:
                HapticFeedback hapticFeedback = (HapticFeedback) this.f$0;
                BuildNumberViewModel buildNumberViewModel2 = this.f$1;
                hapticFeedback.mo520performHapticFeedbackCdsT49E(0);
                buildNumberViewModel2.copyRequests.mo2676trySendJP2dKIU(unit);
                break;
        }
        return unit;
    }
}
