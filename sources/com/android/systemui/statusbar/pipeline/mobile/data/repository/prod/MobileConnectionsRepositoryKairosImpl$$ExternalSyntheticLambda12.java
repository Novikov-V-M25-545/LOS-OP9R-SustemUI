package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$1;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.mobileIsDefault"), this.f$0, this.f$1.tableLogger, "Repo", "mobileIsDefault");
                break;
            case 1:
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.hasCarrierMergedConnection"), this.f$0, this.f$1.tableLogger, "Repo", "hasCarrierMergedConnection");
                break;
            case 2:
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultConnectionIsValidated"), this.f$0, this.f$1.tableLogger, "Repo", "defaultConnectionIsValidated");
                break;
            default:
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.activeMobileDataSubscriptionId"), this.f$0, this.f$1.tableLogger, "Repo", "activeSubId");
                break;
        }
        return Unit.INSTANCE;
    }
}
