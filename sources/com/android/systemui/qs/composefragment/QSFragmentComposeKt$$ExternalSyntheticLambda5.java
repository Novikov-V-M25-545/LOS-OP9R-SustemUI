package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentComposeKt$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;

    public /* synthetic */ QSFragmentComposeKt$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function2 function2 = this.f$0;
                Function2 function22 = this.f$1;
                Function2 function23 = this.f$2;
                boolean z = this.f$3;
                int i = this.f$4;
                ((Integer) obj2).intValue();
                QSFragmentComposeKt.QuickQuickSettingsLayout(function2, function22, function23, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                Function2 function24 = this.f$0;
                Function2 function25 = this.f$1;
                Function2 function26 = this.f$2;
                boolean z2 = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).intValue();
                QSFragmentComposeKt.QuickSettingsLayout(function24, function25, function26, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
