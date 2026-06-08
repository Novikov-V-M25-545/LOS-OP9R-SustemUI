package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.ui.text.android.selection.WordIterator;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import java.lang.invoke.VarHandle;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextLayout {
    public LayoutHelper backingLayoutHelper;
    public WordIterator backingWordIterator;
    public int bottomPadding;
    public boolean didExceedMaxLines;
    public TextUtils.TruncateAt ellipsize;
    public boolean includePadding;
    public boolean isBoringLayout;
    public int lastLineExtra;
    public Paint.FontMetricsInt lastLineFontMetrics;
    public Layout layout;
    public float leftPadding;
    public int lineCount;
    public LineHeightStyleSpan[] lineHeightSpans;
    public Rect rect;
    public float rightPadding;
    public TextPaint textPaint;
    public int topPadding;

    public final int getHeight() {
        return (this.didExceedMaxLines ? this.layout.getLineBottom(this.lineCount - 1) : this.layout.getHeight()) + this.topPadding + this.bottomPadding + this.lastLineExtra;
    }

    public final float getHorizontalPadding(int i) {
        if (i == this.lineCount - 1) {
            return this.leftPadding + this.rightPadding;
        }
        return 0.0f;
    }

    public final LayoutHelper getLayoutHelper() {
        LayoutHelper layoutHelper = this.backingLayoutHelper;
        if (layoutHelper != null) {
            return layoutHelper;
        }
        Layout layout = this.layout;
        LayoutHelper layoutHelper2 = new LayoutHelper();
        layoutHelper2.layout = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iIndexOf$default = StringsKt.indexOf$default(layoutHelper2.layout.getText(), '\n', length, 4);
            length = iIndexOf$default < 0 ? layoutHelper2.layout.getText().length() : iIndexOf$default + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < layoutHelper2.layout.getText().length());
        layoutHelper2.paragraphEnds = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        layoutHelper2.paragraphBidi = arrayList2;
        layoutHelper2.bidiProcessedParagraphs = new boolean[((ArrayList) layoutHelper2.paragraphEnds).size()];
        ((ArrayList) layoutHelper2.paragraphEnds).size();
        VarHandle.storeStoreFence();
        this.backingLayoutHelper = layoutHelper2;
        return layoutHelper2;
    }

    public final float getLineBaseline(int i) {
        return this.topPadding + ((i != this.lineCount + (-1) || this.lastLineFontMetrics == null) ? this.layout.getLineBaseline(i) : getLineTop(i) - this.lastLineFontMetrics.ascent);
    }

    public final float getLineBottom(int i) {
        int i2 = this.lineCount;
        if (i != i2 - 1 || this.lastLineFontMetrics == null) {
            return this.topPadding + this.layout.getLineBottom(i) + (i == i2 + (-1) ? this.bottomPadding : 0);
        }
        return this.layout.getLineBottom(i - 1) + this.lastLineFontMetrics.bottom;
    }

    public final int getLineEnd(int i) {
        Layout layout = this.layout;
        TextAndroidCanvas textAndroidCanvas = TextLayout_androidKt.SharedTextAndroidCanvas;
        return (layout.getEllipsisCount(i) <= 0 || this.ellipsize != TextUtils.TruncateAt.END) ? this.layout.getLineEnd(i) : this.layout.getText().length();
    }

    public final float getLineTop(int i) {
        return this.layout.getLineTop(i) + (i == 0 ? 0 : this.topPadding);
    }

    public final float getPrimaryHorizontal(int i, boolean z) {
        return getHorizontalPadding(this.layout.getLineForOffset(i)) + getLayoutHelper().getHorizontalPosition(i, true, z);
    }

    public final float getSecondaryHorizontal(int i, boolean z) {
        return getHorizontalPadding(this.layout.getLineForOffset(i)) + getLayoutHelper().getHorizontalPosition(i, false, z);
    }

    public final WordIterator getWordIterator() {
        WordIterator wordIterator = this.backingWordIterator;
        if (wordIterator != null) {
            return wordIterator;
        }
        CharSequence text = this.layout.getText();
        int length = this.layout.getText().length();
        Locale textLocale = this.textPaint.getTextLocale();
        WordIterator wordIterator2 = new WordIterator();
        wordIterator2.charSequence = text;
        if (text.length() < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("input start index is outside the CharSequence");
        }
        if (length < 0 || length > text.length()) {
            InlineClassHelperKt.throwIllegalArgumentException("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(textLocale);
        wordIterator2.iterator = wordInstance;
        wordIterator2.start = Math.max(0, -50);
        wordIterator2.end = Math.min(text.length(), length + 50);
        wordInstance.setText(new CharSequenceCharacterIterator(length, text));
        VarHandle.storeStoreFence();
        this.backingWordIterator = wordIterator2;
        return wordIterator2;
    }
}
