package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationListViewModel$$ExternalSyntheticLambda9 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotificationListViewModel$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NotificationListViewModel.VisibilityChange visibilityChange = (NotificationListViewModel.VisibilityChange) obj;
        NotificationListViewModel.VisibilityChange visibilityChange2 = (NotificationListViewModel.VisibilityChange) obj2;
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(visibilityChange.getVisible() == visibilityChange2.getVisible());
            default:
                return Boolean.valueOf(visibilityChange.getVisible() == visibilityChange2.getVisible());
        }
    }
}
