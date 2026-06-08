package androidx.compose.material3.internal;

import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DefaultPlatformTextStyle_androidKt {
    public static final PlatformTextStyle DefaultPlatformTextStyle;

    static {
        PlatformParagraphStyle platformParagraphStyle = new PlatformParagraphStyle();
        platformParagraphStyle.includeFontPadding = false;
        VarHandle.storeStoreFence();
        DefaultPlatformTextStyle = new PlatformTextStyle(null, platformParagraphStyle);
    }
}
