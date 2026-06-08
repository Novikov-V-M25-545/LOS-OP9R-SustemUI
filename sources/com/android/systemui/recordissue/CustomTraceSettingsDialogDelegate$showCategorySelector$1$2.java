package com.android.systemui.recordissue;

import android.content.DialogInterface;
import android.widget.TextView;
import com.android.wm.shell.R;
import java.io.IOException;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceSettingsDialogDelegate$showCategorySelector$1$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ Set $checkedTitleSuffixes;
    public /* synthetic */ Set $newTags;
    public /* synthetic */ TextView $root;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws IOException {
        TextView textView = this.$root;
        textView.setText(textView.getContext().getResources().getString(R.string.categories) + "\n" + CollectionsKt.joinToString$default(this.$checkedTitleSuffixes, null, null, null, null, 63));
        this.this$0.builder.tags = this.$newTags;
    }
}
