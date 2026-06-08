package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SmartspaceElementProvider$DWAColumnElement$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmartspaceElementProvider.DWAColumnElement f$0;
    public /* synthetic */ LockscreenScope f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ SmartspaceElementProvider$DWAColumnElement$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SmartspaceElementProvider.DWAColumnElement dWAColumnElement = this.f$0;
                LockscreenScope lockscreenScope = this.f$1;
                int i = this.f$2;
                ((Integer) obj2).intValue();
                dWAColumnElement.LockscreenElement(lockscreenScope, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                SmartspaceElementProvider.DWAColumnElement dWAColumnElement2 = this.f$0;
                LockscreenScope lockscreenScope2 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).intValue();
                dWAColumnElement2.LockscreenElement(lockscreenScope2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
