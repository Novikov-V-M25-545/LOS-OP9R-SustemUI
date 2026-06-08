package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.IntSize;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationsPlaceholderViewModel f$0;

    public /* synthetic */ NotificationsKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$0;
        switch (i) {
            case 0:
                int i2 = (int) (((IntSize) obj).packedValue & 4294967295L);
                StateFlowImpl stateFlowImpl = notificationsPlaceholderViewModel.interactor.placeholderRepository.constrainedAvailableSpace;
                Integer numValueOf = Integer.valueOf(i2);
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, numValueOf);
                break;
            case 1:
                ClockEventController$$ExternalSyntheticOutline0.m(LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj).bottom, notificationsPlaceholderViewModel.wallpaperFocalAreaInteractor.wallpaperFocalAreaRepository.notificationStackAbsoluteBottom, (Object) null);
                break;
            default:
                notificationsPlaceholderViewModel.getClass();
                break;
        }
        return Unit.INSTANCE;
    }
}
