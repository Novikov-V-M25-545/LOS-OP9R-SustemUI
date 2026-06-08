package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalHubKt$CommunalHub$nestedScrollConnection$1$1 implements NestedScrollConnection {
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public final long mo171onPreScrollOzD1aCk(int i, long j) {
        StateFlowImpl stateFlowImpl = this.$viewModel._isNestedScrolling;
        if (((Boolean) stateFlowImpl.getValue()).booleanValue()) {
            return 0L;
        }
        stateFlowImpl.updateState(null, Boolean.TRUE);
        return 0L;
    }
}
