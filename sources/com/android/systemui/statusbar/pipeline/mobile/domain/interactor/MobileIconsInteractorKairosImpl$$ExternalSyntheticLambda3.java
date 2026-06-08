package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateInit f$0;
    public /* synthetic */ MobileIconsInteractorKairosImpl f$1;

    public /* synthetic */ MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.isSingleCarrier"), this.f$0, this.f$1.tableLogger, "Intr", "isSingleCarrier");
                break;
            case 1:
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.isDefaultConnectionFailed"), this.f$0, this.f$1.tableLogger, "Intr", "isDefaultConnectionFailed");
                break;
            default:
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.mobileIsDefault"), this.f$0, this.f$1.tableLogger, "Intr", "mobileIsDefault");
                break;
        }
        return Unit.INSTANCE;
    }
}
