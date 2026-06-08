package com.android.wm.shell.windowdecor;

import android.content.Context;
import com.android.wm.shell.R;
import com.android.wm.shell.windowdecor.caption.OccludingElement;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CaptionWindowDecoration$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ Context f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        Context context = this.f$0;
        return List.of(new OccludingElement(context.getResources().getDimensionPixelSize(R.dimen.caption_left_buttons_width), OccludingElement.Alignment.START), new OccludingElement(context.getResources().getDimensionPixelSize(R.dimen.caption_right_buttons_width), OccludingElement.Alignment.END));
    }
}
