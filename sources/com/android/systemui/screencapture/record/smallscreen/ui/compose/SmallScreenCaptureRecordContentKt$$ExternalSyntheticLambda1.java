package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Function f$2;
    public /* synthetic */ Modifier f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                SmallScreenCaptureRecordContentKt.ToolbarPrimaryButton(this.f$0, (DrawableLoaderViewModel) this.f$1, (Function0) this.f$2, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(3073));
                break;
            default:
                ((Integer) obj2).getClass();
                SmallScreenCaptureRecordContentKt.ToggleToolbarButton(this.f$0, (Function1) this.f$1, (Function3) this.f$2, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(385));
                break;
        }
        return Unit.INSTANCE;
    }
}
