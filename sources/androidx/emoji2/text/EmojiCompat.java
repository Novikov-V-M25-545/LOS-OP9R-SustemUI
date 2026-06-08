package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.text.TextPaint;
import android.view.inputmethod.EditorInfo;
import androidx.collection.ArraySet;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.emoji2.text.EmojiProcessor;
import androidx.emoji2.text.flatbuffer.MetadataList;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EmojiCompat {
    public static final Object INSTANCE_LOCK = new Object();
    public static volatile EmojiCompat sInstance;
    public final DefaultGlyphChecker mGlyphChecker;
    public final CompatInternal mHelper;
    public final ArraySet mInitCallbacks;
    public final ReadWriteLock mInitLock;
    public volatile int mLoadState;
    public final int mMetadataLoadStrategy;
    public final MetadataRepoLoader mMetadataLoader;
    public final DefaultSpanFactory mSpanFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CompatInternal {
        public EmojiCompat mEmojiCompat;
        public volatile MetadataRepo mMetadataRepo;
        public volatile EmojiProcessor mProcessor;

        /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompat$CompatInternal$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 extends InitCallback {
            public /* synthetic */ CompatInternal this$0;

            @Override // androidx.emoji2.text.EmojiCompat.InitCallback
            public final void onFailed(Throwable th) {
                this.this$0.mEmojiCompat.onMetadataLoadFailed(th);
            }

            @Override // androidx.emoji2.text.EmojiCompat.InitCallback
            public final void onLoaded(MetadataRepo metadataRepo) {
                Set<int[]> set;
                CompatInternal compatInternal = this.this$0;
                compatInternal.mMetadataRepo = metadataRepo;
                MetadataRepo metadataRepo2 = compatInternal.mMetadataRepo;
                EmojiCompat emojiCompat = compatInternal.mEmojiCompat;
                DefaultSpanFactory defaultSpanFactory = emojiCompat.mSpanFactory;
                DefaultGlyphChecker defaultGlyphChecker = emojiCompat.mGlyphChecker;
                try {
                    Class[] clsArr = new Class[0];
                    Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
                    if (objInvoke == null) {
                        set = Collections.EMPTY_SET;
                    } else {
                        set = (Set) objInvoke;
                        Iterator it = set.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!(it.next() instanceof int[])) {
                                    set = Collections.EMPTY_SET;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                } catch (Throwable unused) {
                    set = Collections.EMPTY_SET;
                }
                EmojiProcessor emojiProcessor = new EmojiProcessor();
                emojiProcessor.mSpanFactory = defaultSpanFactory;
                emojiProcessor.mMetadataRepo = metadataRepo2;
                emojiProcessor.mGlyphChecker = defaultGlyphChecker;
                if (!set.isEmpty()) {
                    for (int[] iArr : set) {
                        String str = new String(iArr, 0, iArr.length);
                        EmojiProcessor.MarkExclusionCallback markExclusionCallback = new EmojiProcessor.MarkExclusionCallback();
                        markExclusionCallback.mExclusion = str;
                        VarHandle.storeStoreFence();
                        emojiProcessor.process(str, 0, str.length(), 1, true, markExclusionCallback);
                    }
                }
                VarHandle.storeStoreFence();
                compatInternal.mProcessor = emojiProcessor;
                EmojiCompat emojiCompat2 = compatInternal.mEmojiCompat;
                ArraySet arraySet = emojiCompat2.mInitCallbacks;
                ArrayList arrayList = new ArrayList(arraySet._size);
                ((ReentrantReadWriteLock) emojiCompat2.mInitLock).writeLock().lock();
                try {
                    emojiCompat2.mLoadState = 1;
                    arrayList.addAll(arraySet);
                    arraySet.clear();
                    for (int i = 0; i < arrayList.size(); i++) {
                        InitWithExecutor initWithExecutor = (InitWithExecutor) arrayList.get(i);
                        ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = initWithExecutor.mExecutor;
                        EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda0 emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0 = new EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda0();
                        emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0.f$0 = initWithExecutor;
                        VarHandle.storeStoreFence();
                        concurrencyHelpers$$ExternalSyntheticLambda0.execute(emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0);
                    }
                } finally {
                    ((ReentrantReadWriteLock) emojiCompat2.mInitLock).writeLock().unlock();
                }
            }
        }

        public final void loadMetadata() {
            EmojiCompat emojiCompat = this.mEmojiCompat;
            try {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                emojiCompat.mMetadataLoader.load(anonymousClass1);
            } catch (Throwable th) {
                emojiCompat.onMetadataLoadFailed(th);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Config {
        public final DefaultGlyphChecker mGlyphChecker;
        public int mMetadataLoadStrategy = 0;
        public final MetadataRepoLoader mMetadataLoader;

        public Config(MetadataRepoLoader metadataRepoLoader) {
            DefaultGlyphChecker defaultGlyphChecker = new DefaultGlyphChecker();
            TextPaint textPaint = new TextPaint();
            defaultGlyphChecker.mTextPaint = textPaint;
            textPaint.setTextSize(10.0f);
            VarHandle.storeStoreFence();
            this.mGlyphChecker = defaultGlyphChecker;
            this.mMetadataLoader = metadataRepoLoader;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultSpanFactory {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class InitCallback {
        public void onFailed() {
        }

        public abstract void onFailed(Throwable th);

        public abstract void onInitialized();

        public abstract void onLoaded(MetadataRepo metadataRepo);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InitWithExecutor {
        public ConcurrencyHelpers$$ExternalSyntheticLambda0 mExecutor;
        public InitCallback mInitCallback;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface MetadataRepoLoader {
        void load(InitCallback initCallback);
    }

    public EmojiCompat(EmojiCompatInitializer.BackgroundDefaultConfig backgroundDefaultConfig) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mInitLock = reentrantReadWriteLock;
        this.mLoadState = 3;
        this.mMetadataLoader = backgroundDefaultConfig.mMetadataLoader;
        int i = backgroundDefaultConfig.mMetadataLoadStrategy;
        this.mMetadataLoadStrategy = i;
        this.mGlyphChecker = backgroundDefaultConfig.mGlyphChecker;
        this.mInitCallbacks = new ArraySet(0);
        this.mSpanFactory = new DefaultSpanFactory();
        CompatInternal compatInternal = new CompatInternal();
        compatInternal.mEmojiCompat = this;
        VarHandle.storeStoreFence();
        this.mHelper = compatInternal;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.mLoadState = 0;
            } catch (Throwable th) {
                ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (getLoadState() == 0) {
            compatInternal.loadMetadata();
        }
    }

    public static EmojiCompat get() {
        EmojiCompat emojiCompat;
        synchronized (INSTANCE_LOCK) {
            try {
                emojiCompat = sInstance;
                if (!(emojiCompat != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return emojiCompat;
    }

    public static boolean isConfigured() {
        return sInstance != null;
    }

    public final int getEmojiStart(int i, CharSequence charSequence) {
        if (!(getLoadState() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        Preconditions.checkNotNull(charSequence, "charSequence cannot be null");
        EmojiProcessor emojiProcessor = this.mHelper.mProcessor;
        emojiProcessor.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            TypefaceEmojiSpan[] typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) spanned.getSpans(i, i + 1, TypefaceEmojiSpan.class);
            if (typefaceEmojiSpanArr.length > 0) {
                return spanned.getSpanStart(typefaceEmojiSpanArr[0]);
            }
        }
        return ((EmojiProcessor.EmojiProcessLookupCallback) emojiProcessor.process(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new EmojiProcessor.EmojiProcessLookupCallback(i))).start;
    }

    public final int getLoadState() {
        ((ReentrantReadWriteLock) this.mInitLock).readLock().lock();
        try {
            return this.mLoadState;
        } finally {
            ((ReentrantReadWriteLock) this.mInitLock).readLock().unlock();
        }
    }

    public final void load() {
        if (!(this.mMetadataLoadStrategy == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (getLoadState() == 1) {
            return;
        }
        ((ReentrantReadWriteLock) this.mInitLock).writeLock().lock();
        try {
            if (this.mLoadState == 0) {
                return;
            }
            this.mLoadState = 0;
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
            this.mHelper.loadMetadata();
        } finally {
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
        }
    }

    public final void onMetadataLoadFailed(Throwable th) {
        ArraySet arraySet = this.mInitCallbacks;
        ArrayList arrayList = new ArrayList(arraySet._size);
        ((ReentrantReadWriteLock) this.mInitLock).writeLock().lock();
        try {
            this.mLoadState = 2;
            arrayList.addAll(arraySet);
            arraySet.clear();
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
            for (int i = 0; i < arrayList.size(); i++) {
                InitWithExecutor initWithExecutor = (InitWithExecutor) arrayList.get(i);
                ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = initWithExecutor.mExecutor;
                EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda1 emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1 = new EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda1();
                emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1.f$0 = initWithExecutor;
                emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1.f$1 = th;
                VarHandle.storeStoreFence();
                concurrencyHelpers$$ExternalSyntheticLambda0.execute(emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1);
            }
        } catch (Throwable th2) {
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c A[Catch: all -> 0x007f, TRY_ENTER, TryCatch #2 {all -> 0x007f, blocks: (B:37:0x0055, B:40:0x005a, B:42:0x005e, B:44:0x006d, B:51:0x008c, B:53:0x0098, B:55:0x009b, B:57:0x009e, B:59:0x00ae, B:60:0x00b1), top: B:104:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e A[Catch: all -> 0x007f, TryCatch #2 {all -> 0x007f, blocks: (B:37:0x0055, B:40:0x005a, B:42:0x005e, B:44:0x006d, B:51:0x008c, B:53:0x0098, B:55:0x009b, B:57:0x009e, B:59:0x00ae, B:60:0x00b1), top: B:104:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c0 A[Catch: all -> 0x00f9, TRY_ENTER, TryCatch #0 {all -> 0x00f9, blocks: (B:64:0x00c0, B:67:0x00c8, B:49:0x0082), top: B:100:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0101  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence process(int r12, int r13, int r14, java.lang.CharSequence r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompat.process(int, int, int, java.lang.CharSequence):java.lang.CharSequence");
    }

    public final void registerInitCallback(InitCallback initCallback) {
        Handler handlerCreateAsync = Handler.createAsync(Looper.getMainLooper());
        Objects.requireNonNull(handlerCreateAsync);
        ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
        concurrencyHelpers$$ExternalSyntheticLambda0.f$0 = handlerCreateAsync;
        VarHandle.storeStoreFence();
        Preconditions.checkNotNull(initCallback, "initCallback cannot be null");
        InitWithExecutor initWithExecutor = new InitWithExecutor();
        initWithExecutor.mInitCallback = initCallback;
        initWithExecutor.mExecutor = concurrencyHelpers$$ExternalSyntheticLambda0;
        ((ReentrantReadWriteLock) this.mInitLock).writeLock().lock();
        try {
            if (this.mLoadState == 1) {
                EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda0 emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0 = new EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda0();
                emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0.f$0 = initWithExecutor;
                VarHandle.storeStoreFence();
                concurrencyHelpers$$ExternalSyntheticLambda0.execute(emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0);
            } else if (this.mLoadState == 2) {
                IllegalStateException illegalStateException = new IllegalStateException("Initialization failed prior to registering this callback, please add an initialization callback to the EmojiCompat.Config instead to see the cause.");
                EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda1 emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1 = new EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda1();
                emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1.f$0 = initWithExecutor;
                emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1.f$1 = illegalStateException;
                VarHandle.storeStoreFence();
                concurrencyHelpers$$ExternalSyntheticLambda0.execute(emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1);
            } else {
                this.mInitCallbacks.add(initWithExecutor);
            }
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
        } catch (Throwable th) {
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
            throw th;
        }
    }

    public final void updateEditorInfo(EditorInfo editorInfo) {
        if (getLoadState() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        CompatInternal compatInternal = this.mHelper;
        compatInternal.getClass();
        Bundle bundle = editorInfo.extras;
        MetadataList metadataList = compatInternal.mMetadataRepo.mMetadataList;
        int i__offset = metadataList.__offset(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", i__offset != 0 ? metadataList.bb.getInt(i__offset + metadataList.bb_pos) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
