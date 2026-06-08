package androidx.compose.material3.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.EmojiSupportMatch;
import androidx.compose.ui.text.ParagraphStyle;
import androidx.compose.ui.text.ParagraphStyleKt;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.SpanStyleKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.BrushStyle;
import androidx.compose.ui.text.style.ColorStyle;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextDrawStyleKt;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1 implements Function2 {
    public /* synthetic */ TextStyle $bodyLarge;
    public /* synthetic */ TextStyle $bodySmall;
    public /* synthetic */ Function3 $label;
    public /* synthetic */ State $labelContentColor;
    public /* synthetic */ State $labelProgress;
    public /* synthetic */ TextFieldImplKt$CommonDecorationBox$3$labelScope$1$1 $labelScope;
    public /* synthetic */ State $labelTextStyleColor;
    public /* synthetic */ boolean $overrideLabelTextStyleColor;

    /* JADX INFO: renamed from: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function2 {
        public /* synthetic */ Function3 $label;
        public /* synthetic */ TextFieldImplKt$CommonDecorationBox$3$labelScope$1$1 $labelScope;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:147)");
                }
                this.$label.invoke(this.$labelScope, composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextForegroundStyle brushStyle;
        PlatformSpanStyle platformSpanStyle;
        PlatformParagraphStyle platformParagraphStyle;
        Composer composer = (Composer) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
            }
            TextStyle textStyle = this.$bodyLarge;
            TextStyle textStyle2 = this.$bodySmall;
            float fFloatValue = ((Number) this.$labelProgress.getValue()).floatValue();
            SpanStyle spanStyle = textStyle.spanStyle;
            SpanStyle spanStyle2 = textStyle2.spanStyle;
            TextForegroundStyle textForegroundStyle = SpanStyleKt.DefaultColorForegroundStyle;
            TextForegroundStyle textForegroundStyle2 = spanStyle.textForegroundStyle;
            TextForegroundStyle textForegroundStyle3 = spanStyle2.textForegroundStyle;
            boolean z = textForegroundStyle2 instanceof BrushStyle;
            TextForegroundStyle.Unspecified unspecified = TextForegroundStyle.Unspecified.INSTANCE;
            if (!z && !(textForegroundStyle3 instanceof BrushStyle)) {
                long jM444lerpjxsXWHM = ColorKt.m444lerpjxsXWHM(fFloatValue, textForegroundStyle2.mo707getColor0d7_KjU(), textForegroundStyle3.mo707getColor0d7_KjU());
                brushStyle = unspecified;
                if (jM444lerpjxsXWHM != 16) {
                    ColorStyle colorStyle = new ColorStyle();
                    colorStyle.value = jM444lerpjxsXWHM;
                    if (jM444lerpjxsXWHM == 16) {
                        InlineClassHelperKt.throwIllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
                    }
                    VarHandle.storeStoreFence();
                    brushStyle = colorStyle;
                }
            } else if (z && (textForegroundStyle3 instanceof BrushStyle)) {
                BrushStyle brushStyle2 = (BrushStyle) textForegroundStyle2;
                BrushStyle brushStyle3 = (BrushStyle) textForegroundStyle3;
                Brush brush = (Brush) SpanStyleKt.lerpDiscrete(fFloatValue, brushStyle2.value, brushStyle3.value);
                float fLerp = MathHelpersKt.lerp(brushStyle2.alpha, brushStyle3.alpha, fFloatValue);
                brushStyle = unspecified;
                if (brush != null) {
                    if (brush instanceof SolidColor) {
                        long jM715modulateDxMtmZc = TextDrawStyleKt.m715modulateDxMtmZc(fLerp, ((SolidColor) brush).value);
                        brushStyle = unspecified;
                        if (jM715modulateDxMtmZc != 16) {
                            ColorStyle colorStyle2 = new ColorStyle();
                            colorStyle2.value = jM715modulateDxMtmZc;
                            if (jM715modulateDxMtmZc == 16) {
                                InlineClassHelperKt.throwIllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
                            }
                            VarHandle.storeStoreFence();
                            brushStyle = colorStyle2;
                        }
                    } else {
                        if (!(brush instanceof ShaderBrush)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        brushStyle = new BrushStyle((ShaderBrush) brush, fLerp);
                    }
                }
            } else {
                brushStyle = (TextForegroundStyle) SpanStyleKt.lerpDiscrete(fFloatValue, textForegroundStyle2, textForegroundStyle3);
            }
            TextForegroundStyle textForegroundStyle4 = brushStyle;
            FontFamily fontFamily = (FontFamily) SpanStyleKt.lerpDiscrete(fFloatValue, spanStyle.fontFamily, spanStyle2.fontFamily);
            long jM669lerpTextUnitInheritableC3pnCVY = SpanStyleKt.m669lerpTextUnitInheritableC3pnCVY(fFloatValue, spanStyle.fontSize, spanStyle2.fontSize);
            FontWeight fontWeight = spanStyle.fontWeight;
            if (fontWeight == null) {
                fontWeight = FontWeight.Normal;
            }
            FontWeight fontWeight2 = spanStyle2.fontWeight;
            if (fontWeight2 == null) {
                fontWeight2 = FontWeight.Normal;
            }
            FontWeight fontWeight3 = new FontWeight(RangesKt.coerceIn(MathHelpersKt.lerp(fontWeight.weight, fFloatValue, fontWeight2.weight), 1, 1000));
            FontStyle fontStyle = (FontStyle) SpanStyleKt.lerpDiscrete(fFloatValue, spanStyle.fontStyle, spanStyle2.fontStyle);
            FontSynthesis fontSynthesis = (FontSynthesis) SpanStyleKt.lerpDiscrete(fFloatValue, spanStyle.fontSynthesis, spanStyle2.fontSynthesis);
            String str = (String) SpanStyleKt.lerpDiscrete(fFloatValue, spanStyle.fontFeatureSettings, spanStyle2.fontFeatureSettings);
            long jM669lerpTextUnitInheritableC3pnCVY2 = SpanStyleKt.m669lerpTextUnitInheritableC3pnCVY(fFloatValue, spanStyle.letterSpacing, spanStyle2.letterSpacing);
            BaselineShift baselineShift = spanStyle.baselineShift;
            float f = baselineShift != null ? baselineShift.multiplier : 0.0f;
            BaselineShift baselineShift2 = spanStyle2.baselineShift;
            float fLerp2 = MathHelpersKt.lerp(f, baselineShift2 != null ? baselineShift2.multiplier : 0.0f, fFloatValue);
            TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
            TextGeometricTransform textGeometricTransform2 = TextGeometricTransform.None;
            if (textGeometricTransform == null) {
                textGeometricTransform = textGeometricTransform2;
            }
            TextGeometricTransform textGeometricTransform3 = spanStyle2.textGeometricTransform;
            if (textGeometricTransform3 != null) {
                textGeometricTransform2 = textGeometricTransform3;
            }
            TextGeometricTransform textGeometricTransform4 = new TextGeometricTransform(MathHelpersKt.lerp(textGeometricTransform.scaleX, textGeometricTransform2.scaleX, fFloatValue), MathHelpersKt.lerp(textGeometricTransform.skewX, textGeometricTransform2.skewX, fFloatValue));
            LocaleList localeList = (LocaleList) SpanStyleKt.lerpDiscrete(fFloatValue, spanStyle.localeList, spanStyle2.localeList);
            long jM444lerpjxsXWHM2 = ColorKt.m444lerpjxsXWHM(fFloatValue, spanStyle.background, spanStyle2.background);
            TextDecoration textDecoration = (TextDecoration) SpanStyleKt.lerpDiscrete(fFloatValue, spanStyle.textDecoration, spanStyle2.textDecoration);
            Shadow shadow = spanStyle.shadow;
            if (shadow == null) {
                shadow = new Shadow();
            }
            Shadow shadow2 = spanStyle2.shadow;
            if (shadow2 == null) {
                shadow2 = new Shadow();
            }
            Shadow shadow3 = new Shadow(MathHelpersKt.lerp(shadow.blurRadius, shadow2.blurRadius, fFloatValue), ColorKt.m444lerpjxsXWHM(fFloatValue, shadow.color, shadow2.color), OffsetKt.m387lerpWko1d7g(fFloatValue, shadow.offset, shadow2.offset));
            PlatformSpanStyle platformSpanStyle2 = spanStyle.platformStyle;
            PlatformSpanStyle platformSpanStyle3 = spanStyle2.platformStyle;
            if (platformSpanStyle2 == null && platformSpanStyle3 == null) {
                platformSpanStyle = null;
            } else {
                if (platformSpanStyle2 == null) {
                    platformSpanStyle2 = PlatformSpanStyle.Default;
                }
                platformSpanStyle = platformSpanStyle2;
            }
            DrawStyle drawStyle = (DrawStyle) SpanStyleKt.lerpDiscrete(fFloatValue, spanStyle.drawStyle, spanStyle2.drawStyle);
            BaselineShift baselineShift3 = new BaselineShift();
            baselineShift3.multiplier = fLerp2;
            VarHandle.storeStoreFence();
            SpanStyle spanStyle3 = new SpanStyle(textForegroundStyle4, jM669lerpTextUnitInheritableC3pnCVY, fontWeight3, fontStyle, fontSynthesis, fontFamily, str, jM669lerpTextUnitInheritableC3pnCVY2, baselineShift3, textGeometricTransform4, localeList, jM444lerpjxsXWHM2, textDecoration, shadow3, platformSpanStyle, drawStyle);
            ParagraphStyle paragraphStyle = textStyle.paragraphStyle;
            ParagraphStyle paragraphStyle2 = textStyle2.paragraphStyle;
            int i = ParagraphStyleKt.$r8$clinit;
            int i2 = ((TextAlign) SpanStyleKt.lerpDiscrete(fFloatValue, TextAlign.m712boximpl(paragraphStyle.textAlign), TextAlign.m712boximpl(paragraphStyle2.textAlign))).value;
            int i3 = paragraphStyle.textDirection;
            TextDirection textDirection = new TextDirection();
            textDirection.value = i3;
            VarHandle.storeStoreFence();
            int i4 = paragraphStyle2.textDirection;
            TextDirection textDirection2 = new TextDirection();
            textDirection2.value = i4;
            VarHandle.storeStoreFence();
            int i5 = ((TextDirection) SpanStyleKt.lerpDiscrete(fFloatValue, textDirection, textDirection2)).value;
            long jM669lerpTextUnitInheritableC3pnCVY3 = SpanStyleKt.m669lerpTextUnitInheritableC3pnCVY(fFloatValue, paragraphStyle.lineHeight, paragraphStyle2.lineHeight);
            TextIndent textIndent = paragraphStyle.textIndent;
            if (textIndent == null) {
                textIndent = TextIndent.None;
            }
            TextIndent textIndent2 = paragraphStyle2.textIndent;
            if (textIndent2 == null) {
                textIndent2 = TextIndent.None;
            }
            TextIndent textIndent3 = new TextIndent(SpanStyleKt.m669lerpTextUnitInheritableC3pnCVY(fFloatValue, textIndent.firstLine, textIndent2.firstLine), SpanStyleKt.m669lerpTextUnitInheritableC3pnCVY(fFloatValue, textIndent.restLine, textIndent2.restLine));
            PlatformParagraphStyle platformParagraphStyle2 = paragraphStyle.platformStyle;
            PlatformParagraphStyle platformParagraphStyle3 = paragraphStyle2.platformStyle;
            if (platformParagraphStyle2 == null && platformParagraphStyle3 == null) {
                platformParagraphStyle = null;
            } else {
                PlatformParagraphStyle platformParagraphStyle4 = PlatformParagraphStyle.Default;
                PlatformParagraphStyle platformParagraphStyle5 = platformParagraphStyle2 == null ? platformParagraphStyle4 : platformParagraphStyle2;
                boolean z2 = platformParagraphStyle5.includeFontPadding;
                if (platformParagraphStyle3 == null) {
                    platformParagraphStyle3 = platformParagraphStyle4;
                }
                boolean z3 = platformParagraphStyle3.includeFontPadding;
                if (z2 != z3) {
                    ((EmojiSupportMatch) SpanStyleKt.lerpDiscrete(fFloatValue, EmojiSupportMatch.m658boximpl(), EmojiSupportMatch.m658boximpl())).getClass();
                    platformParagraphStyle5 = new PlatformParagraphStyle(((Boolean) SpanStyleKt.lerpDiscrete(fFloatValue, Boolean.valueOf(z2), Boolean.valueOf(z3))).booleanValue());
                }
                platformParagraphStyle = platformParagraphStyle5;
            }
            LineHeightStyle lineHeightStyle = (LineHeightStyle) SpanStyleKt.lerpDiscrete(fFloatValue, paragraphStyle.lineHeightStyle, paragraphStyle2.lineHeightStyle);
            int i6 = paragraphStyle.lineBreak;
            LineBreak lineBreak = new LineBreak();
            lineBreak.mask = i6;
            VarHandle.storeStoreFence();
            int i7 = paragraphStyle2.lineBreak;
            LineBreak lineBreak2 = new LineBreak();
            lineBreak2.mask = i7;
            VarHandle.storeStoreFence();
            int i8 = ((LineBreak) SpanStyleKt.lerpDiscrete(fFloatValue, lineBreak, lineBreak2)).mask;
            int i9 = paragraphStyle.hyphens;
            Hyphens hyphens = new Hyphens();
            hyphens.value = i9;
            VarHandle.storeStoreFence();
            int i10 = paragraphStyle2.hyphens;
            Hyphens hyphens2 = new Hyphens();
            hyphens2.value = i10;
            VarHandle.storeStoreFence();
            TextStyle textStyle3 = new TextStyle(spanStyle3, new ParagraphStyle(i2, i5, jM669lerpTextUnitInheritableC3pnCVY3, textIndent3, platformParagraphStyle, lineHeightStyle, i8, ((Hyphens) SpanStyleKt.lerpDiscrete(fFloatValue, hyphens, hyphens2)).value, (TextMotion) SpanStyleKt.lerpDiscrete(fFloatValue, paragraphStyle.textMotion, paragraphStyle2.textMotion)));
            boolean z4 = this.$overrideLabelTextStyleColor;
            State state = this.$labelTextStyleColor;
            if (z4) {
                textStyle3 = TextStyle.m683copyp1EtxEg$default(textStyle3, ((Color) state.getValue()).value, 0L, null, null, 0L, 0L, null, 16777214);
            }
            long j = ((Color) this.$labelContentColor.getValue()).value;
            Function3 function3 = this.$label;
            TextFieldImplKt$CommonDecorationBox$3$labelScope$1$1 textFieldImplKt$CommonDecorationBox$3$labelScope$1$1 = this.$labelScope;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$label = function3;
            anonymousClass1.$labelScope = textFieldImplKt$CommonDecorationBox$3$labelScope$1$1;
            VarHandle.storeStoreFence();
            TextFieldImplKt.m319Decoration3JVO9M(j, textStyle3, ComposableLambdaKt.rememberComposableLambda(1157484991, true, anonymousClass1, composer, 54), composer, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
