package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import com.android.systemui.qs.panels.ui.viewmodel.PaginatedGridViewModel;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PaginatedGridLayout$TileGrid$3$nestedScrollConnection$1$1 implements NestedScrollConnection {
    public /* synthetic */ PaginatedGridViewModel $viewModel;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public final Object mo289onPreFlingQWom1Mo(long j, Continuation continuation) {
        this.$viewModel.falsingInteractor.manager.isFalseTouch(15);
        return Velocity.m775boximpl(0L);
    }
}
