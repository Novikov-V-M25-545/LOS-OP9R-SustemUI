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
public final /* synthetic */ class LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.RegionLayout f$0;
    public /* synthetic */ LockscreenScope f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LockscreenUpperRegionElementProvider.RegionLayout regionLayout = this.f$0;
                LockscreenScope lockscreenScope = this.f$1;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                regionLayout.Notifications(lockscreenScope, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                LockscreenUpperRegionElementProvider.RegionLayout regionLayout2 = this.f$0;
                LockscreenScope lockscreenScope2 = this.f$1;
                Modifier modifier2 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                regionLayout2.AODNotifications(lockscreenScope2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                Modifier modifier3 = this.f$2;
                LockscreenUpperRegionElementProvider.RegionLayout regionLayout3 = this.f$0;
                LockscreenScope lockscreenScope3 = this.f$1;
                int i3 = this.f$3;
                ((Integer) obj2).getClass();
                LockscreenUpperRegionElementProvider.RegionLayout.ComposeDefaultImpls.Layout$default(modifier3, regionLayout3, lockscreenScope3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
