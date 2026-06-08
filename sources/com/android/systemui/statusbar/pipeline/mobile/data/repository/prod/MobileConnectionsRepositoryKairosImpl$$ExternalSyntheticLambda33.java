package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxyImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileMappingsProxyImpl f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.getClass();
                return MobileMappings.mapIconSets((MobileMappings.Config) obj2);
            default:
                return MobileMappingsProxyImpl.getDefaultIcons((MobileMappings.Config) obj2);
        }
    }
}
