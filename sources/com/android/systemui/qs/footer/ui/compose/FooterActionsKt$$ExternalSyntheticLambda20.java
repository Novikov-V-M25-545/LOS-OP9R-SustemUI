package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda20 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = (Function0) this.f$0;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                FooterActionsKt.IconButton(RecomposeScopeImplKt.updateChangedFlags(i | 1), (Composer) obj, modifier, function0);
                break;
            case 1:
                Function0 function02 = (Function0) this.f$0;
                Modifier modifier2 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                FooterActionsKt.IconButton(RecomposeScopeImplKt.updateChangedFlags(i2 | 1), (Composer) obj, modifier2, function02);
                break;
            default:
                FooterActionsButtonViewModel footerActionsButtonViewModel = (FooterActionsButtonViewModel) this.f$0;
                Modifier modifier3 = this.f$2;
                int i3 = this.f$3;
                ((Integer) obj2).getClass();
                FooterActionsKt.IconButton(footerActionsButtonViewModel, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
