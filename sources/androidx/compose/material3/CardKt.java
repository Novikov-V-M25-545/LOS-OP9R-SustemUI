package androidx.compose.material3;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.tokens.FilledCardTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CardKt {

    /* JADX INFO: renamed from: androidx.compose.material3.CardKt$Card$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function2 {
        public /* synthetic */ Function3 $content;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.Card.<anonymous> (Card.kt:95)");
                }
                Function3 function3 = this.$content;
                Modifier.Companion companion = Modifier.Companion;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
                ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                Function0 constructor = companion2.getConstructor();
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM326constructorimpl = Updater.m326constructorimpl(composer);
                Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(currentCompositeKeyHash, composerM326constructorimpl, currentCompositeKeyHash, function2M);
                }
                Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                function3.invoke(ColumnScopeInstance.INSTANCE, composer, 6);
                composer.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    public static final void Card(Modifier modifier, Shape shape, CardColors cardColors, CardElevation cardElevation, Function3 function3, Composer composer, int i, int i2) {
        int i3;
        Shape value;
        CardColors defaultCardColors$material3;
        Shape shape2;
        CardColors cardColors2;
        CardElevation cardElevation2;
        int i4;
        Shape shape3;
        CardElevation cardElevation3;
        Modifier modifier2 = modifier;
        Composer composerStartRestartGroup = composer.startRestartGroup(1359693790);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                value = shape;
                int i5 = composerStartRestartGroup.changed(value) ? 32 : 16;
                i3 |= i5;
            } else {
                value = shape;
            }
            i3 |= i5;
        } else {
            value = shape;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                defaultCardColors$material3 = cardColors;
                int i6 = composerStartRestartGroup.changed(defaultCardColors$material3) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
                i3 |= i6;
            } else {
                defaultCardColors$material3 = cardColors;
            }
            i3 |= i6;
        } else {
            defaultCardColors$material3 = cardColors;
        }
        if ((i & 3072) == 0) {
            i3 |= LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i7 = i3 | 24576;
        if ((196608 & i) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i7) != 74898, i7 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.CardDefaults.<get-shape> (Card.kt:370)");
                    }
                    value = ShapesKt.getValue(FilledCardTokens.ContainerShape, composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i7 &= -113;
                }
                if ((i2 & 4) != 0) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.CardDefaults.cardColors (Card.kt:472)");
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                    }
                    ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    defaultCardColors$material3 = CardDefaults.getDefaultCardColors$material3(colorScheme);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i7 &= -897;
                }
                float f = FilledCardTokens.ContainerElevation;
                float f2 = FilledCardTokens.PressedContainerElevation;
                float f3 = FilledCardTokens.FocusContainerElevation;
                float f4 = FilledCardTokens.HoverContainerElevation;
                float f5 = FilledCardTokens.DraggedContainerElevation;
                float f6 = FilledCardTokens.DisabledContainerElevation;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.CardDefaults.cardElevation (Card.kt:400)");
                }
                CardElevation cardElevation4 = new CardElevation();
                cardElevation4.defaultElevation = f;
                cardElevation4.pressedElevation = f2;
                cardElevation4.focusedElevation = f3;
                cardElevation4.hoveredElevation = f4;
                cardElevation4.disabledElevation = f6;
                VarHandle.storeStoreFence();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                cardColors2 = defaultCardColors$material3;
                i4 = i7 & (-7169);
                shape3 = value;
                cardElevation3 = cardElevation4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i7 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i7 &= -897;
                }
                cardColors2 = defaultCardColors$material3;
                i4 = i7 & (-7169);
                shape3 = value;
                cardElevation3 = cardElevation;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.Card (Card.kt:86)");
            }
            long j = cardColors2.containerColor;
            long j2 = cardColors2.contentColor;
            float f7 = cardElevation3.defaultElevation;
            composerStartRestartGroup.startReplaceGroup(-1763481333);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.CardElevation.shadowElevation (Card.kt:655)");
            }
            composerStartRestartGroup.startReplaceGroup(167751211);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf$default(Dp.m738boximpl(f7));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            float f8 = ((Dp) mutableState.getValue()).value;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$content = function3;
            VarHandle.storeStoreFence();
            Shape shape4 = shape3;
            CardElevation cardElevation5 = cardElevation3;
            modifier2 = modifier;
            shape2 = shape4;
            SurfaceKt.m300SurfaceT9BRK9s(modifier2, shape2, j, j2, 0.0f, f8, ComposableLambdaKt.rememberComposableLambda(-97109725, true, anonymousClass1, composerStartRestartGroup, 54), composerStartRestartGroup, (i4 & 14) | 12582912 | (i4 & 112) | ((i4 << 6) & 3670016), 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            cardElevation2 = cardElevation5;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            shape2 = value;
            cardColors2 = defaultCardColors$material3;
            cardElevation2 = cardElevation;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CardKt$$ExternalSyntheticLambda0 cardKt$$ExternalSyntheticLambda0 = new CardKt$$ExternalSyntheticLambda0();
            cardKt$$ExternalSyntheticLambda0.f$0 = modifier2;
            cardKt$$ExternalSyntheticLambda0.f$1 = shape2;
            cardKt$$ExternalSyntheticLambda0.f$2 = cardColors2;
            cardKt$$ExternalSyntheticLambda0.f$3 = cardElevation2;
            cardKt$$ExternalSyntheticLambda0.f$5 = function3;
            cardKt$$ExternalSyntheticLambda0.f$6 = i;
            cardKt$$ExternalSyntheticLambda0.f$7 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(cardKt$$ExternalSyntheticLambda0);
        }
    }
}
