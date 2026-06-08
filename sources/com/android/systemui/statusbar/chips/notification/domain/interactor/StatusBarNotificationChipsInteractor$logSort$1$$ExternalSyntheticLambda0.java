package com.android.systemui.statusbar.chips.notification.domain.interactor;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                NotificationChipModel notificationChipModel = (NotificationChipModel) obj;
                String str = notificationChipModel.key;
                Long l = notificationChipModel.lastAppVisibleTime;
                long j = notificationChipModel.creationTime;
                StringBuilder sb = new StringBuilder("{key=");
                sb.append(str);
                sb.append(". lastVisibleAppTime=");
                sb.append(l);
                sb.append(". creationTime=");
                return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(j, "}", sb);
            case 1:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Sorted notif chips: ", ((LogMessage) obj).getStr1());
            default:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Attempted to remove ", ((LogMessage) obj).getStr1(), " from interactor map but it wasn't present");
        }
    }
}
