package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda40 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaNavigationViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MediaNavigationViewModel mediaNavigationViewModel = this.f$0;
        switch (i) {
            case 0:
                SemanticsPropertiesKt.setContentDescription((SemanticsConfiguration) obj, ((MediaNavigationViewModel.Showing) mediaNavigationViewModel).contentDescription);
                break;
            default:
                Float f = (Float) obj;
                f.getClass();
                ((MediaNavigationViewModel.Showing) mediaNavigationViewModel).onScrubChange.invoke(f);
                break;
        }
        return Unit.INSTANCE;
    }
}
