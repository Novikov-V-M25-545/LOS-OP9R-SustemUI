package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.letterbox.LetterboxControllerStrategy;
import com.android.wm.shell.compatui.letterbox.MixedLetterboxController;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleControllerImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LetterboxModule_ProvideLetterboxLifecycleControllerFactory implements Provider {
    public static LetterboxLifecycleControllerImpl provideLetterboxLifecycleController(MixedLetterboxController mixedLetterboxController, LetterboxControllerStrategy letterboxControllerStrategy) {
        LetterboxLifecycleControllerImpl letterboxLifecycleControllerImpl = new LetterboxLifecycleControllerImpl();
        letterboxLifecycleControllerImpl.letterboxController = mixedLetterboxController;
        letterboxLifecycleControllerImpl.letterboxModeStrategy = letterboxControllerStrategy;
        VarHandle.storeStoreFence();
        return letterboxLifecycleControllerImpl;
    }
}
