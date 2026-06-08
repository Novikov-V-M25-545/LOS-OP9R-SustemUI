package com.android.systemui.development.ui.compose;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.development.ui.viewmodel.BuildNumberViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildNumberKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BuildNumberKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((BuildNumberViewModel) obj).copyRequests.mo2676trySendJP2dKIU(Unit.INSTANCE);
                return Boolean.TRUE;
            default:
                return ((DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass64) obj).create();
        }
    }
}
