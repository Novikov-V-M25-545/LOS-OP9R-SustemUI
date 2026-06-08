package com.android.systemui.recordissue;

import android.content.DialogInterface;
import java.util.Set;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceSettingsDialogDelegate$showCategorySelector$1$1 implements DialogInterface.OnMultiChoiceClickListener {
    public /* synthetic */ Set $checkedTitleSuffixes;
    public /* synthetic */ Set $newTags;
    public /* synthetic */ String[] $titles;

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        String strSubstringBefore$default = StringsKt.substringBefore$default(this.$titles[i], ": ");
        String strSubstringAfter$default = StringsKt.substringAfter$default(this.$titles[i], ": ");
        if (z) {
            this.$newTags.add(strSubstringBefore$default);
            this.$checkedTitleSuffixes.add(strSubstringAfter$default);
        } else {
            this.$newTags.remove(strSubstringBefore$default);
            this.$checkedTitleSuffixes.remove(strSubstringAfter$default);
        }
    }
}
