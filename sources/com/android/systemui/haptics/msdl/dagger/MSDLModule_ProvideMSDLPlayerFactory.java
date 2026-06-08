package com.android.systemui.haptics.msdl.dagger;

import android.os.Vibrator;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.internal.Provider;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MSDLModule_ProvideMSDLPlayerFactory implements Provider {
    public static MSDLPlayer provideMSDLPlayer(Vibrator vibrator) {
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        companion.getClass();
        return MSDLPlayer.Companion.createPlayer(vibrator, executorServiceNewSingleThreadExecutor);
    }
}
