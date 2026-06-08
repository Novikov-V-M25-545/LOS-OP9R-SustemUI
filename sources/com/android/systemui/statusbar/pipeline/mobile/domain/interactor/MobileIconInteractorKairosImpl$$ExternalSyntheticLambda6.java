package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconInteractorKairosImpl$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateInit f$0;
    public /* synthetic */ MobileIconInteractorKairosImpl f$1;

    public /* synthetic */ MobileIconInteractorKairosImpl$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                StateInit stateInit = this.f$0;
                MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = this.f$1;
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda16 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda16 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda16(1);
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda16.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                boolean z = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda16), stateInit, mobileIconInteractorKairosImpl.connectionRepository.getTableLogBuffer(), "icon");
                break;
            case 1:
                StateInit stateInit2 = this.f$0;
                MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl2 = this.f$1;
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda16 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda162 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda16(0);
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda162.f$0 = mobileIconInteractorKairosImpl2;
                VarHandle.storeStoreFence();
                boolean z2 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda162), stateInit2, mobileIconInteractorKairosImpl2.connectionRepository.getTableLogBuffer(), "");
                break;
            default:
                StateInit stateInit3 = this.f$0;
                MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl3 = this.f$1;
                BuildScope buildScope = (BuildScope) obj;
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda16 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda163 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda16(2);
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda163.f$0 = mobileIconInteractorKairosImpl3;
                VarHandle.storeStoreFence();
                boolean z3 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, PartialNameTag.m2300boximpl(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda163), stateInit3, mobileIconInteractorKairosImpl3.connectionRepository.getTableLogBuffer(), "icon", "isDataConnected");
                break;
        }
        return unit;
    }
}
