package androidx.compose.material3;

import android.content.Context;
import androidx.compose.ui.graphics.ColorKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ColorResourceHelper {
    /* JADX INFO: renamed from: getColor-WaAFU9c, reason: not valid java name */
    public static long m254getColorWaAFU9c(int i, Context context) {
        return ColorKt.Color(context.getResources().getColor(i, context.getTheme()));
    }
}
