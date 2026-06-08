package androidx.compose.ui.text;

import androidx.compose.foundation.OverscrollConfiguration$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.DefaultPlatformTextStyle_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.ColorStyle;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnit;
import java.lang.invoke.VarHandle;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextStyle {
    public static final TextStyle Default = new TextStyle(0, 0, null, null, 0, 0, 0, 0, 16777215);
    public final ParagraphStyle paragraphStyle;
    public final PlatformTextStyle platformStyle;
    public final SpanStyle spanStyle;

    public TextStyle(SpanStyle spanStyle, ParagraphStyle paragraphStyle, PlatformTextStyle platformTextStyle) {
        this.spanStyle = spanStyle;
        this.paragraphStyle = paragraphStyle;
        this.platformStyle = platformTextStyle;
    }

    /* JADX INFO: renamed from: copy-p1EtxEg$default, reason: not valid java name */
    public static TextStyle m683copyp1EtxEg$default(TextStyle textStyle, long j, long j2, FontWeight fontWeight, FontFamily fontFamily, long j3, long j4, LineHeightStyle lineHeightStyle, int i) {
        BaselineShift baselineShift;
        TextGeometricTransform textGeometricTransform;
        long j5;
        TextForegroundStyle textForegroundStyle;
        PlatformTextStyle platformTextStyle = DefaultPlatformTextStyle_androidKt.DefaultPlatformTextStyle;
        long jMo707getColor0d7_KjU = (i & 1) != 0 ? textStyle.spanStyle.textForegroundStyle.mo707getColor0d7_KjU() : j;
        long j6 = (i & 2) != 0 ? textStyle.spanStyle.fontSize : j2;
        FontWeight fontWeight2 = (i & 4) != 0 ? textStyle.spanStyle.fontWeight : fontWeight;
        SpanStyle spanStyle = textStyle.spanStyle;
        FontStyle fontStyle = spanStyle.fontStyle;
        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
        FontFamily fontFamily2 = (i & 32) != 0 ? spanStyle.fontFamily : fontFamily;
        String str = spanStyle.fontFeatureSettings;
        long j7 = (i & 128) != 0 ? spanStyle.letterSpacing : j3;
        BaselineShift baselineShift2 = spanStyle.baselineShift;
        TextGeometricTransform textGeometricTransform2 = spanStyle.textGeometricTransform;
        LocaleList localeList = spanStyle.localeList;
        long j8 = spanStyle.background;
        TextDecoration textDecoration = spanStyle.textDecoration;
        Shadow shadow = spanStyle.shadow;
        DrawStyle drawStyle = spanStyle.drawStyle;
        int i2 = (i & 32768) != 0 ? textStyle.paragraphStyle.textAlign : 3;
        ParagraphStyle paragraphStyle = textStyle.paragraphStyle;
        int i3 = paragraphStyle.textDirection;
        if ((i & LineageHardwareManager.FEATURE_COLOR_BALANCE) != 0) {
            baselineShift = baselineShift2;
            textGeometricTransform = textGeometricTransform2;
            j5 = paragraphStyle.lineHeight;
        } else {
            baselineShift = baselineShift2;
            textGeometricTransform = textGeometricTransform2;
            j5 = j4;
        }
        TextIndent textIndent = paragraphStyle.textIndent;
        PlatformTextStyle platformTextStyle2 = (i & LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES) != 0 ? textStyle.platformStyle : platformTextStyle;
        LineHeightStyle lineHeightStyle2 = (i & 1048576) != 0 ? paragraphStyle.lineHeightStyle : lineHeightStyle;
        int i4 = paragraphStyle.lineBreak;
        int i5 = (i & 4194304) != 0 ? paragraphStyle.hyphens : 2;
        TextMotion textMotion = paragraphStyle.textMotion;
        int i6 = i5;
        long jMo707getColor0d7_KjU2 = spanStyle.textForegroundStyle.mo707getColor0d7_KjU();
        int i7 = Color.$r8$clinit;
        if (ULong.m2651equalsimpl0(jMo707getColor0d7_KjU, jMo707getColor0d7_KjU2)) {
            textForegroundStyle = spanStyle.textForegroundStyle;
        } else if (jMo707getColor0d7_KjU != 16) {
            ColorStyle colorStyle = new ColorStyle();
            colorStyle.value = jMo707getColor0d7_KjU;
            if (jMo707getColor0d7_KjU == 16) {
                InlineClassHelperKt.throwIllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
            }
            VarHandle.storeStoreFence();
            textForegroundStyle = colorStyle;
        } else {
            textForegroundStyle = TextForegroundStyle.Unspecified.INSTANCE;
        }
        return new TextStyle(new SpanStyle(textForegroundStyle, j6, fontWeight2, fontStyle, fontSynthesis, fontFamily2, str, j7, baselineShift, textGeometricTransform, localeList, j8, textDecoration, shadow, platformTextStyle2 != null ? platformTextStyle2.spanStyle : null, drawStyle), new ParagraphStyle(i2, i3, j5, textIndent, platformTextStyle2 != null ? platformTextStyle2.paragraphStyle : null, lineHeightStyle2, i4, i6, textMotion), platformTextStyle2);
    }

    /* JADX INFO: renamed from: merge-dA7vx0o$default, reason: not valid java name */
    public static TextStyle m684mergedA7vx0o$default(TextStyle textStyle, long j, long j2, FontWeight fontWeight, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? TextUnit.Unspecified : j2;
        FontWeight fontWeight2 = (i2 & 4) != 0 ? null : fontWeight;
        long j6 = (i2 & 128) != 0 ? TextUnit.Unspecified : j3;
        long j7 = Color.Unspecified;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j8 = (i2 & LineageHardwareManager.FEATURE_COLOR_BALANCE) != 0 ? TextUnit.Unspecified : j4;
        SpanStyle spanStyleM668fastMergedSHsh3o = SpanStyleKt.m668fastMergedSHsh3o(textStyle.spanStyle, j, null, Float.NaN, j5, fontWeight2, null, null, null, null, j6, null, null, null, j7, null, null, null, null);
        ParagraphStyle paragraphStyleM667fastMergej5T8yCg = ParagraphStyleKt.m667fastMergej5T8yCg(textStyle.paragraphStyle, i3, 0, j8, null, null, null, 0, 0, null);
        return (textStyle.spanStyle == spanStyleM668fastMergedSHsh3o && textStyle.paragraphStyle == paragraphStyleM667fastMergej5T8yCg) ? textStyle : new TextStyle(spanStyleM668fastMergedSHsh3o, paragraphStyleM667fastMergej5T8yCg);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStyle)) {
            return false;
        }
        TextStyle textStyle = (TextStyle) obj;
        return Intrinsics.areEqual(this.spanStyle, textStyle.spanStyle) && Intrinsics.areEqual(this.paragraphStyle, textStyle.paragraphStyle) && Intrinsics.areEqual(this.platformStyle, textStyle.platformStyle);
    }

    public final Brush getBrush() {
        return this.spanStyle.textForegroundStyle.getBrush();
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m685getColor0d7_KjU() {
        return this.spanStyle.textForegroundStyle.mo707getColor0d7_KjU();
    }

    public final boolean hasSameLayoutAffectingAttributes(TextStyle textStyle) {
        if (this != textStyle) {
            return Intrinsics.areEqual(this.paragraphStyle, textStyle.paragraphStyle) && this.spanStyle.hasSameLayoutAffectingAttributes$ui_text(textStyle.spanStyle);
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = (this.paragraphStyle.hashCode() + (this.spanStyle.hashCode() * 31)) * 31;
        PlatformTextStyle platformTextStyle = this.platformStyle;
        return iHashCode + (platformTextStyle != null ? platformTextStyle.hashCode() : 0);
    }

    public final TextStyle merge(TextStyle textStyle) {
        return (textStyle == null || textStyle.equals(Default)) ? this : new TextStyle(this.spanStyle.merge(textStyle.spanStyle), this.paragraphStyle.merge(textStyle.paragraphStyle));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) Color.m442toStringimpl(m685getColor0d7_KjU()));
        sb.append(", brush=");
        sb.append(getBrush());
        sb.append(", alpha=");
        SpanStyle spanStyle = this.spanStyle;
        sb.append(spanStyle.textForegroundStyle.getAlpha());
        sb.append(", fontSize=");
        sb.append((Object) TextUnit.m770toStringimpl(spanStyle.fontSize));
        sb.append(", fontWeight=");
        sb.append(spanStyle.fontWeight);
        sb.append(", fontStyle=");
        sb.append(spanStyle.fontStyle);
        sb.append(", fontSynthesis=");
        sb.append(spanStyle.fontSynthesis);
        sb.append(", fontFamily=");
        sb.append(spanStyle.fontFamily);
        sb.append(", fontFeatureSettings=");
        sb.append(spanStyle.fontFeatureSettings);
        sb.append(", letterSpacing=");
        sb.append((Object) TextUnit.m770toStringimpl(spanStyle.letterSpacing));
        sb.append(", baselineShift=");
        sb.append(spanStyle.baselineShift);
        sb.append(", textGeometricTransform=");
        sb.append(spanStyle.textGeometricTransform);
        sb.append(", localeList=");
        sb.append(spanStyle.localeList);
        sb.append(", background=");
        OverscrollConfiguration$$ExternalSyntheticOutline0.m(spanStyle.background, ", textDecoration=", sb);
        sb.append(spanStyle.textDecoration);
        sb.append(", shadow=");
        sb.append(spanStyle.shadow);
        sb.append(", drawStyle=");
        sb.append(spanStyle.drawStyle);
        sb.append(", textAlign=");
        ParagraphStyle paragraphStyle = this.paragraphStyle;
        sb.append((Object) TextAlign.m713toStringimpl(paragraphStyle.textAlign));
        sb.append(", textDirection=");
        sb.append((Object) TextDirection.m714toStringimpl(paragraphStyle.textDirection));
        sb.append(", lineHeight=");
        sb.append((Object) TextUnit.m770toStringimpl(paragraphStyle.lineHeight));
        sb.append(", textIndent=");
        sb.append(paragraphStyle.textIndent);
        sb.append(", platformStyle=");
        sb.append(this.platformStyle);
        sb.append(", lineHeightStyle=");
        sb.append(paragraphStyle.lineHeightStyle);
        sb.append(", lineBreak=");
        sb.append((Object) LineBreak.m709toStringimpl(paragraphStyle.lineBreak));
        sb.append(", hyphens=");
        sb.append((Object) Hyphens.m708toStringimpl(paragraphStyle.hyphens));
        sb.append(", textMotion=");
        sb.append(paragraphStyle.textMotion);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextStyle(SpanStyle spanStyle, ParagraphStyle paragraphStyle) {
        PlatformSpanStyle platformSpanStyle = spanStyle.platformStyle;
        PlatformParagraphStyle platformParagraphStyle = paragraphStyle.platformStyle;
        this(spanStyle, paragraphStyle, (platformSpanStyle == null && platformParagraphStyle == null) ? null : new PlatformTextStyle(platformSpanStyle, platformParagraphStyle));
    }

    public TextStyle(long j, long j2, FontWeight fontWeight, FontFamily fontFamily, long j3, int i, int i2, long j4, int i3) {
        this(new SpanStyle((i3 & 1) != 0 ? Color.Unspecified : j, (i3 & 2) != 0 ? TextUnit.Unspecified : j2, (i3 & 4) != 0 ? null : fontWeight, (FontStyle) null, (FontSynthesis) null, (i3 & 32) != 0 ? null : fontFamily, (String) null, (i3 & 128) != 0 ? TextUnit.Unspecified : j3, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, Color.Unspecified, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null), new ParagraphStyle((32768 & i3) != 0 ? 0 : i, (65536 & i3) == 0 ? i2 : 0, (i3 & LineageHardwareManager.FEATURE_COLOR_BALANCE) != 0 ? TextUnit.Unspecified : j4, null, null, null, 0, 0, null), null);
    }
}
