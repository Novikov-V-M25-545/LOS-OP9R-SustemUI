package com.android.systemui.screenshot;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DeferredCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotSoundControllerImpl {
    public final CoroutineDispatcher bgDispatcher;
    public final CoroutineScope coroutineScope;
    public final DeferredCoroutine forcedShutterSound;
    public final DeferredCoroutine player;
    public final ScreenshotSoundPolicy soundPolicy;
    public final ScreenshotSoundProviderImpl soundProvider;

    public ScreenshotSoundControllerImpl(ScreenshotSoundProviderImpl screenshotSoundProviderImpl, ScreenshotSoundPolicy screenshotSoundPolicy, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.soundProvider = screenshotSoundProviderImpl;
        this.soundPolicy = screenshotSoundPolicy;
        this.coroutineScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.player = CoroutineTracingKt.asyncTraced$default(coroutineScope, "loadScreenshotSound", coroutineDispatcher, new ScreenshotSoundControllerImpl$player$1(this, null), 4);
        this.forcedShutterSound = CoroutineTracingKt.asyncTraced$default(coroutineScope, "loadForcedCameraSound", coroutineDispatcher, new ScreenshotSoundControllerImpl$forcedShutterSound$1(this, null), 4);
    }
}
