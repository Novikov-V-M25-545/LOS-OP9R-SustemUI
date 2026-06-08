package androidx.compose.material3;

import androidx.compose.material3.tokens.CircularProgressIndicatorTokens;
import androidx.compose.material3.tokens.LinearProgressIndicatorTokens;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ProgressIndicatorDefaults {
    public static final float CircularIndicatorTrackGapSize;
    public static final float CircularStrokeWidth = CircularProgressIndicatorTokens.TrackThickness;
    public static final int CircularIndeterminateStrokeCap = 1;

    static {
        int i = LinearProgressIndicatorTokens.$r8$clinit;
        CircularIndicatorTrackGapSize = CircularProgressIndicatorTokens.TrackActiveSpace;
    }
}
