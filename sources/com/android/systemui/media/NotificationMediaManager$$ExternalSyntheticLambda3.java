package com.android.systemui.media;

import com.android.systemui.keyguard.KeyguardSliceProvider;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationMediaManager$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationMediaManager f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NotificationMediaManager notificationMediaManager = this.f$0;
                ((KeyguardSliceProvider) this.f$1).onPrimaryMetadataOrStateChanged(notificationMediaManager.mMediaMetadata, this.f$2);
                break;
            default:
                NotificationMediaManager notificationMediaManager2 = this.f$0;
                List list = (List) this.f$1;
                int i = this.f$2;
                notificationMediaManager2.getClass();
                for (int i2 = 0; i2 < list.size(); i2++) {
                    ((KeyguardSliceProvider) list.get(i2)).onPrimaryMetadataOrStateChanged(notificationMediaManager2.mMediaMetadata, i);
                }
                break;
        }
    }
}
