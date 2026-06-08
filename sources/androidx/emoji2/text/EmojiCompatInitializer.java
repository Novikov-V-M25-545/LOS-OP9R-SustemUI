package androidx.emoji2.text;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import androidx.emoji2.text.EmojiCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.startup.AppInitializer;
import androidx.startup.Initializer;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements Initializer {

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DefaultLifecycleObserver {
        public /* synthetic */ EmojiCompatInitializer this$0;
        public /* synthetic */ Lifecycle val$lifecycle;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onResume$1() {
            Handler.createAsync(Looper.getMainLooper()).postDelayed(new LoadEmojiCompatRunnable(), 500L);
            this.val$lifecycle.removeObserver(this);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BackgroundDefaultConfig extends EmojiCompat.Config {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BackgroundDefaultLoader implements EmojiCompat.MetadataRepoLoader {
        public Context mContext;

        /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 extends EmojiCompat.InitCallback {
            public /* synthetic */ ThreadPoolExecutor val$executor;
            public /* synthetic */ EmojiCompat.InitCallback val$loaderCallback;

            @Override // androidx.emoji2.text.EmojiCompat.InitCallback
            public final void onFailed(Throwable th) {
                try {
                    this.val$loaderCallback.onFailed(th);
                } finally {
                    this.val$executor.shutdown();
                }
            }

            @Override // androidx.emoji2.text.EmojiCompat.InitCallback
            public final void onLoaded(MetadataRepo metadataRepo) {
                try {
                    this.val$loaderCallback.onLoaded(metadataRepo);
                } finally {
                    this.val$executor.shutdown();
                }
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        public final void load(EmojiCompat.InitCallback initCallback) {
            ThreadPoolExecutor threadPoolExecutorCreateBackgroundPriorityExecutor = ConcurrencyHelpers.createBackgroundPriorityExecutor("EmojiCompatInitializer");
            EmojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0 emojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0 = new EmojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0();
            emojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0.f$0 = this;
            emojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0.f$1 = initCallback;
            emojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0.f$2 = threadPoolExecutorCreateBackgroundPriorityExecutor;
            VarHandle.storeStoreFence();
            threadPoolExecutorCreateBackgroundPriorityExecutor.execute(emojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LoadEmojiCompatRunnable implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                if (EmojiCompat.isConfigured()) {
                    EmojiCompat.get().load();
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    @Override // androidx.startup.Initializer
    public final Object create(Context context) {
        Object objDoInitialize;
        BackgroundDefaultLoader backgroundDefaultLoader = new BackgroundDefaultLoader();
        backgroundDefaultLoader.mContext = context.getApplicationContext();
        VarHandle.storeStoreFence();
        BackgroundDefaultConfig backgroundDefaultConfig = new BackgroundDefaultConfig(backgroundDefaultLoader);
        backgroundDefaultConfig.mMetadataLoadStrategy = 1;
        if (EmojiCompat.sInstance == null) {
            synchronized (EmojiCompat.INSTANCE_LOCK) {
                try {
                    if (EmojiCompat.sInstance == null) {
                        EmojiCompat.sInstance = new EmojiCompat(backgroundDefaultConfig);
                    }
                } finally {
                }
            }
        }
        AppInitializer appInitializer = AppInitializer.getInstance(context);
        appInitializer.getClass();
        synchronized (AppInitializer.sLock) {
            try {
                objDoInitialize = appInitializer.mInitialized.get(ProcessLifecycleInitializer.class);
                if (objDoInitialize == null) {
                    objDoInitialize = appInitializer.doInitialize(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        Lifecycle lifecycle = ((LifecycleOwner) objDoInitialize).getLifecycle();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$lifecycle = lifecycle;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(anonymousClass1);
        return Boolean.TRUE;
    }

    @Override // androidx.startup.Initializer
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
