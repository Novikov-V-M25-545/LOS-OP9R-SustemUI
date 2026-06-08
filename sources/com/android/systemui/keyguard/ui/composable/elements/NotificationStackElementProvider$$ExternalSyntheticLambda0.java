package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NotificationStackElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationStackElementProvider f$0;

    public /* synthetic */ NotificationStackElementProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        NotificationStackElementProvider notificationStackElementProvider = this.f$0;
        switch (i) {
            case 0:
                NotificationStackElementProvider.NotificationElement notificationElement = new NotificationStackElementProvider.NotificationElement();
                notificationElement.this$0 = notificationStackElementProvider;
                notificationElement.key = LockscreenElementKeys.Notifications.INSTANCE.getStack();
                notificationElement.context = notificationStackElementProvider.context;
                VarHandle.storeStoreFence();
                return Collections.singletonList(notificationElement);
            default:
                return notificationStackElementProvider.viewModelFactory.create();
        }
    }
}
