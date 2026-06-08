package androidx.compose.foundation.text.contextmenu;

import android.content.Context;
import android.content.pm.ResolveInfo;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.ui.text.TextRange;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ProcessText_androidKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ ResolveInfo f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ CharSequence f$3;
    public /* synthetic */ long f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        ResolveInfo resolveInfo = this.f$1;
        boolean z = this.f$2;
        CharSequence charSequence = this.f$3;
        long j = this.f$4;
        ProcessTextApi23Impl.onClickProcessTextItem.invoke(context, resolveInfo, Boolean.valueOf(z), charSequence, TextRange.m672boximpl(j));
        ((TextContextMenuSession) obj).close();
        return Unit.INSTANCE;
    }
}
