package com.android.wm.shell.dagger;

import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.Lazy;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WMShellBaseModule$$ExternalSyntheticLambda6 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopState f$0;

    public /* synthetic */ WMShellBaseModule$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        DesktopState desktopState = this.f$0;
        Lazy lazy = (Lazy) obj;
        switch (i) {
            case 0:
                if (!desktopState.canEnterDesktopModeOrShowAppHandle()) {
                }
                break;
            default:
                if (!desktopState.canEnterDesktopMode()) {
                }
                break;
        }
        return Optional.empty();
    }
}
