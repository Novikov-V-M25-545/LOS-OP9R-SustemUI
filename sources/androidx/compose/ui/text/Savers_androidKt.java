package androidx.compose.ui.text;

import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.TextMotion;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Savers_androidKt {
    public static final SaverKt.AnonymousClass1 LineBreakSaver;
    public static final SaverKt.AnonymousClass1 PlatformParagraphStyleSaver;
    public static final SaverKt.AnonymousClass1 TextMotionSaver;

    static {
        final int i = 0;
        final int i2 = 0;
        PlatformParagraphStyleSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        Boolean boolValueOf = Boolean.valueOf(((PlatformParagraphStyle) obj2).includeFontPadding);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.AnnotatedStringSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(boolValueOf, EmojiSupportMatch.m658boximpl());
                    case 1:
                        return Integer.valueOf(((LineBreak) obj2).mask);
                    default:
                        TextMotion textMotion = (TextMotion) obj2;
                        int i3 = textMotion.linearity;
                        TextMotion.Linearity linearity = new TextMotion.Linearity();
                        linearity.value = i3;
                        VarHandle.storeStoreFence();
                        SaverKt.AnonymousClass1 anonymousClass12 = SaversKt.AnnotatedStringSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(linearity, Boolean.valueOf(textMotion.subpixelTextPositioning));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        Object obj3 = list.get(1);
                        (obj3 != null ? (EmojiSupportMatch) obj3 : null).getClass();
                        return new PlatformParagraphStyle(zBooleanValue);
                    case 1:
                        int iIntValue = ((Integer) obj).intValue();
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = iIntValue;
                        VarHandle.storeStoreFence();
                        return lineBreak;
                    default:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        TextMotion.Linearity linearity = obj4 != null ? (TextMotion.Linearity) obj4 : null;
                        linearity.getClass();
                        int i3 = linearity.value;
                        Object obj5 = list2.get(1);
                        Boolean bool2 = obj5 != null ? (Boolean) obj5 : null;
                        bool2.getClass();
                        return new TextMotion(i3, bool2.booleanValue());
                }
            }
        });
        final int i3 = 1;
        final int i4 = 1;
        LineBreakSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        Boolean boolValueOf = Boolean.valueOf(((PlatformParagraphStyle) obj2).includeFontPadding);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.AnnotatedStringSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(boolValueOf, EmojiSupportMatch.m658boximpl());
                    case 1:
                        return Integer.valueOf(((LineBreak) obj2).mask);
                    default:
                        TextMotion textMotion = (TextMotion) obj2;
                        int i32 = textMotion.linearity;
                        TextMotion.Linearity linearity = new TextMotion.Linearity();
                        linearity.value = i32;
                        VarHandle.storeStoreFence();
                        SaverKt.AnonymousClass1 anonymousClass12 = SaversKt.AnnotatedStringSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(linearity, Boolean.valueOf(textMotion.subpixelTextPositioning));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i4) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        Object obj3 = list.get(1);
                        (obj3 != null ? (EmojiSupportMatch) obj3 : null).getClass();
                        return new PlatformParagraphStyle(zBooleanValue);
                    case 1:
                        int iIntValue = ((Integer) obj).intValue();
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = iIntValue;
                        VarHandle.storeStoreFence();
                        return lineBreak;
                    default:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        TextMotion.Linearity linearity = obj4 != null ? (TextMotion.Linearity) obj4 : null;
                        linearity.getClass();
                        int i32 = linearity.value;
                        Object obj5 = list2.get(1);
                        Boolean bool2 = obj5 != null ? (Boolean) obj5 : null;
                        bool2.getClass();
                        return new TextMotion(i32, bool2.booleanValue());
                }
            }
        });
        final int i5 = 2;
        final int i6 = 2;
        TextMotionSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i5) {
                    case 0:
                        Boolean boolValueOf = Boolean.valueOf(((PlatformParagraphStyle) obj2).includeFontPadding);
                        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.AnnotatedStringSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(boolValueOf, EmojiSupportMatch.m658boximpl());
                    case 1:
                        return Integer.valueOf(((LineBreak) obj2).mask);
                    default:
                        TextMotion textMotion = (TextMotion) obj2;
                        int i32 = textMotion.linearity;
                        TextMotion.Linearity linearity = new TextMotion.Linearity();
                        linearity.value = i32;
                        VarHandle.storeStoreFence();
                        SaverKt.AnonymousClass1 anonymousClass12 = SaversKt.AnnotatedStringSaver;
                        return CollectionsKt__CollectionsKt.arrayListOf(linearity, Boolean.valueOf(textMotion.subpixelTextPositioning));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i6) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        Object obj3 = list.get(1);
                        (obj3 != null ? (EmojiSupportMatch) obj3 : null).getClass();
                        return new PlatformParagraphStyle(zBooleanValue);
                    case 1:
                        int iIntValue = ((Integer) obj).intValue();
                        LineBreak lineBreak = new LineBreak();
                        lineBreak.mask = iIntValue;
                        VarHandle.storeStoreFence();
                        return lineBreak;
                    default:
                        List list2 = (List) obj;
                        Object obj4 = list2.get(0);
                        TextMotion.Linearity linearity = obj4 != null ? (TextMotion.Linearity) obj4 : null;
                        linearity.getClass();
                        int i32 = linearity.value;
                        Object obj5 = list2.get(1);
                        Boolean bool2 = obj5 != null ? (Boolean) obj5 : null;
                        bool2.getClass();
                        return new TextMotion(i32, bool2.booleanValue());
                }
            }
        });
    }
}
