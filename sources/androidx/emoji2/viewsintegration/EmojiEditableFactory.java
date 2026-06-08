package androidx.emoji2.viewsintegration;

import android.text.Editable;
import androidx.emoji2.text.SpannableBuilder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EmojiEditableFactory extends Editable.Factory {
    public static final Object INSTANCE_LOCK = new Object();
    public static volatile EmojiEditableFactory sInstance;
    public static Class sWatcherClass;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = sWatcherClass;
        if (cls == null) {
            return super.newEditable(charSequence);
        }
        SpannableBuilder spannableBuilder = new SpannableBuilder(charSequence);
        spannableBuilder.mWatchers = new ArrayList();
        spannableBuilder.mWatcherClass = cls;
        VarHandle.storeStoreFence();
        return spannableBuilder;
    }
}
