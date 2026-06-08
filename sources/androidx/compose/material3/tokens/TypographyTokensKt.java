package androidx.compose.material3.tokens;

import androidx.compose.material3.internal.DefaultPlatformTextStyle_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.LineHeightStyle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TypographyTokensKt {
    public static final TextStyle DefaultTextStyle;

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.Alignment.Center, 0);
        TextStyle textStyle = TextStyle.Default;
        PlatformTextStyle platformTextStyle = DefaultPlatformTextStyle_androidKt.DefaultPlatformTextStyle;
        DefaultTextStyle = TextStyle.m683copyp1EtxEg$default(textStyle, 0L, 0L, null, null, 0L, 0L, lineHeightStyle, 15204351);
    }
}
