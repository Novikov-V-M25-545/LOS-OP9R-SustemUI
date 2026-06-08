package androidx.emoji2.text;

import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EmojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ EmojiCompatInitializer.BackgroundDefaultLoader f$0;
    public /* synthetic */ EmojiCompat.InitCallback f$1;
    public /* synthetic */ ThreadPoolExecutor f$2;

    @Override // java.lang.Runnable
    public final void run() {
        EmojiCompatInitializer.BackgroundDefaultLoader backgroundDefaultLoader = this.f$0;
        EmojiCompat.InitCallback initCallback = this.f$1;
        ThreadPoolExecutor threadPoolExecutor = this.f$2;
        try {
            FontRequestEmojiCompatConfig fontRequestEmojiCompatConfigCreate = DefaultEmojiCompatConfig.create(backgroundDefaultLoader.mContext);
            if (fontRequestEmojiCompatConfigCreate == null) {
                throw new RuntimeException("EmojiCompat font provider not available on this device.");
            }
            FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = (FontRequestEmojiCompatConfig.FontRequestMetadataLoader) fontRequestEmojiCompatConfigCreate.mMetadataLoader;
            synchronized (fontRequestMetadataLoader.mLock) {
                fontRequestMetadataLoader.mExecutor = threadPoolExecutor;
            }
            EmojiCompat.MetadataRepoLoader metadataRepoLoader = fontRequestEmojiCompatConfigCreate.mMetadataLoader;
            EmojiCompatInitializer.BackgroundDefaultLoader.AnonymousClass1 anonymousClass1 = new EmojiCompatInitializer.BackgroundDefaultLoader.AnonymousClass1();
            anonymousClass1.val$loaderCallback = initCallback;
            anonymousClass1.val$executor = threadPoolExecutor;
            VarHandle.storeStoreFence();
            metadataRepoLoader.load(anonymousClass1);
        } catch (Throwable th) {
            initCallback.onFailed(th);
            threadPoolExecutor.shutdown();
        }
    }
}
