package com.android.systemui.communal.ui.compose;

import android.view.KeyEvent;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalTouchableSurfaceKt$CommunalTouchableSurface$4$1 implements Function1 {
    public /* synthetic */ CommunalViewModel $viewModel;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
        ((BaseCommunalViewModel) this.$viewModel).communalInteractor._userActivity.tryEmit(Unit.INSTANCE);
        return Boolean.FALSE;
    }
}
