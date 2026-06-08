package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda12 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ List f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        List list = this.f$0;
        switch (i) {
            case 0:
                ((OnBeforeTransformGroupsListener) obj).onBeforeTransformGroups(list);
                break;
            case 1:
                ((OnBeforeRenderListListener) obj).onBeforeRenderList$1(list);
                break;
            default:
                ((OnBeforeFinalizeFilterListener) obj).onBeforeFinalizeFilter(list);
                break;
        }
    }
}
