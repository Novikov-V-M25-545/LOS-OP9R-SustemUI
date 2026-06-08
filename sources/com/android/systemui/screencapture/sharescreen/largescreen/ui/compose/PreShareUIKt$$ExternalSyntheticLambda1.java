package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.AudioSwitchViewModel;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.PreShareToolbarViewModel;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.ShareContentListViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PreShareUIKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ PreShareToolbarViewModel f$0;
    public /* synthetic */ ShareContentListViewModel f$1;
    public /* synthetic */ AudioSwitchViewModel f$2;
    public /* synthetic */ RecentTaskViewModel.Factory f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        PreShareUIKt.PreShareUI(this.f$0, this.f$1, this.f$2, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
