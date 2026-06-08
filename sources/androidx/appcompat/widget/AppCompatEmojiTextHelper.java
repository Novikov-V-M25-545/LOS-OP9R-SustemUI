package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import androidx.emoji2.viewsintegration.EmojiInputFilter;
import androidx.emoji2.viewsintegration.EmojiTextViewHelper;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppCompatEmojiTextHelper {
    public final EmojiTextViewHelper mEmojiTextViewHelper;
    public final TextView mView;

    public AppCompatEmojiTextHelper(TextView textView) {
        this.mView = textView;
        EmojiTextViewHelper emojiTextViewHelper = new EmojiTextViewHelper();
        EmojiTextViewHelper.SkippingHelper19 skippingHelper19 = new EmojiTextViewHelper.SkippingHelper19();
        EmojiTextViewHelper.HelperInternal19 helperInternal19 = new EmojiTextViewHelper.HelperInternal19();
        helperInternal19.mTextView = textView;
        helperInternal19.mEnabled = true;
        EmojiInputFilter emojiInputFilter = new EmojiInputFilter();
        emojiInputFilter.mTextView = textView;
        VarHandle.storeStoreFence();
        helperInternal19.mEmojiInputFilter = emojiInputFilter;
        VarHandle.storeStoreFence();
        skippingHelper19.mHelperDelegate = helperInternal19;
        VarHandle.storeStoreFence();
        emojiTextViewHelper.mHelper = skippingHelper19;
        VarHandle.storeStoreFence();
        this.mEmojiTextViewHelper = emojiTextViewHelper;
    }

    public final InputFilter[] getFilters(InputFilter[] inputFilterArr) {
        return this.mEmojiTextViewHelper.mHelper.getFilters(inputFilterArr);
    }

    public final void loadFromAttributes(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.mView.getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            this.mEmojiTextViewHelper.mHelper.setEnabled(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void setAllCaps(boolean z) {
        this.mEmojiTextViewHelper.mHelper.setAllCaps(z);
    }
}
