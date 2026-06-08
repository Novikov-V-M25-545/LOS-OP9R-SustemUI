package androidx.compose.material3;

import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.text.TextStyle;
import com.android.app.viewcapture.data.ViewNode;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TypographyKt {
    public static final StaticProvidableCompositionLocal LocalTypography = new StaticProvidableCompositionLocal(new TypographyKt$$ExternalSyntheticLambda0());

    public static final TextStyle getValue(TypographyKeyTokens typographyKeyTokens, Composer composer) {
        TextStyle textStyle;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.<get-value> (Typography.kt:556)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
        }
        Typography typography = (Typography) composer.consume(LocalTypography);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        switch (typographyKeyTokens.ordinal()) {
            case 0:
                textStyle = typography.bodyLarge;
                break;
            case 1:
                textStyle = typography.bodyMedium;
                break;
            case 2:
                textStyle = typography.bodySmall;
                break;
            case 3:
                textStyle = typography.displayLarge;
                break;
            case 4:
                textStyle = typography.displayMedium;
                break;
            case 5:
                textStyle = typography.displaySmall;
                break;
            case 6:
                textStyle = typography.headlineLarge;
                break;
            case 7:
                textStyle = typography.headlineMedium;
                break;
            case 8:
                textStyle = typography.headlineSmall;
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                textStyle = typography.labelLarge;
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                textStyle = typography.labelMedium;
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                textStyle = typography.labelSmall;
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                textStyle = typography.titleLarge;
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                textStyle = typography.titleMedium;
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                textStyle = typography.titleSmall;
                break;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                textStyle = typography.bodyLargeEmphasized;
                break;
            case 16:
                textStyle = typography.bodyMediumEmphasized;
                break;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                textStyle = typography.bodySmallEmphasized;
                break;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                textStyle = typography.displayLargeEmphasized;
                break;
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                textStyle = typography.displayMediumEmphasized;
                break;
            case 20:
                textStyle = typography.displaySmallEmphasized;
                break;
            case 21:
                textStyle = typography.headlineLargeEmphasized;
                break;
            case 22:
                textStyle = typography.headlineMediumEmphasized;
                break;
            case 23:
                textStyle = typography.headlineSmallEmphasized;
                break;
            case 24:
                textStyle = typography.labelLargeEmphasized;
                break;
            case 25:
                textStyle = typography.labelMediumEmphasized;
                break;
            case 26:
                textStyle = typography.labelSmallEmphasized;
                break;
            case 27:
                textStyle = typography.titleLargeEmphasized;
                break;
            case 28:
                textStyle = typography.titleMediumEmphasized;
                break;
            case 29:
                textStyle = typography.titleSmallEmphasized;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textStyle;
    }
}
