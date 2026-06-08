package com.android.wm.shell.dagger;

import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Provider;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideFreeformComponentsFactory implements Provider {
    public static Optional provideFreeformComponents(DesktopState desktopState, Optional optional) {
        if (!desktopState.isFreeformEnabled() && !desktopState.overridesShowAppHandle()) {
            optional = Optional.empty();
        }
        optional.getClass();
        return optional;
    }
}
