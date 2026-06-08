package androidx.compose.foundation.text.contextmenu.internal;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextContextMenuHelperApi28$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ RemoteAction f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PendingIntent actionIntent = this.f$0.getActionIntent();
        try {
            actionIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.e("TextClassification", "error sending pendingIntent: " + actionIntent + " error: " + e);
        }
        return Unit.INSTANCE;
    }
}
