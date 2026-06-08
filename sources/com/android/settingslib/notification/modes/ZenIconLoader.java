package com.android.settingslib.notification.modes;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.android.settingslib.notification.modes.ZenIcon;
import com.google.common.util.concurrent.AbstractCatchingFuture$CatchingFuture;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ZenIconLoader {
    public static final Drawable MISSING = new ColorDrawable();
    public MoreExecutors.ListeningDecorator mBackgroundExecutor;
    public LruCache mCache;

    public final ListenableFuture loadIcon(Context context, ZenIcon.Key key, boolean z) {
        synchronized (this.mCache) {
            try {
                Drawable drawable = (Drawable) this.mCache.get(key);
                if (drawable != null) {
                    if (drawable == MISSING) {
                        drawable = null;
                    }
                    return Futures.immediateFuture(drawable);
                }
                MoreExecutors.ListeningDecorator listeningDecorator = this.mBackgroundExecutor;
                ZenIconLoader$$ExternalSyntheticLambda2 zenIconLoader$$ExternalSyntheticLambda2 = new ZenIconLoader$$ExternalSyntheticLambda2();
                zenIconLoader$$ExternalSyntheticLambda2.f$0 = key;
                zenIconLoader$$ExternalSyntheticLambda2.f$1 = context;
                zenIconLoader$$ExternalSyntheticLambda2.f$2 = z;
                VarHandle.storeStoreFence();
                FluentFuture fluentFutureFrom = FluentFuture.from(listeningDecorator.submit((Callable) zenIconLoader$$ExternalSyntheticLambda2));
                ZenIconLoader$$ExternalSyntheticLambda1 zenIconLoader$$ExternalSyntheticLambda1 = new ZenIconLoader$$ExternalSyntheticLambda1(1);
                zenIconLoader$$ExternalSyntheticLambda1.f$1 = key;
                VarHandle.storeStoreFence();
                Executor executorDirectExecutor = MoreExecutors.directExecutor();
                AbstractCatchingFuture$CatchingFuture abstractCatchingFuture$CatchingFuture = new AbstractCatchingFuture$CatchingFuture();
                abstractCatchingFuture$CatchingFuture.inputFuture = fluentFutureFrom;
                abstractCatchingFuture$CatchingFuture.exceptionType = Exception.class;
                abstractCatchingFuture$CatchingFuture.fallback = zenIconLoader$$ExternalSyntheticLambda1;
                fluentFutureFrom.addListener(abstractCatchingFuture$CatchingFuture, MoreExecutors.rejectionPropagatingExecutor(executorDirectExecutor, abstractCatchingFuture$CatchingFuture));
                ZenIconLoader$$ExternalSyntheticLambda4 zenIconLoader$$ExternalSyntheticLambda4 = new ZenIconLoader$$ExternalSyntheticLambda4();
                zenIconLoader$$ExternalSyntheticLambda4.f$0 = this;
                zenIconLoader$$ExternalSyntheticLambda4.f$1 = key;
                VarHandle.storeStoreFence();
                return Futures.transform(abstractCatchingFuture$CatchingFuture, zenIconLoader$$ExternalSyntheticLambda4, MoreExecutors.directExecutor());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
