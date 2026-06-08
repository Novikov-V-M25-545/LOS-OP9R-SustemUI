package com.android.systemui.accessibility.floatingmenu;

import android.text.Annotation;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnnotationLinkSpan extends ClickableSpan {
    public Optional mClickListener;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LinkInfo {
        public final Optional mAnnotation = Optional.of("link");
        public final Optional mListener;

        public LinkInfo(View.OnClickListener onClickListener) {
            this.mListener = Optional.ofNullable(onClickListener);
        }
    }

    public static CharSequence linkify(CharSequence charSequence, LinkInfo... linkInfoArr) {
        SpannableString spannableString = new SpannableString(charSequence);
        Annotation[] annotationArr = (Annotation[]) spannableString.getSpans(0, spannableString.length(), Annotation.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableString);
        List listAsList = Arrays.asList(annotationArr);
        AnnotationLinkSpan$$ExternalSyntheticLambda0 annotationLinkSpan$$ExternalSyntheticLambda0 = new AnnotationLinkSpan$$ExternalSyntheticLambda0(0);
        annotationLinkSpan$$ExternalSyntheticLambda0.f$0 = linkInfoArr;
        annotationLinkSpan$$ExternalSyntheticLambda0.f$1 = spannableStringBuilder;
        annotationLinkSpan$$ExternalSyntheticLambda0.f$2 = spannableString;
        VarHandle.storeStoreFence();
        listAsList.forEach(annotationLinkSpan$$ExternalSyntheticLambda0);
        return spannableStringBuilder;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Optional optional = this.mClickListener;
        AnnotationLinkSpan$$ExternalSyntheticLambda4 annotationLinkSpan$$ExternalSyntheticLambda4 = new AnnotationLinkSpan$$ExternalSyntheticLambda4();
        annotationLinkSpan$$ExternalSyntheticLambda4.f$0 = view;
        VarHandle.storeStoreFence();
        optional.ifPresent(annotationLinkSpan$$ExternalSyntheticLambda4);
    }
}
