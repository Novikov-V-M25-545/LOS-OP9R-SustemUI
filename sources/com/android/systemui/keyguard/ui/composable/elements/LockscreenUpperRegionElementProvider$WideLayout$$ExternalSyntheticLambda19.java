package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.WideLayout f$0;
    public /* synthetic */ LockscreenScope f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout = this.f$0;
                LockscreenScope lockscreenScope = this.f$1;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout.NotificationsEndSmallClock(lockscreenScope, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout2 = this.f$0;
                LockscreenScope lockscreenScope2 = this.f$1;
                Modifier modifier2 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout2.NotificationsStartLargeClock(lockscreenScope2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            case 2:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout3 = this.f$0;
                LockscreenScope lockscreenScope3 = this.f$1;
                Modifier modifier3 = this.f$2;
                int i3 = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout3.NotificationsEndLargeClock(lockscreenScope3, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
            default:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout4 = this.f$0;
                LockscreenScope lockscreenScope4 = this.f$1;
                Modifier modifier4 = this.f$2;
                int i4 = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout4.NotificationsStartSmallClock(lockscreenScope4, modifier4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
