package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.geometry.Offset;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalHubKt$WidgetContent$3$1$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $viewModel;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                long j = ((Offset) obj).packedValue;
                ((BaseCommunalViewModel) this.$viewModel).onOpenEnableWorkProfileDialog();
                return Unit.INSTANCE;
            default:
                return ((CommunalContentModel) ((List) this.$viewModel).get(((Number) obj).intValue())).getKey();
        }
    }
}
