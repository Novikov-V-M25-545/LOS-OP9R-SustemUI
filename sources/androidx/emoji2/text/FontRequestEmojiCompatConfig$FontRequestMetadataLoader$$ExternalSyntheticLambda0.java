package androidx.emoji2.text;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.graphics.TypefaceCompatUtil;
import androidx.core.provider.FontsContractCompat$FontInfo;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FontRequestEmojiCompatConfig.FontRequestMetadataLoader f$0;

    @Override // java.lang.Runnable
    public final void run() {
        FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = this.f$0;
        synchronized (fontRequestMetadataLoader.mLock) {
            try {
                if (fontRequestMetadataLoader.mCallback == null) {
                    return;
                }
                try {
                    FontsContractCompat$FontInfo fontsContractCompat$FontInfoRetrieveFontInfo = fontRequestMetadataLoader.retrieveFontInfo();
                    int i = fontsContractCompat$FontInfoRetrieveFontInfo.mResultCode;
                    if (i == 2) {
                        synchronized (fontRequestMetadataLoader.mLock) {
                        }
                    }
                    if (i != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                    }
                    try {
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        FontRequestEmojiCompatConfig.FontProviderHelper fontProviderHelper = fontRequestMetadataLoader.mFontProviderHelper;
                        Context context = fontRequestMetadataLoader.mContext;
                        fontProviderHelper.getClass();
                        Typeface typefaceCreateFromFontInfo = TypefaceCompat.createFromFontInfo(context, new FontsContractCompat$FontInfo[]{fontsContractCompat$FontInfoRetrieveFontInfo}, 0);
                        ByteBuffer byteBufferMmap = TypefaceCompatUtil.mmap(fontRequestMetadataLoader.mContext, fontsContractCompat$FontInfoRetrieveFontInfo.mUri);
                        if (byteBufferMmap == null || typefaceCreateFromFontInfo == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            MetadataRepo metadataRepo = new MetadataRepo(typefaceCreateFromFontInfo, MetadataListReader.read(byteBufferMmap));
                            Trace.endSection();
                            synchronized (fontRequestMetadataLoader.mLock) {
                                try {
                                    EmojiCompat.InitCallback initCallback = fontRequestMetadataLoader.mCallback;
                                    if (initCallback != null) {
                                        initCallback.onLoaded(metadataRepo);
                                    }
                                } finally {
                                }
                            }
                            fontRequestMetadataLoader.cleanUp();
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (fontRequestMetadataLoader.mLock) {
                        try {
                            EmojiCompat.InitCallback initCallback2 = fontRequestMetadataLoader.mCallback;
                            if (initCallback2 != null) {
                                initCallback2.onFailed(th2);
                            }
                            fontRequestMetadataLoader.cleanUp();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }
}
