package androidx.compose.foundation.contextmenu;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ContextMenuSpec {
    public static final float DividerHeight;
    public static final float DividerVerticalPadding;
    public static final long FontSize;
    public static final FontWeight FontWeight;
    public static final float HorizontalPadding;
    public static final float IconSize;
    public static final int LabelHorizontalTextAlignment;
    public static final BiasAlignment.Vertical LabelVerticalTextAlignment;
    public static final long LetterSpacing;
    public static final long LineHeight;
    public static final float VerticalPadding;
    public static final float ContainerWidthMin = Dp.m739constructorimpl(112);
    public static final float ContainerWidthMax = Dp.m739constructorimpl(280);
    public static final float ListItemHeight = Dp.m739constructorimpl(48);
    public static final float MenuContainerElevation = Dp.m739constructorimpl(3);
    public static final float CornerRadius = Dp.m739constructorimpl(4);

    static {
        Alignment.Companion.getClass();
        LabelVerticalTextAlignment = Alignment.Companion.CenterVertically;
        LabelHorizontalTextAlignment = 5;
        HorizontalPadding = Dp.m739constructorimpl(12);
        float f = 8;
        VerticalPadding = Dp.m739constructorimpl(f);
        IconSize = Dp.m739constructorimpl(24);
        DividerHeight = Dp.m739constructorimpl(1);
        DividerVerticalPadding = Dp.m739constructorimpl(f);
        FontSize = TextUnitKt.getSp(14);
        FontWeight = FontWeight.Medium;
        LineHeight = TextUnitKt.getSp(20);
        LetterSpacing = TextUnitKt.pack(0.1f, 4294967296L);
    }
}
