package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.android.style.TypefaceSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.TypefaceResult;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.platform.TypefaceDirtyTrackerLinkedList;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SpannableExtensions_androidKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ Spannable f$0;
    public /* synthetic */ AndroidParagraphIntrinsics$$ExternalSyntheticLambda0 f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        Spannable spannable = this.f$0;
        AndroidParagraphIntrinsics$$ExternalSyntheticLambda0 androidParagraphIntrinsics$$ExternalSyntheticLambda0 = this.f$1;
        SpanStyle spanStyle = (SpanStyle) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        FontFamily fontFamily = spanStyle.fontFamily;
        FontWeight fontWeight = spanStyle.fontWeight;
        if (fontWeight == null) {
            fontWeight = FontWeight.Normal;
        }
        FontStyle fontStyle = spanStyle.fontStyle;
        FontStyle fontStyleM690boximpl = FontStyle.m690boximpl(fontStyle != null ? fontStyle.value : 0);
        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
        int i = fontSynthesis != null ? fontSynthesis.value : 65535;
        AndroidParagraphIntrinsics androidParagraphIntrinsics = androidParagraphIntrinsics$$ExternalSyntheticLambda0.f$0;
        TypefaceResult typefaceResultM689resolveDPcqOEQ = androidParagraphIntrinsics.fontFamilyResolver.m689resolveDPcqOEQ(fontFamily, fontWeight, fontStyleM690boximpl.value, i);
        if (typefaceResultM689resolveDPcqOEQ instanceof TypefaceResult.Immutable) {
            typeface = (Typeface) ((TypefaceResult.Immutable) typefaceResultM689resolveDPcqOEQ).value;
        } else {
            TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList = androidParagraphIntrinsics.resolvedTypefaces;
            TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList2 = new TypefaceDirtyTrackerLinkedList();
            typefaceDirtyTrackerLinkedList2.resolveResult = typefaceResultM689resolveDPcqOEQ;
            typefaceDirtyTrackerLinkedList2.next = typefaceDirtyTrackerLinkedList;
            Object value = typefaceResultM689resolveDPcqOEQ.getValue();
            typefaceDirtyTrackerLinkedList2.initial = value;
            VarHandle.storeStoreFence();
            androidParagraphIntrinsics.resolvedTypefaces = typefaceDirtyTrackerLinkedList2;
            typeface = (Typeface) value;
        }
        TypefaceSpan typefaceSpan = new TypefaceSpan();
        typefaceSpan.typeface = typeface;
        VarHandle.storeStoreFence();
        spannable.setSpan(typefaceSpan, iIntValue, iIntValue2, 33);
        return Unit.INSTANCE;
    }
}
