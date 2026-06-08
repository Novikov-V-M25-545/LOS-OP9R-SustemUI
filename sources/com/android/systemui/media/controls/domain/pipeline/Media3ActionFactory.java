package com.android.systemui.media.controls.domain.pipeline;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.SessionTokenFactory;
import com.android.systemui.util.concurrency.ExecutionImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Media3ActionFactory {
    public final CoroutineScope bgScope;
    public final Context context;
    public final MediaControllerFactory controllerFactory;
    public final ExecutionImpl execution;
    public final Handler handler;
    public final ImageLoader imageLoader;
    public final MediaLogger logger;
    public final Looper looper;
    public final SessionTokenFactory tokenFactory;

    public Media3ActionFactory(Context context, ImageLoader imageLoader, MediaControllerFactory mediaControllerFactory, SessionTokenFactory sessionTokenFactory, MediaLogger mediaLogger, Looper looper, Handler handler, CoroutineScope coroutineScope, ExecutionImpl executionImpl) {
        this.context = context;
        this.imageLoader = imageLoader;
        this.controllerFactory = mediaControllerFactory;
        this.tokenFactory = sessionTokenFactory;
        this.logger = mediaLogger;
        this.looper = looper;
        this.handler = handler;
        this.bgScope = coroutineScope;
        this.execution = executionImpl;
    }
}
