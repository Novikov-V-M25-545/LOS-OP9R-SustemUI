package androidx.compose.ui.text;

import android.util.Log;
import androidx.compose.runtime.saveable.SaveableHolder;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.AndroidLocaleDelegateAPI24;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.intl.PlatformLocaleKt;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import com.android.app.viewcapture.data.ViewNode;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SaversKt {
    public static final SaverKt.AnonymousClass1 AnnotatedStringSaver;
    public static final SaverKt.AnonymousClass1 AnnotationRangeListSaver;
    public static final SaverKt.AnonymousClass1 AnnotationRangeSaver;
    public static final SaverKt.AnonymousClass1 BaselineShiftSaver;
    public static final SaverKt.AnonymousClass1 ClickableSaver;
    public static final SaversKt$NonNullValueClassSaver$1 ColorSaver;
    public static final SaverKt.AnonymousClass1 FontWeightSaver;
    public static final SaverKt.AnonymousClass1 LineHeightStyleSaver;
    public static final SaverKt.AnonymousClass1 LinkSaver;
    public static final SaverKt.AnonymousClass1 LocaleListSaver;
    public static final SaverKt.AnonymousClass1 LocaleSaver;
    public static final SaversKt$NonNullValueClassSaver$1 OffsetSaver;
    public static final SaverKt.AnonymousClass1 ParagraphStyleSaver;
    public static final SaverKt.AnonymousClass1 ShadowSaver;
    public static final SaverKt.AnonymousClass1 SpanStyleSaver;
    public static final SaverKt.AnonymousClass1 TextDecorationSaver;
    public static final SaverKt.AnonymousClass1 TextGeometricTransformSaver;
    public static final SaverKt.AnonymousClass1 TextIndentSaver;
    public static final SaverKt.AnonymousClass1 TextLinkStylesSaver;
    public static final SaverKt.AnonymousClass1 TextRangeSaver;
    public static final SaversKt$NonNullValueClassSaver$1 TextUnitSaver;
    public static final SaverKt.AnonymousClass1 UrlAnnotationSaver;
    public static final SaverKt.AnonymousClass1 VerbatimTtsAnnotationSaver;

    static {
        final int i = 0;
        final int i2 = 3;
        AnnotatedStringSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i3), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i4 = 0; i4 < size2; i4++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i4), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i5 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i5;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i6 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i6;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i7 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i7;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i8 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i8;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i3;
                int i4;
                int i5 = 0;
                switch (i2) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i6 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i5 < size) {
                            Object obj32 = list12.get(i5);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i5++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i5 < size2) {
                            Object obj33 = list13.get(i5);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i5++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i7 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i7);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i8 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i9 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i10 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i11 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i3 = i10;
                            i4 = i11;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i3 = i10;
                            i4 = i11;
                        }
                        return new ParagraphStyle(i8, i9, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i3, i4, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i12 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i3 = 8;
        final int i4 = 14;
        AnnotationRangeListSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i3) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i5 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i5;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i6 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i6;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i7 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i7;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i8 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i8;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i5 = 0;
                switch (i4) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i6 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i5 < size) {
                            Object obj32 = list12.get(i5);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i5++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i5 < size2) {
                            Object obj33 = list13.get(i5);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i5++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i7 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i7);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i8 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i9 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i10 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i11 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i10;
                            i42 = i11;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i10;
                            i42 = i11;
                        }
                        return new ParagraphStyle(i8, i9, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i12 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i5 = 1;
        AnnotationRangeSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i5) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i6 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i6;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i7 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i7;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i8 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i8;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i5) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i6 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i7 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i7);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i8 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i9 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i10 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i11 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i10;
                            i42 = i11;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i10;
                            i42 = i11;
                        }
                        return new ParagraphStyle(i8, i9, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i12 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i6 = 17;
        VerbatimTtsAnnotationSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i6) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i7 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i7;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i8 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i8;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i6) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i7 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i7);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i8 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i9 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i10 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i11 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i10;
                            i42 = i11;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i10;
                            i42 = i11;
                        }
                        return new ParagraphStyle(i8, i9, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i12 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i7 = 18;
        UrlAnnotationSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i7) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i8 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i8;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i7) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i8 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i9 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i10 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i11 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i10;
                            i42 = i11;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i10;
                            i42 = i11;
                        }
                        return new ParagraphStyle(i8, i9, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i12 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i8 = 6;
        LinkSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i8) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i9 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i10 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i11 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i10;
                            i42 = i11;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i10;
                            i42 = i11;
                        }
                        return new ParagraphStyle(i82, i9, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i12 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i9 = 16;
        final int i10 = 19;
        ClickableSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i9) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i10) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i11 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i11;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i11;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i12 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        Function2 function2 = new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i10) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        };
        final int i11 = 20;
        ParagraphStyleSaver = SaverKt.Saver(function2, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i11) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i12 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        Function2 function22 = new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i11) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        };
        final int i12 = 21;
        SpanStyleSaver = SaverKt.Saver(function22, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i12) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        Function2 function23 = new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i12) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        };
        final int i13 = 2;
        TextLinkStylesSaver = SaverKt.Saver(function23, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i13) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        Function2 function24 = new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i13) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        };
        final int i14 = 4;
        TextDecorationSaver = SaverKt.Saver(function24, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i14) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i15 = 5;
        TextGeometricTransformSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i2) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i15) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        TextIndentSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i14) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i8) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i16 = 7;
        FontWeightSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i15) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i16) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        BaselineShiftSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i16) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i3) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i17 = 9;
        TextRangeSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i17) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i17) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i18 = 10;
        ShadowSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i18) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$1, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$1, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$12, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i18) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = new SaversKt$NonNullValueClassSaver$1();
        saversKt$NonNullValueClassSaver$1.$save = SaversKt$ColorSaver$1.INSTANCE;
        saversKt$NonNullValueClassSaver$1.$restore = SaversKt$ColorSaver$2.INSTANCE;
        VarHandle.storeStoreFence();
        ColorSaver = saversKt$NonNullValueClassSaver$1;
        final int i19 = 11;
        Function2 function25 = new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i19) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$12, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$12, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$122 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$122, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$122, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        };
        Function1 function1 = new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i19) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$12 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$12 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$122 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$122 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$122.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        };
        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = new SaversKt$NonNullValueClassSaver$1();
        saversKt$NonNullValueClassSaver$12.$save = function25;
        saversKt$NonNullValueClassSaver$12.$restore = function1;
        VarHandle.storeStoreFence();
        TextUnitSaver = saversKt$NonNullValueClassSaver$12;
        final int i20 = 12;
        Function2 function26 = new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i20) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$122 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$122, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$122, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1222 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$1222, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$13, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$1222, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        };
        Function1 function12 = new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i20) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$122 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$122 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$122.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$122 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$122.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1222 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$1222 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$1222.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        };
        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = new SaversKt$NonNullValueClassSaver$1();
        saversKt$NonNullValueClassSaver$13.$save = function26;
        saversKt$NonNullValueClassSaver$13.$restore = function12;
        VarHandle.storeStoreFence();
        OffsetSaver = saversKt$NonNullValueClassSaver$13;
        final int i21 = 13;
        LocaleListSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i21) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$122 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$122, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$122, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1222 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$1222, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$132 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$132, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$132, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$1222, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i21) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$122 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$122 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$122.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$122 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$122.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1222 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$1222 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$1222.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$132 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$132 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$132.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        final int i22 = 15;
        LocaleSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i4) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$122 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$122, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$122, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1222 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$1222, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$132 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$132, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$132, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$1222, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i22) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$122 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$122 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$122.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$122 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$122.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1222 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$1222 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$1222.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$132 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$132 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$132.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
        LineHeightStyleSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objSave;
                switch (i22) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(annotatedString.text, SaversKt.save(annotatedString.annotations, SaversKt.AnnotationRangeListSaver, (SaveableHolder) obj));
                    case 1:
                        SaveableHolder saveableHolder = (SaveableHolder) obj;
                        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                        Object obj3 = range.item;
                        if (obj3 instanceof ParagraphStyle) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof SpanStyle) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof VerbatimTtsAnnotation) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof UrlAnnotation) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof LinkAnnotation.Url) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof LinkAnnotation.Clickable) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof StringAnnotation)) {
                                throw new UnsupportedOperationException();
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (annotationType.ordinal()) {
                            case 0:
                                objSave = SaversKt.save((ParagraphStyle) obj3, SaversKt.ParagraphStyleSaver, saveableHolder);
                                break;
                            case 1:
                                objSave = SaversKt.save((SpanStyle) obj3, SaversKt.SpanStyleSaver, saveableHolder);
                                break;
                            case 2:
                                objSave = SaversKt.save((VerbatimTtsAnnotation) obj3, SaversKt.VerbatimTtsAnnotationSaver, saveableHolder);
                                break;
                            case 3:
                                objSave = SaversKt.save((UrlAnnotation) obj3, SaversKt.UrlAnnotationSaver, saveableHolder);
                                break;
                            case 4:
                                objSave = SaversKt.save((LinkAnnotation.Url) obj3, SaversKt.LinkSaver, saveableHolder);
                                break;
                            case 5:
                                objSave = SaversKt.save((LinkAnnotation.Clickable) obj3, SaversKt.ClickableSaver, saveableHolder);
                                break;
                            case 6:
                                objSave = ((StringAnnotation) obj3).value;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    case 2:
                        return Integer.valueOf(((TextDecoration) obj2).mask);
                    case 3:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
                    case 4:
                        SaveableHolder saveableHolder2 = (SaveableHolder) obj;
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM765boximpl = TextUnit.m765boximpl(textIndent.firstLine);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$122 = SaversKt.TextUnitSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM765boximpl, saversKt$NonNullValueClassSaver$122, saveableHolder2), SaversKt.save(TextUnit.m765boximpl(textIndent.restLine), saversKt$NonNullValueClassSaver$122, saveableHolder2));
                    case 5:
                        return Integer.valueOf(((FontWeight) obj2).weight);
                    case 6:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(url.url, SaversKt.save(url.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case 7:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 8:
                        SaveableHolder saveableHolder3 = (SaveableHolder) obj;
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save((AnnotatedString.Range) list.get(i32), SaversKt.AnnotationRangeSaver, saveableHolder3));
                        }
                        return arrayList;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (textRange.packedValue >> 32)), Integer.valueOf((int) (textRange.packedValue & 4294967295L)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        SaveableHolder saveableHolder4 = (SaveableHolder) obj;
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m434boximpl(shadow.color), SaversKt.ColorSaver, saveableHolder4), SaversKt.save(Offset.m379boximpl(shadow.offset), SaversKt.OffsetSaver, saveableHolder4), Float.valueOf(shadow.blurRadius));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        TextUnit textUnit = (TextUnit) obj2;
                        if (textUnit != null ? TextUnit.m766equalsimpl0(textUnit.packedValue, TextUnit.Unspecified) : false) {
                            return Boolean.FALSE;
                        }
                        Float fValueOf = Float.valueOf(TextUnit.m768getValueimpl(textUnit.packedValue));
                        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(textUnit.packedValue);
                        TextUnitType textUnitType = new TextUnitType();
                        textUnitType.type = jM767getTypeUIouoOA;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(fValueOf, textUnitType);
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        Offset offset = (Offset) obj2;
                        return offset != null ? Offset.m381equalsimpl0(offset.packedValue, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32))), Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        SaveableHolder saveableHolder5 = (SaveableHolder) obj;
                        List list2 = ((LocaleList) obj2).localeList;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i42 = 0; i42 < size2; i42++) {
                            arrayList2.add(SaversKt.save((Locale) list2.get(i42), SaversKt.LocaleSaver, saveableHolder5));
                        }
                        return arrayList2;
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return ((Locale) obj2).platformLocale.toLanguageTag();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj2;
                        float f = lineHeightStyle.alignment;
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = f;
                        VarHandle.storeStoreFence();
                        int i52 = lineHeightStyle.trim;
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = i52;
                        VarHandle.storeStoreFence();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(alignment, trim, mode);
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(clickable.tag, SaversKt.save(clickable.styles, SaversKt.TextLinkStylesSaver, (SaveableHolder) obj));
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return ((VerbatimTtsAnnotation) obj2).verbatim;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return ((UrlAnnotation) obj2).url;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        SaveableHolder saveableHolder6 = (SaveableHolder) obj;
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        TextAlign textAlignM712boximpl = TextAlign.m712boximpl(paragraphStyle.textAlign);
                        int i62 = paragraphStyle.textDirection;
                        TextDirection textDirection = new TextDirection();
                        textDirection.value = i62;
                        VarHandle.storeStoreFence();
                        Object objSave2 = SaversKt.save(TextUnit.m765boximpl(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, saveableHolder6);
                        TextIndent textIndent2 = paragraphStyle.textIndent;
                        TextIndent textIndent3 = TextIndent.None;
                        Object objSave3 = SaversKt.save(textIndent2, SaversKt.TextIndentSaver, saveableHolder6);
                        Object objSave4 = SaversKt.save(paragraphStyle.platformStyle, Savers_androidKt.PlatformParagraphStyleSaver, saveableHolder6);
                        LineHeightStyle lineHeightStyle2 = paragraphStyle.lineHeightStyle;
                        LineHeightStyle lineHeightStyle3 = LineHeightStyle.Default;
                        Object objSave5 = SaversKt.save(lineHeightStyle2, SaversKt.LineHeightStyleSaver, saveableHolder6);
                        int i72 = paragraphStyle.lineBreak;
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = i72;
                        VarHandle.storeStoreFence();
                        Object objSave6 = SaversKt.save(lineBreak, Savers_androidKt.LineBreakSaver, saveableHolder6);
                        int i82 = paragraphStyle.hyphens;
                        Hyphens hyphens = new Hyphens();
                        hyphens.value = i82;
                        VarHandle.storeStoreFence();
                        return CollectionsKt__CollectionsKt.arrayListOf(textAlignM712boximpl, textDirection, objSave2, objSave3, objSave4, objSave5, objSave6, hyphens, SaversKt.save(paragraphStyle.textMotion, Savers_androidKt.TextMotionSaver, saveableHolder6));
                    case 20:
                        SaveableHolder saveableHolder7 = (SaveableHolder) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM434boximpl = Color.m434boximpl(spanStyle.textForegroundStyle.mo707getColor0d7_KjU());
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1222 = SaversKt.ColorSaver;
                        Object objSave7 = SaversKt.save(colorM434boximpl, saversKt$NonNullValueClassSaver$1222, saveableHolder7);
                        TextUnit textUnitM765boximpl2 = TextUnit.m765boximpl(spanStyle.fontSize);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$132 = SaversKt.TextUnitSaver;
                        Object objSave8 = SaversKt.save(textUnitM765boximpl2, saversKt$NonNullValueClassSaver$132, saveableHolder7);
                        FontWeight fontWeight = spanStyle.fontWeight;
                        FontWeight fontWeight2 = FontWeight.W400;
                        Object objSave9 = SaversKt.save(fontWeight, SaversKt.FontWeightSaver, saveableHolder7);
                        FontStyle fontStyle = spanStyle.fontStyle;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        String str = spanStyle.fontFeatureSettings;
                        Object objSave10 = SaversKt.save(TextUnit.m765boximpl(spanStyle.letterSpacing), saversKt$NonNullValueClassSaver$132, saveableHolder7);
                        Object objSave11 = SaversKt.save(spanStyle.baselineShift, SaversKt.BaselineShiftSaver, saveableHolder7);
                        Object objSave12 = SaversKt.save(spanStyle.textGeometricTransform, SaversKt.TextGeometricTransformSaver, saveableHolder7);
                        LocaleList localeList = spanStyle.localeList;
                        LocaleList localeList2 = LocaleList.Empty;
                        Object objSave13 = SaversKt.save(localeList, SaversKt.LocaleListSaver, saveableHolder7);
                        Object objSave14 = SaversKt.save(Color.m434boximpl(spanStyle.background), saversKt$NonNullValueClassSaver$1222, saveableHolder7);
                        Object objSave15 = SaversKt.save(spanStyle.textDecoration, SaversKt.TextDecorationSaver, saveableHolder7);
                        Shadow shadow2 = spanStyle.shadow;
                        Shadow shadow3 = Shadow.None;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave7, objSave8, objSave9, fontStyle, fontSynthesis, -1, str, objSave10, objSave11, objSave12, objSave13, objSave14, objSave15, SaversKt.save(shadow2, SaversKt.ShadowSaver, saveableHolder7));
                    default:
                        SaveableHolder saveableHolder8 = (SaveableHolder) obj;
                        TextLinkStyles textLinkStyles = (TextLinkStyles) obj2;
                        SpanStyle spanStyle2 = textLinkStyles.style;
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(spanStyle2, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.focusedStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.hoveredStyle, anonymousClass1, saveableHolder8), SaversKt.save(textLinkStyles.pressedStyle, anonymousClass1, saveableHolder8));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextMotion textMotion;
                int i32;
                int i42;
                int i52 = 0;
                switch (i9) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        String str = obj2 != null ? (String) obj2 : null;
                        str.getClass();
                        Object obj3 = list.get(1);
                        return new LinkAnnotation.Url(str, (Intrinsics.areEqual(obj3, Boolean.FALSE) || obj3 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj3), null, 4);
                    case 1:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        AnnotationType annotationType = obj4 != null ? (AnnotationType) obj4 : null;
                        annotationType.getClass();
                        Object obj5 = list2.get(2);
                        Integer num = obj5 != null ? (Integer) obj5 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj6 = list2.get(3);
                        Integer num2 = obj6 != null ? (Integer) obj6 : null;
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        Object obj7 = list2.get(4);
                        String str2 = obj7 != null ? (String) obj7 : null;
                        str2.getClass();
                        switch (annotationType.ordinal()) {
                            case 0:
                                Object obj8 = list2.get(1);
                                ParagraphStyle paragraphStyle = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (ParagraphStyle) SaversKt.ParagraphStyleSaver.$restore.invoke(obj8);
                                paragraphStyle.getClass();
                                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                            case 1:
                                Object obj9 = list2.get(1);
                                SpanStyle spanStyle = (Intrinsics.areEqual(obj9, Boolean.FALSE) || obj9 == null) ? null : (SpanStyle) SaversKt.SpanStyleSaver.$restore.invoke(obj9);
                                spanStyle.getClass();
                                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                            case 2:
                                Object obj10 = list2.get(1);
                                VerbatimTtsAnnotation verbatimTtsAnnotation = (Intrinsics.areEqual(obj10, Boolean.FALSE) || obj10 == null) ? null : (VerbatimTtsAnnotation) SaversKt.VerbatimTtsAnnotationSaver.$restore.invoke(obj10);
                                verbatimTtsAnnotation.getClass();
                                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                            case 3:
                                Object obj11 = list2.get(1);
                                UrlAnnotation urlAnnotation = (Intrinsics.areEqual(obj11, Boolean.FALSE) || obj11 == null) ? null : (UrlAnnotation) SaversKt.UrlAnnotationSaver.$restore.invoke(obj11);
                                urlAnnotation.getClass();
                                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
                            case 4:
                                Object obj12 = list2.get(1);
                                LinkAnnotation.Url url = (Intrinsics.areEqual(obj12, Boolean.FALSE) || obj12 == null) ? null : (LinkAnnotation.Url) SaversKt.LinkSaver.$restore.invoke(obj12);
                                url.getClass();
                                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str2);
                            case 5:
                                Object obj13 = list2.get(1);
                                LinkAnnotation.Clickable clickable = (Intrinsics.areEqual(obj13, Boolean.FALSE) || obj13 == null) ? null : (LinkAnnotation.Clickable) SaversKt.ClickableSaver.$restore.invoke(obj13);
                                clickable.getClass();
                                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str2);
                            case 6:
                                Object obj14 = list2.get(1);
                                String str3 = obj14 != null ? (String) obj14 : null;
                                str3.getClass();
                                StringAnnotation stringAnnotation = new StringAnnotation();
                                stringAnnotation.value = str3;
                                VarHandle.storeStoreFence();
                                return new AnnotatedString.Range(stringAnnotation, iIntValue, iIntValue2, str2);
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    case 2:
                        List list3 = (List) obj;
                        Object obj15 = list3.get(0);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.SpanStyleSaver;
                        Boolean bool = Boolean.FALSE;
                        SpanStyle spanStyle2 = (Intrinsics.areEqual(obj15, bool) || obj15 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj15);
                        Object obj16 = list3.get(1);
                        SpanStyle spanStyle3 = (Intrinsics.areEqual(obj16, bool) || obj16 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj16);
                        Object obj17 = list3.get(2);
                        SpanStyle spanStyle4 = (Intrinsics.areEqual(obj17, bool) || obj17 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj17);
                        Object obj18 = list3.get(3);
                        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, (Intrinsics.areEqual(obj18, bool) || obj18 == null) ? null : (SpanStyle) anonymousClass1.$restore.invoke(obj18));
                    case 3:
                        List list4 = (List) obj;
                        Object obj19 = list4.get(1);
                        List list5 = (Intrinsics.areEqual(obj19, Boolean.FALSE) || obj19 == null) ? null : (List) SaversKt.AnnotationRangeListSaver.$restore.invoke(obj19);
                        Object obj20 = list4.get(0);
                        String str4 = obj20 != null ? (String) obj20 : null;
                        str4.getClass();
                        return new AnnotatedString(list5, str4);
                    case 4:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 5:
                        List list6 = (List) obj;
                        return new TextGeometricTransform(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
                    case 6:
                        List list7 = (List) obj;
                        Object obj21 = list7.get(0);
                        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$122 = SaversKt.TextUnitSaver;
                        Boolean bool2 = Boolean.FALSE;
                        TextUnit textUnit = ((Intrinsics.areEqual(obj21, bool2) && saversKt$NonNullValueClassSaver$122 == null) || obj21 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$122.$restore.invoke(obj21);
                        textUnit.getClass();
                        long j = textUnit.packedValue;
                        Object obj22 = list7.get(1);
                        TextUnit textUnit2 = ((Intrinsics.areEqual(obj22, bool2) && saversKt$NonNullValueClassSaver$122 == null) || obj22 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$122.$restore.invoke(obj22);
                        textUnit2.getClass();
                        return new TextIndent(j, textUnit2.packedValue);
                    case 7:
                        return new FontWeight(((Integer) obj).intValue());
                    case 8:
                        float fFloatValue = ((Float) obj).floatValue();
                        BaselineShift baselineShift = new BaselineShift();
                        baselineShift.multiplier = fFloatValue;
                        VarHandle.storeStoreFence();
                        return baselineShift;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        List list8 = (List) obj;
                        Object obj23 = list8.get(0);
                        Integer num3 = obj23 != null ? (Integer) obj23 : null;
                        num3.getClass();
                        int iIntValue3 = num3.intValue();
                        Object obj24 = list8.get(1);
                        Integer num4 = obj24 != null ? (Integer) obj24 : null;
                        num4.getClass();
                        return TextRange.m672boximpl(TextRangeKt.TextRange(iIntValue3, num4.intValue()));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        List list9 = (List) obj;
                        Object obj25 = list9.get(0);
                        int i62 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1222 = SaversKt.ColorSaver;
                        Boolean bool3 = Boolean.FALSE;
                        Color color = ((Intrinsics.areEqual(obj25, bool3) && saversKt$NonNullValueClassSaver$1222 == null) || obj25 == null) ? null : (Color) saversKt$NonNullValueClassSaver$1222.$restore.invoke(obj25);
                        color.getClass();
                        long j2 = color.value;
                        Object obj26 = list9.get(1);
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$132 = SaversKt.OffsetSaver;
                        Offset offset = ((Intrinsics.areEqual(obj26, bool3) && saversKt$NonNullValueClassSaver$132 == null) || obj26 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$132.$restore.invoke(obj26);
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj27 = list9.get(2);
                        Float f = obj27 != null ? (Float) obj27 : null;
                        f.getClass();
                        return new Shadow(f.floatValue(), j2, j3);
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return TextUnit.m765boximpl(TextUnit.Unspecified);
                        }
                        List list10 = (List) obj;
                        Object obj28 = list10.get(0);
                        Float f2 = obj28 != null ? (Float) obj28 : null;
                        f2.getClass();
                        float fFloatValue2 = f2.floatValue();
                        Object obj29 = list10.get(1);
                        TextUnitType textUnitType = obj29 != null ? (TextUnitType) obj29 : null;
                        textUnitType.getClass();
                        return TextUnit.m765boximpl(TextUnitKt.pack(fFloatValue2, textUnitType.type));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m379boximpl(9205357640488583168L);
                        }
                        List list11 = (List) obj;
                        Object obj30 = list11.get(0);
                        Float f3 = obj30 != null ? (Float) obj30 : null;
                        f3.getClass();
                        float fFloatValue3 = f3.floatValue();
                        Object obj31 = list11.get(1);
                        Float f4 = obj31 != null ? (Float) obj31 : null;
                        f4.getClass();
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        List list12 = (List) obj;
                        ArrayList arrayList = new ArrayList(list12.size());
                        int size = list12.size();
                        while (i52 < size) {
                            Object obj32 = list12.get(i52);
                            Locale locale = (Intrinsics.areEqual(obj32, Boolean.FALSE) || obj32 == null) ? null : (Locale) SaversKt.LocaleSaver.$restore.invoke(obj32);
                            locale.getClass();
                            arrayList.add(locale);
                            i52++;
                        }
                        return new LocaleList(arrayList);
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        List list13 = (List) obj;
                        ArrayList arrayList2 = new ArrayList(list13.size());
                        int size2 = list13.size();
                        while (i52 < size2) {
                            Object obj33 = list13.get(i52);
                            AnnotatedString.Range range = (Intrinsics.areEqual(obj33, Boolean.FALSE) || obj33 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.$restore.invoke(obj33);
                            range.getClass();
                            arrayList2.add(range);
                            i52++;
                        }
                        return arrayList2;
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        String str5 = (String) obj;
                        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = PlatformLocaleKt.platformLocaleDelegate;
                        java.util.Locale localeForLanguageTag = java.util.Locale.forLanguageTag(str5);
                        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                            Log.e("Locale", "The language tag " + str5 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                        }
                        return new Locale(localeForLanguageTag);
                    case 16:
                        List list14 = (List) obj;
                        Object obj34 = list14.get(0);
                        LineHeightStyle.Alignment alignment = obj34 != null ? (LineHeightStyle.Alignment) obj34 : null;
                        alignment.getClass();
                        float f5 = alignment.topRatio;
                        Object obj35 = list14.get(1);
                        LineHeightStyle.Trim trim = obj35 != null ? (LineHeightStyle.Trim) obj35 : null;
                        trim.getClass();
                        int i72 = trim.value;
                        Object obj36 = list14.get(2);
                        (obj36 != null ? (LineHeightStyle.Mode) obj36 : null).getClass();
                        return new LineHeightStyle(f5, i72);
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        String str6 = obj != null ? (String) obj : null;
                        str6.getClass();
                        VerbatimTtsAnnotation verbatimTtsAnnotation2 = new VerbatimTtsAnnotation();
                        verbatimTtsAnnotation2.verbatim = str6;
                        VarHandle.storeStoreFence();
                        return verbatimTtsAnnotation2;
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        String str7 = obj != null ? (String) obj : null;
                        str7.getClass();
                        UrlAnnotation urlAnnotation2 = new UrlAnnotation();
                        urlAnnotation2.url = str7;
                        VarHandle.storeStoreFence();
                        return urlAnnotation2;
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        List list15 = (List) obj;
                        Object obj37 = list15.get(0);
                        String str8 = obj37 != null ? (String) obj37 : null;
                        str8.getClass();
                        Object obj38 = list15.get(1);
                        return new LinkAnnotation.Clickable(str8, (Intrinsics.areEqual(obj38, Boolean.FALSE) || obj38 == null) ? null : (TextLinkStyles) SaversKt.TextLinkStylesSaver.$restore.invoke(obj38), null);
                    case 20:
                        List list16 = (List) obj;
                        Object obj39 = list16.get(0);
                        TextAlign textAlign = obj39 != null ? (TextAlign) obj39 : null;
                        textAlign.getClass();
                        int i82 = textAlign.value;
                        Object obj40 = list16.get(1);
                        TextDirection textDirection = obj40 != null ? (TextDirection) obj40 : null;
                        textDirection.getClass();
                        int i92 = textDirection.value;
                        Object obj41 = list16.get(2);
                        TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.TextUnitSaver;
                        Boolean bool4 = Boolean.FALSE;
                        TextUnit textUnit3 = ((Intrinsics.areEqual(obj41, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj41 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj41);
                        textUnit3.getClass();
                        long j4 = textUnit3.packedValue;
                        Object obj42 = list16.get(3);
                        TextIndent textIndent = TextIndent.None;
                        TextIndent textIndent2 = (Intrinsics.areEqual(obj42, bool4) || obj42 == null) ? null : (TextIndent) SaversKt.TextIndentSaver.$restore.invoke(obj42);
                        Object obj43 = list16.get(4);
                        PlatformParagraphStyle platformParagraphStyle = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (PlatformParagraphStyle) Savers_androidKt.PlatformParagraphStyleSaver.$restore.invoke(obj43);
                        Object obj44 = list16.get(5);
                        LineHeightStyle lineHeightStyle = LineHeightStyle.Default;
                        LineHeightStyle lineHeightStyle2 = (Intrinsics.areEqual(obj44, bool4) || obj44 == null) ? null : (LineHeightStyle) SaversKt.LineHeightStyleSaver.$restore.invoke(obj44);
                        Object obj45 = list16.get(6);
                        LineBreak lineBreak = (Intrinsics.areEqual(obj45, bool4) || obj45 == null) ? null : (LineBreak) Savers_androidKt.LineBreakSaver.$restore.invoke(obj45);
                        lineBreak.getClass();
                        int i102 = lineBreak.mask;
                        Object obj46 = list16.get(7);
                        Hyphens hyphens = obj46 != null ? (Hyphens) obj46 : null;
                        hyphens.getClass();
                        int i112 = hyphens.value;
                        Object obj47 = list16.get(8);
                        SaverKt.AnonymousClass1 anonymousClass12 = Savers_androidKt.TextMotionSaver;
                        if (Intrinsics.areEqual(obj47, bool4) || obj47 == null) {
                            i32 = i102;
                            i42 = i112;
                            textMotion = null;
                        } else {
                            textMotion = (TextMotion) anonymousClass12.$restore.invoke(obj47);
                            i32 = i102;
                            i42 = i112;
                        }
                        return new ParagraphStyle(i82, i92, j4, textIndent2, platformParagraphStyle, lineHeightStyle2, i32, i42, textMotion);
                    default:
                        List list17 = (List) obj;
                        Object obj48 = list17.get(0);
                        int i122 = Color.$r8$clinit;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.ColorSaver;
                        Boolean bool5 = Boolean.FALSE;
                        Color color2 = ((Intrinsics.areEqual(obj48, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj48 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj48);
                        color2.getClass();
                        long j5 = color2.value;
                        Object obj49 = list17.get(1);
                        TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                        SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                        TextUnit textUnit4 = ((Intrinsics.areEqual(obj49, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj49 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj49);
                        textUnit4.getClass();
                        long j6 = textUnit4.packedValue;
                        Object obj50 = list17.get(2);
                        FontWeight fontWeight = FontWeight.W400;
                        FontWeight fontWeight2 = (Intrinsics.areEqual(obj50, bool5) || obj50 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.$restore.invoke(obj50);
                        Object obj51 = list17.get(3);
                        FontStyle fontStyle = obj51 != null ? (FontStyle) obj51 : null;
                        Object obj52 = list17.get(4);
                        FontSynthesis fontSynthesis = obj52 != null ? (FontSynthesis) obj52 : null;
                        Object obj53 = list17.get(6);
                        String str9 = obj53 != null ? (String) obj53 : null;
                        Object obj54 = list17.get(7);
                        TextUnit textUnit5 = ((Intrinsics.areEqual(obj54, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj54 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj54);
                        textUnit5.getClass();
                        long j7 = textUnit5.packedValue;
                        Object obj55 = list17.get(8);
                        BaselineShift baselineShift2 = (Intrinsics.areEqual(obj55, bool5) || obj55 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.$restore.invoke(obj55);
                        Object obj56 = list17.get(9);
                        TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj56, bool5) || obj56 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.$restore.invoke(obj56);
                        Object obj57 = list17.get(10);
                        LocaleList localeList = LocaleList.Empty;
                        LocaleList localeList2 = (Intrinsics.areEqual(obj57, bool5) || obj57 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.$restore.invoke(obj57);
                        Object obj58 = list17.get(11);
                        Color color3 = ((Intrinsics.areEqual(obj58, bool5) && saversKt$NonNullValueClassSaver$15 == null) || obj58 == null) ? null : (Color) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj58);
                        color3.getClass();
                        long j8 = color3.value;
                        Object obj59 = list17.get(12);
                        TextDecoration textDecoration = (Intrinsics.areEqual(obj59, bool5) || obj59 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.$restore.invoke(obj59);
                        Object obj60 = list17.get(13);
                        Shadow shadow = Shadow.None;
                        return new SpanStyle(j5, j6, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str9, j7, baselineShift2, textGeometricTransform, localeList2, j8, textDecoration, (Intrinsics.areEqual(obj60, bool5) || obj60 == null) ? null : (Shadow) SaversKt.ShadowSaver.$restore.invoke(obj60), 49184);
                }
            }
        });
    }

    public static final Object save(Object obj, Saver saver, SaveableHolder saveableHolder) {
        Object objSave;
        return (obj == null || (objSave = saver.save(saveableHolder, obj)) == null) ? Boolean.FALSE : objSave;
    }
}
