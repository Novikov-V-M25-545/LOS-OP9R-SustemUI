package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.stack.NotificationStackSizeCalculator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackSizeCalculator$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationStackSizeCalculator f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                NotificationStackSizeCalculator notificationStackSizeCalculator = this.f$0;
                float f = this.f$1;
                float f2 = this.f$2;
                NotificationStackSizeCalculator.StackHeight stackHeight = (NotificationStackSizeCalculator.StackHeight) obj;
                notificationStackSizeCalculator.getClass();
                return Boolean.valueOf(NotificationStackSizeCalculator.allowedByPolicy(stackHeight) && NotificationStackSizeCalculator.canStackFitInSpace(stackHeight, f, f2) == NotificationStackSizeCalculator.FitResult.FIT);
            default:
                NotificationStackSizeCalculator notificationStackSizeCalculator2 = this.f$0;
                float f3 = this.f$1;
                float f4 = this.f$2;
                NotificationStackSizeCalculator.StackHeight stackHeight2 = (NotificationStackSizeCalculator.StackHeight) obj;
                notificationStackSizeCalculator2.getClass();
                return Boolean.valueOf(NotificationStackSizeCalculator.allowedByPolicy(stackHeight2) && NotificationStackSizeCalculator.canStackFitInSpace(stackHeight2, f3, f4) != NotificationStackSizeCalculator.FitResult.NO_FIT);
        }
    }
}
