package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MultiParagraphIntrinsics implements ParagraphIntrinsics {
    public final AnnotatedString annotatedString;
    public final List infoList;
    public final Lazy maxIntrinsicWidth$delegate;
    public final Lazy minIntrinsicWidth$delegate;
    public final List placeholders;

    public MultiParagraphIntrinsics(AnnotatedString annotatedString, TextStyle textStyle, List list, Density density, FontFamilyResolverImpl fontFamilyResolverImpl) {
        int i;
        ArrayList arrayList;
        TextStyle textStyle2;
        AnnotatedString annotatedString2 = annotatedString;
        TextStyle textStyle3 = textStyle;
        this.annotatedString = annotatedString2;
        this.placeholders = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        int i2 = 0;
        MultiParagraphIntrinsics$$ExternalSyntheticLambda0 multiParagraphIntrinsics$$ExternalSyntheticLambda0 = new MultiParagraphIntrinsics$$ExternalSyntheticLambda0(i2);
        multiParagraphIntrinsics$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.minIntrinsicWidth$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, multiParagraphIntrinsics$$ExternalSyntheticLambda0);
        MultiParagraphIntrinsics$$ExternalSyntheticLambda0 multiParagraphIntrinsics$$ExternalSyntheticLambda02 = new MultiParagraphIntrinsics$$ExternalSyntheticLambda0(1);
        multiParagraphIntrinsics$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.maxIntrinsicWidth$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, multiParagraphIntrinsics$$ExternalSyntheticLambda02);
        ParagraphStyle paragraphStyle = textStyle3.paragraphStyle;
        AnnotatedString annotatedString3 = AnnotatedStringKt.EmptyAnnotatedString;
        List list2 = annotatedString2.paragraphStylesOrNull;
        List listSortedWith = (list2 == null || (listSortedWith = CollectionsKt.sortedWith(list2, new AnnotatedStringKt$normalizedParagraphStyles$$inlined$sortedBy$1())) == null) ? EmptyList.INSTANCE : listSortedWith;
        ArrayList arrayList2 = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        int size = listSortedWith.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            AnnotatedString.Range range = (AnnotatedString.Range) listSortedWith.get(i3);
            AnnotatedString.Range rangeCopy$default = AnnotatedString.Range.copy$default(range, paragraphStyle.merge((ParagraphStyle) range.item), i2, i2, 14);
            Object obj = rangeCopy$default.item;
            int i5 = rangeCopy$default.end;
            int i6 = rangeCopy$default.start;
            while (i4 < i6 && !arrayDeque.isEmpty()) {
                AnnotatedString.Range range2 = (AnnotatedString.Range) arrayDeque.last();
                int i7 = range2.end;
                Object obj2 = range2.item;
                if (i6 < i7) {
                    arrayList2.add(new AnnotatedString.Range(i4, i6, obj2));
                    i4 = i6;
                } else {
                    List list3 = listSortedWith;
                    arrayList2.add(new AnnotatedString.Range(i4, i7, obj2));
                    i4 = range2.end;
                    while (!arrayDeque.isEmpty() && i4 == ((AnnotatedString.Range) arrayDeque.last()).end) {
                        arrayDeque.removeLast();
                    }
                    listSortedWith = list3;
                }
            }
            List list4 = listSortedWith;
            if (i4 < i6) {
                arrayList2.add(new AnnotatedString.Range(i4, i6, paragraphStyle));
                i4 = i6;
            }
            AnnotatedString.Range range3 = (AnnotatedString.Range) arrayDeque.lastOrNull();
            if (range3 != null) {
                int i8 = range3.end;
                Object obj3 = range3.item;
                int i9 = range3.start;
                if (i9 == i6 && i8 == i5) {
                    arrayDeque.removeLast();
                    arrayDeque.addLast(new AnnotatedString.Range(i6, i5, ((ParagraphStyle) obj3).merge((ParagraphStyle) obj)));
                } else if (i9 == i8) {
                    arrayList2.add(new AnnotatedString.Range(i9, i8, obj3));
                    arrayDeque.removeLast();
                    arrayDeque.addLast(new AnnotatedString.Range(i6, i5, obj));
                } else {
                    if (i8 < i5) {
                        throw new IllegalArgumentException();
                    }
                    arrayDeque.addLast(new AnnotatedString.Range(i6, i5, ((ParagraphStyle) obj3).merge((ParagraphStyle) obj)));
                }
            } else {
                arrayDeque.addLast(new AnnotatedString.Range(i6, i5, obj));
            }
            i3++;
            listSortedWith = list4;
            i2 = 0;
        }
        while (i4 <= annotatedString2.text.length() && !arrayDeque.isEmpty()) {
            AnnotatedString.Range range4 = (AnnotatedString.Range) arrayDeque.last();
            Object obj4 = range4.item;
            int i10 = range4.end;
            arrayList2.add(new AnnotatedString.Range(i4, i10, obj4));
            while (!arrayDeque.isEmpty() && i10 == ((AnnotatedString.Range) arrayDeque.last()).end) {
                arrayDeque.removeLast();
            }
            i4 = i10;
        }
        if (i4 < annotatedString2.text.length()) {
            arrayList2.add(new AnnotatedString.Range(i4, annotatedString2.text.length(), paragraphStyle));
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new AnnotatedString.Range(0, 0, paragraphStyle));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i11 = i;
        while (i11 < size2) {
            AnnotatedString.Range range5 = (AnnotatedString.Range) arrayList2.get(i11);
            int i12 = range5.start;
            int i13 = range5.end;
            String strSubstring = i12 != i13 ? annotatedString2.text.substring(i12, i13) : "";
            List localAnnotations = AnnotatedStringKt.getLocalAnnotations(annotatedString2, i12, i13, new AnnotatedStringKt$$ExternalSyntheticLambda0());
            AnnotatedString annotatedString4 = new AnnotatedString(strSubstring, localAnnotations == null ? EmptyList.INSTANCE : localAnnotations);
            ParagraphStyle paragraphStyle2 = (ParagraphStyle) range5.item;
            if (paragraphStyle2.textDirection == 0) {
                arrayList = arrayList2;
                paragraphStyle2 = new ParagraphStyle(paragraphStyle2.textAlign, paragraphStyle.textDirection, paragraphStyle2.lineHeight, paragraphStyle2.textIndent, paragraphStyle2.platformStyle, paragraphStyle2.lineHeightStyle, paragraphStyle2.lineBreak, paragraphStyle2.hyphens, paragraphStyle2.textMotion);
            } else {
                arrayList = arrayList2;
            }
            TextStyle textStyle4 = new TextStyle(textStyle3.spanStyle, paragraphStyle.merge(paragraphStyle2));
            List list5 = annotatedString4.annotations;
            List list6 = list5 == null ? EmptyList.INSTANCE : list5;
            List list7 = this.placeholders;
            ArrayList arrayList4 = new ArrayList(list7.size());
            int size3 = list7.size();
            int i14 = 0;
            while (i14 < size3) {
                AnnotatedString.Range range6 = (AnnotatedString.Range) list7.get(i14);
                int i15 = range6.start;
                ParagraphStyle paragraphStyle3 = paragraphStyle;
                int i16 = range6.end;
                if (AnnotatedStringKt.intersect(i12, i13, i15, i16)) {
                    if (i12 > i15 || i16 > i13) {
                        InlineClassHelperKt.throwIllegalArgumentException("placeholder can not overlap with paragraph.");
                    }
                    textStyle2 = textStyle4;
                    arrayList4.add(new AnnotatedString.Range(i15 - i12, i16 - i12, range6.item));
                } else {
                    textStyle2 = textStyle4;
                }
                i14++;
                textStyle4 = textStyle2;
                paragraphStyle = paragraphStyle3;
            }
            AndroidParagraphIntrinsics androidParagraphIntrinsics = new AndroidParagraphIntrinsics(strSubstring, textStyle4, list6, arrayList4, fontFamilyResolverImpl, density);
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = new ParagraphIntrinsicInfo();
            paragraphIntrinsicInfo.intrinsics = androidParagraphIntrinsics;
            paragraphIntrinsicInfo.startIndex = i12;
            paragraphIntrinsicInfo.endIndex = i13;
            VarHandle.storeStoreFence();
            arrayList3.add(paragraphIntrinsicInfo);
            i11++;
            annotatedString2 = annotatedString;
            textStyle3 = textStyle;
            arrayList2 = arrayList;
        }
        this.infoList = arrayList3;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final boolean getHasStaleResolvedFonts() {
        ArrayList arrayList = (ArrayList) this.infoList;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ParagraphIntrinsicInfo) arrayList.get(i)).intrinsics.getHasStaleResolvedFonts()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float getMaxIntrinsicWidth() {
        return ((Number) this.maxIntrinsicWidth$delegate.getValue()).floatValue();
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float getMinIntrinsicWidth() {
        return ((Number) this.minIntrinsicWidth$delegate.getValue()).floatValue();
    }
}
