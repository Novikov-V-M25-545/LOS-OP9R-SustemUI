package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.TypefaceResult;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidParagraphIntrinsics$$ExternalSyntheticLambda0 implements Function4 {
    public /* synthetic */ AndroidParagraphIntrinsics f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        AndroidParagraphIntrinsics androidParagraphIntrinsics = this.f$0;
        TypefaceResult typefaceResultM689resolveDPcqOEQ = androidParagraphIntrinsics.fontFamilyResolver.m689resolveDPcqOEQ((FontFamily) obj, (FontWeight) obj2, ((FontStyle) obj3).value, ((FontSynthesis) obj4).value);
        if (typefaceResultM689resolveDPcqOEQ instanceof TypefaceResult.Immutable) {
            return (Typeface) ((TypefaceResult.Immutable) typefaceResultM689resolveDPcqOEQ).value;
        }
        TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList = androidParagraphIntrinsics.resolvedTypefaces;
        TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList2 = new TypefaceDirtyTrackerLinkedList();
        typefaceDirtyTrackerLinkedList2.resolveResult = typefaceResultM689resolveDPcqOEQ;
        typefaceDirtyTrackerLinkedList2.next = typefaceDirtyTrackerLinkedList;
        Object value = typefaceResultM689resolveDPcqOEQ.getValue();
        typefaceDirtyTrackerLinkedList2.initial = value;
        VarHandle.storeStoreFence();
        androidParagraphIntrinsics.resolvedTypefaces = typefaceDirtyTrackerLinkedList2;
        return (Typeface) value;
    }
}
