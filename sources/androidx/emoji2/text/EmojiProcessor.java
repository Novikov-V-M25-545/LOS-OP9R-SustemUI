package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EmojiProcessor {
    public DefaultGlyphChecker mGlyphChecker;
    public MetadataRepo mMetadataRepo;
    public EmojiCompat.DefaultSpanFactory mSpanFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EmojiProcessAddSpanCallback implements EmojiProcessCallback {
        public EmojiCompat.DefaultSpanFactory mSpanFactory;
        public UnprecomputeTextOnModificationSpannable spannable;

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final Object getResult() {
            return this.spannable;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if ((typefaceEmojiRasterizer.mCache & 4) > 0) {
                return true;
            }
            if (this.spannable == null) {
                this.spannable = new UnprecomputeTextOnModificationSpannable(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.mSpanFactory.getClass();
            TypefaceEmojiSpan typefaceEmojiSpan = new TypefaceEmojiSpan();
            typefaceEmojiSpan.mTmpFontMetrics = new Paint.FontMetricsInt();
            typefaceEmojiSpan.mWidth = (short) -1;
            typefaceEmojiSpan.mRatio = 1.0f;
            typefaceEmojiSpan.mRasterizer = typefaceEmojiRasterizer;
            VarHandle.storeStoreFence();
            this.spannable.setSpan(typefaceEmojiSpan, i, i2, 33);
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface EmojiProcessCallback {
        Object getResult();

        boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProcessorSm {
        public int mCurrentDepth;
        public MetadataRepo.Node mCurrentNode;
        public MetadataRepo.Node mFlushNode;
        public int mLastCodepoint;
        public MetadataRepo.Node mRootNode;
        public int mState;

        public final void reset() {
            this.mState = 1;
            this.mCurrentNode = this.mRootNode;
            this.mCurrentDepth = 0;
        }

        public final boolean shouldUseEmojiPresentationStyleForSingleCodepoint() {
            MetadataItem metadataItem = this.mCurrentNode.mData.getMetadataItem();
            int i__offset = metadataItem.__offset(6);
            return !(i__offset == 0 || metadataItem.bb.get(i__offset + metadataItem.bb_pos) == 0) || this.mLastCodepoint == 65039;
        }
    }

    public static boolean delete(Editable editable, KeyEvent keyEvent, boolean z) {
        TypefaceEmojiSpan[] typefaceEmojiSpanArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) editable.getSpans(selectionStart, selectionEnd, TypefaceEmojiSpan.class)) != null && typefaceEmojiSpanArr.length > 0) {
                for (TypefaceEmojiSpan typefaceEmojiSpan : typefaceEmojiSpanArr) {
                    int spanStart = editable.getSpanStart(typefaceEmojiSpan);
                    int spanEnd = editable.getSpanEnd(typefaceEmojiSpan);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean hasGlyph(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        if ((typefaceEmojiRasterizer.mCache & 3) == 0) {
            DefaultGlyphChecker defaultGlyphChecker = this.mGlyphChecker;
            MetadataItem metadataItem = typefaceEmojiRasterizer.getMetadataItem();
            int i__offset = metadataItem.__offset(8);
            if (i__offset != 0) {
                metadataItem.bb.getShort(i__offset + metadataItem.bb_pos);
            }
            defaultGlyphChecker.getClass();
            ThreadLocal threadLocal = DefaultGlyphChecker.sStringBuilder;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = defaultGlyphChecker.mTextPaint.hasGlyph(sb.toString());
            int i3 = typefaceEmojiRasterizer.mCache & 4;
            typefaceEmojiRasterizer.mCache = zHasGlyph ? i3 | 2 : i3 | 1;
        }
        return (typefaceEmojiRasterizer.mCache & 3) == 2;
    }

    public final Object process(CharSequence charSequence, int i, int i2, int i3, boolean z, EmojiProcessCallback emojiProcessCallback) {
        int i4;
        char c;
        MetadataRepo.Node node = this.mMetadataRepo.mRootNode;
        ProcessorSm processorSm = new ProcessorSm();
        processorSm.mState = 1;
        processorSm.mRootNode = node;
        processorSm.mCurrentNode = node;
        VarHandle.storeStoreFence();
        int iCodePointAt = Character.codePointAt(charSequence, i);
        boolean zHandleEmoji = true;
        int i5 = 0;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (iCharCount < i2 && i5 < i3 && zHandleEmoji) {
                SparseArray sparseArray = processorSm.mCurrentNode.mChildren;
                MetadataRepo.Node node2 = sparseArray == null ? null : (MetadataRepo.Node) sparseArray.get(iCodePointAt);
                if (processorSm.mState == 2) {
                    if (node2 != null) {
                        processorSm.mCurrentNode = node2;
                        processorSm.mCurrentDepth++;
                    } else {
                        if (iCodePointAt == 65038) {
                            processorSm.reset();
                        } else if (iCodePointAt != 65039) {
                            MetadataRepo.Node node3 = processorSm.mCurrentNode;
                            if (node3.mData != null) {
                                if (processorSm.mCurrentDepth != 1) {
                                    processorSm.mFlushNode = node3;
                                    processorSm.reset();
                                } else if (processorSm.shouldUseEmojiPresentationStyleForSingleCodepoint()) {
                                    processorSm.mFlushNode = processorSm.mCurrentNode;
                                    processorSm.reset();
                                } else {
                                    processorSm.reset();
                                }
                                c = 3;
                            } else {
                                processorSm.reset();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (node2 == null) {
                    processorSm.reset();
                    c = 1;
                } else {
                    processorSm.mState = 2;
                    processorSm.mCurrentNode = node2;
                    processorSm.mCurrentDepth = 1;
                    c = 2;
                }
                processorSm.mLastCodepoint = iCodePointAt;
                if (c == 1) {
                    iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                } else if (c == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c == 3) {
                    if (z || !hasGlyph(charSequence, i4, iCharCount, processorSm.mFlushNode.mData)) {
                        zHandleEmoji = emojiProcessCallback.handleEmoji(charSequence, i4, iCharCount, processorSm.mFlushNode.mData);
                        i5++;
                    }
                }
            }
            break loop0;
        }
        if (processorSm.mState == 2 && processorSm.mCurrentNode.mData != null && ((processorSm.mCurrentDepth > 1 || processorSm.shouldUseEmojiPresentationStyleForSingleCodepoint()) && i5 < i3 && zHandleEmoji && (z || !hasGlyph(charSequence, i4, iCharCount, processorSm.mCurrentNode.mData)))) {
            emojiProcessCallback.handleEmoji(charSequence, i4, iCharCount, processorSm.mCurrentNode.mData);
        }
        return emojiProcessCallback.getResult();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EmojiProcessLookupCallback implements EmojiProcessCallback {
        public final int mOffset;
        public int start = -1;
        public int end = -1;

        public EmojiProcessLookupCallback(int i) {
            this.mOffset = i;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            int i3 = this.mOffset;
            if (i > i3 || i3 >= i2) {
                return i2 <= i3;
            }
            this.start = i;
            this.end = i2;
            return false;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final Object getResult() {
            return this;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MarkExclusionCallback implements EmojiProcessCallback {
        public String mExclusion;

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if (!TextUtils.equals(charSequence.subSequence(i, i2), this.mExclusion)) {
                return true;
            }
            typefaceEmojiRasterizer.mCache = (typefaceEmojiRasterizer.mCache & 3) | 4;
            return false;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final Object getResult() {
            return this;
        }
    }
}
