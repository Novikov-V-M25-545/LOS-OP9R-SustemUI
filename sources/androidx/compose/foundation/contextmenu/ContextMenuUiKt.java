package androidx.compose.foundation.contextmenu;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.SecureFlagPolicy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ContextMenuUiKt {
    public static final ContextMenuColors DefaultContextMenuColors;

    /* JADX INFO: renamed from: androidx.compose.foundation.contextmenu.ContextMenuUiKt$ContextMenuColumnBuilder$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function3 {
        public /* synthetic */ ContextMenuColors $colors;
        public /* synthetic */ Function1 $contextMenuBuilderBlock;

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Composer composer = (Composer) obj2;
            int iIntValue = ((Number) obj3).intValue();
            if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder.<anonymous> (ContextMenuUi.kt:134)");
                }
                Object objRememberedValue = composer.rememberedValue();
                Object obj4 = objRememberedValue;
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    ComposableLambda composableLambda = ComposableSingletons$ContextMenuUiKt.f2lambda$1571120048;
                    ContextMenuScope contextMenuScope = new ContextMenuScope();
                    contextMenuScope.itemUi = composableLambda;
                    contextMenuScope.composables = new SnapshotStateList();
                    VarHandle.storeStoreFence();
                    composer.updateRememberedValue(contextMenuScope);
                    obj4 = contextMenuScope;
                }
                ContextMenuScope contextMenuScope2 = (ContextMenuScope) obj4;
                Function1 function1 = this.$contextMenuBuilderBlock;
                ContextMenuColors contextMenuColors = this.$colors;
                contextMenuScope2.composables.clear();
                function1.invoke(contextMenuScope2);
                contextMenuScope2.Content$foundation(contextMenuColors, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    static {
        SecureFlagPolicy secureFlagPolicy = SecureFlagPolicy.Inherit;
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidPopup_androidKt.LocalPopupTestTag;
        SecureFlagPolicy secureFlagPolicy2 = SecureFlagPolicy.Inherit;
        SecureFlagPolicy secureFlagPolicy3 = SecureFlagPolicy.Inherit;
        long j = Color.White;
        long j2 = Color.Black;
        long jColor = ColorKt.Color(Color.m441getRedimpl(j2), Color.m440getGreenimpl(j2), Color.m438getBlueimpl(j2), 0.38f, Color.m439getColorSpaceimpl(j2));
        long jColor2 = ColorKt.Color(Color.m441getRedimpl(j2), Color.m440getGreenimpl(j2), Color.m438getBlueimpl(j2), 0.38f, Color.m439getColorSpaceimpl(j2));
        ContextMenuColors contextMenuColors = new ContextMenuColors();
        contextMenuColors.backgroundColor = j;
        contextMenuColors.textColor = j2;
        contextMenuColors.iconColor = j2;
        contextMenuColors.disabledTextColor = jColor;
        contextMenuColors.disabledIconColor = jColor2;
        VarHandle.storeStoreFence();
        DefaultContextMenuColors = contextMenuColors;
    }

    public static final void ContextMenuColumn(ContextMenuColors contextMenuColors, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-527864079);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contextMenuColors) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        int i3 = i2;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.kt:153)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.m126paddingVpY3zN4$default(IntrinsicKt.width(BackgroundKt.m32backgroundbw27NRU(ShadowKt.m352shadows4CzXII$default(modifier, ContextMenuSpec.MenuContainerElevation, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(ContextMenuSpec.CornerRadius), 0L, 0L, 28), contextMenuColors.backgroundColor, RectangleShapeKt.RectangleShape), IntrinsicSize.Max), 0.0f, ContextMenuSpec.VerticalPadding, 1, null), ScrollKt.rememberScrollState(composerStartRestartGroup), false, 14);
            int i5 = (i3 << 3) & 7168;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScroll$default);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            function3.invoke(ColumnScopeInstance.INSTANCE, composerStartRestartGroup, Integer.valueOf(((i5 >> 6) & 112) | 6));
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContextMenuUiKt$$ExternalSyntheticLambda0 contextMenuUiKt$$ExternalSyntheticLambda0 = new ContextMenuUiKt$$ExternalSyntheticLambda0(i4);
            contextMenuUiKt$$ExternalSyntheticLambda0.f$1 = contextMenuColors;
            contextMenuUiKt$$ExternalSyntheticLambda0.f$0 = modifier;
            contextMenuUiKt$$ExternalSyntheticLambda0.f$2 = function3;
            contextMenuUiKt$$ExternalSyntheticLambda0.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contextMenuUiKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void ContextMenuColumnBuilder(Modifier modifier, ContextMenuColors contextMenuColors, Function1 function1, Composer composer, int i, int i2) {
        int i3;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (composerStartRestartGroup.changed(contextMenuColors) ? 32 : 16);
        }
        int i7 = i4 | (composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        int i8 = 0;
        if (composerStartRestartGroup.shouldExecute((i7 & 147) != 146, i7 & 1)) {
            if (i5 != 0) {
                modifier = Modifier.Companion;
            }
            if (i6 != 0) {
                contextMenuColors = DefaultContextMenuColors;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder (ContextMenuUi.kt:132)");
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$contextMenuBuilderBlock = function1;
            anonymousClass1.$colors = contextMenuColors;
            VarHandle.storeStoreFence();
            ContextMenuColumn(contextMenuColors, modifier, ComposableLambdaKt.rememberComposableLambda(-250345048, true, anonymousClass1, composerStartRestartGroup, 54), composerStartRestartGroup, ((i7 << 3) & 112) | ((i7 >> 3) & 14) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContextMenuUiKt$$ExternalSyntheticLambda0 contextMenuUiKt$$ExternalSyntheticLambda0 = new ContextMenuUiKt$$ExternalSyntheticLambda0(i8);
            contextMenuUiKt$$ExternalSyntheticLambda0.f$0 = modifier;
            contextMenuUiKt$$ExternalSyntheticLambda0.f$1 = contextMenuColors;
            contextMenuUiKt$$ExternalSyntheticLambda0.f$2 = function1;
            contextMenuUiKt$$ExternalSyntheticLambda0.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contextMenuUiKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ContextMenuItem(java.lang.String r31, boolean r32, androidx.compose.foundation.contextmenu.ContextMenuColors r33, androidx.compose.ui.Modifier r34, kotlin.jvm.functions.Function3 r35, kotlin.jvm.functions.Function0 r36, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.contextmenu.ContextMenuUiKt.ContextMenuItem(java.lang.String, boolean, androidx.compose.foundation.contextmenu.ContextMenuColors, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }
}
