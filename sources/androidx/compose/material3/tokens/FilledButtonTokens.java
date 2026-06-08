package androidx.compose.material3.tokens;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FilledButtonTokens {
    public static final ColorSchemeKeyTokens ContainerColor;
    public static final float ContainerElevation;
    public static final ColorSchemeKeyTokens DisabledContainerColor;
    public static final float DisabledContainerElevation;
    public static final float DisabledContainerOpacity;
    public static final ColorSchemeKeyTokens DisabledLabelTextColor;
    public static final float DisabledLabelTextOpacity;
    public static final float FocusedContainerElevation;
    public static final float HoveredContainerElevation;
    public static final ColorSchemeKeyTokens LabelTextColor;
    public static final float PressedContainerElevation;
    public static final ColorSchemeKeyTokens SelectedContainerColor;
    public static final ColorSchemeKeyTokens SelectedPressedLabelTextColor;
    public static final ColorSchemeKeyTokens UnselectedContainerColor;
    public static final ColorSchemeKeyTokens UnselectedPressedLabelTextColor;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Primary;
        ContainerColor = colorSchemeKeyTokens;
        float f = ElevationTokens.Level0;
        ContainerElevation = f;
        DisabledContainerColor = ColorSchemeKeyTokens.OnSurface;
        DisabledContainerElevation = f;
        DisabledContainerOpacity = 0.1f;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurfaceVariant;
        DisabledLabelTextColor = colorSchemeKeyTokens2;
        DisabledLabelTextOpacity = 0.38f;
        FocusedContainerElevation = f;
        ColorSchemeKeyTokens colorSchemeKeyTokens3 = ColorSchemeKeyTokens.OnPrimary;
        HoveredContainerElevation = ElevationTokens.Level1;
        LabelTextColor = colorSchemeKeyTokens3;
        PressedContainerElevation = f;
        SelectedContainerColor = colorSchemeKeyTokens;
        SelectedPressedLabelTextColor = colorSchemeKeyTokens3;
        UnselectedContainerColor = ColorSchemeKeyTokens.SurfaceContainer;
        UnselectedPressedLabelTextColor = colorSchemeKeyTokens2;
    }
}
