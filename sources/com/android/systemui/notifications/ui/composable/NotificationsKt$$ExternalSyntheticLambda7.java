package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ NotificationsPlaceholderViewModel f$1;
    public /* synthetic */ NotificationStackScrollLayout f$2;

    public /* synthetic */ NotificationsKt$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$1;
                NotificationStackScrollLayout notificationStackScrollLayout = this.f$2;
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                if (((Boolean) function0.invoke()).booleanValue()) {
                    long jMo556localToWindowMKHz9U = layoutCoordinates.mo556localToWindowMKHz9U(0L);
                    LayoutCoordinatesKt.boundsInWindow(layoutCoordinates);
                    notificationsPlaceholderViewModel.getClass();
                    Float.intBitsToFloat((int) (4294967295L & jMo556localToWindowMKHz9U));
                    notificationStackScrollLayout.getClass();
                    SceneContainerFlag.isUnexpectedlyInLegacyMode();
                    SceneContainerFlag.isUnexpectedlyInLegacyMode();
                }
                break;
            default:
                Function0 function02 = this.f$0;
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel2 = this.f$1;
                NotificationStackScrollLayout notificationStackScrollLayout2 = this.f$2;
                LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) obj;
                if (((Boolean) function02.invoke()).booleanValue()) {
                    long jMo556localToWindowMKHz9U2 = layoutCoordinates2.mo556localToWindowMKHz9U(0L);
                    notificationsPlaceholderViewModel2.getClass();
                    Float.intBitsToFloat((int) (4294967295L & jMo556localToWindowMKHz9U2));
                    notificationStackScrollLayout2.getClass();
                    SceneContainerFlag.isUnexpectedlyInLegacyMode();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
