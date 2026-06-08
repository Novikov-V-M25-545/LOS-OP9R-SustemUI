package com.android.systemui.statusbar.notification.collection.render;

import android.content.Intent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SectionHeaderNodeControllerImpl$onHeaderClickListener$1 implements View.OnClickListener {
    public /* synthetic */ SectionHeaderNodeControllerImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.this$0.activityStarter.startActivity(new Intent(this.this$0.clickIntentAction), true, true, 536870912);
    }
}
