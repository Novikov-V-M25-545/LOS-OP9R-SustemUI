package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.tokens.ButtonGroupSmallTokens;
import androidx.compose.material3.tokens.ConnectedButtonGroupSmallTokens;
import androidx.compose.material3.tokens.ShapeTokens;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ButtonGroupDefaults {
    public static final float ConnectedSpaceBetween;
    public static final Arrangement.SpacedAligned HorizontalArrangement = null;
    public static final RoundedCornerShape connectedButtonCheckedShape;

    static {
        Arrangement arrangement = Arrangement.INSTANCE;
        float f = ButtonGroupSmallTokens.BetweenSpace;
        arrangement.getClass();
        Arrangement.m96spacedBy0680j_4(f);
        ConnectedSpaceBetween = ConnectedButtonGroupSmallTokens.BetweenSpace;
        connectedButtonCheckedShape = ShapeTokens.CornerFull;
    }
}
