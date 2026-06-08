package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasicTextContextMenuProviderKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function2 {
        public /* synthetic */ Function2 $content;
        public /* synthetic */ MutableState $layoutCoordinates$delegate;
        public /* synthetic */ Modifier $modifier;
        public /* synthetic */ BasicTextContextMenuProvider $provider;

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
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            MutableState mutableState = this.$layoutCoordinates$delegate;
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu.<anonymous> (BasicTextContextMenuProvider.kt:87)");
                }
                Modifier modifier = this.$modifier;
                Object objRememberedValue = composer.rememberedValue();
                Composer.Companion companion = Composer.Companion;
                Object obj3 = objRememberedValue;
                if (objRememberedValue == companion.getEmpty()) {
                    BasicTextContextMenuProviderKt$$ExternalSyntheticLambda0 basicTextContextMenuProviderKt$$ExternalSyntheticLambda0 = new BasicTextContextMenuProviderKt$$ExternalSyntheticLambda0(1);
                    basicTextContextMenuProviderKt$$ExternalSyntheticLambda0.f$0 = mutableState;
                    VarHandle.storeStoreFence();
                    composer.updateRememberedValue(basicTextContextMenuProviderKt$$ExternalSyntheticLambda0);
                    obj3 = basicTextContextMenuProviderKt$$ExternalSyntheticLambda0;
                }
                Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier, (Function1) obj3);
                Function2 function2 = this.$content;
                BasicTextContextMenuProvider basicTextContextMenuProvider = this.$provider;
                Alignment.Companion.getClass();
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierOnGloballyPositioned);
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
                Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                }
                function2.invoke(composer, FlowLayoutKt$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, modifierMaterializeModifier, 0));
                Object objRememberedValue2 = composer.rememberedValue();
                Object obj4 = objRememberedValue2;
                if (objRememberedValue2 == companion.getEmpty()) {
                    BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2$$ExternalSyntheticLambda1 basicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2$$ExternalSyntheticLambda1 = new BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2$$ExternalSyntheticLambda1();
                    basicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2$$ExternalSyntheticLambda1.f$0 = mutableState;
                    VarHandle.storeStoreFence();
                    composer.updateRememberedValue(basicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2$$ExternalSyntheticLambda1);
                    obj4 = basicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2$$ExternalSyntheticLambda1;
                }
                basicTextContextMenuProvider.ContextMenu((Function0) obj4, composer, 6);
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

    public static final void ProvideBasicTextContextMenu(Modifier modifier, ProvidableCompositionLocal providableCompositionLocal, Function5 function5, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-714464401);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(providableCompositionLocal) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function5) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:80)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ParcelableSnapshotMutableState(null, NeverEqualPolicy.INSTANCE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            BasicTextContextMenuProvider basicTextContextMenuProvider = basicTextContextMenuProvider(function5, composerStartRestartGroup, (i2 >> 6) & 14);
            ProvidedValue providedValueProvides = providableCompositionLocal.provides(basicTextContextMenuProvider);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$modifier = modifier;
            anonymousClass2.$layoutCoordinates$delegate = (MutableState) objRememberedValue;
            anonymousClass2.$content = function2;
            anonymousClass2.$provider = basicTextContextMenuProvider;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(274270255, true, anonymousClass2, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BasicTextContextMenuProviderKt$$ExternalSyntheticLambda1 basicTextContextMenuProviderKt$$ExternalSyntheticLambda1 = new BasicTextContextMenuProviderKt$$ExternalSyntheticLambda1();
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda1.f$0 = modifier;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda1.f$1 = providableCompositionLocal;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda1.f$2 = function5;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda1.f$3 = function2;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda1.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(basicTextContextMenuProviderKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider basicTextContextMenuProvider(kotlin.jvm.functions.Function5 r3, androidx.compose.runtime.Composer r4, int r5) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "androidx.compose.foundation.text.contextmenu.provider.basicTextContextMenuProvider (BasicTextContextMenuProvider.kt:106)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        Lb:
            r0 = r5 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 4
            if (r0 <= r2) goto L19
            boolean r0 = r4.changed(r3)
            if (r0 != 0) goto L1d
        L19:
            r5 = r5 & 6
            if (r5 != r2) goto L1f
        L1d:
            r5 = 1
            goto L20
        L1f:
            r5 = r1
        L20:
            java.lang.Object r0 = r4.rememberedValue()
            if (r5 != 0) goto L2e
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r0 != r5) goto L49
        L2e:
            androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider r0 = new androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider
            r0.<init>()
            r0.contextMenuBlock = r3
            androidx.compose.foundation.MutatorMutex r3 = new androidx.compose.foundation.MutatorMutex
            r3.<init>()
            r0.mutatorMutex = r3
            r3 = 0
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3)
            r0.session$delegate = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r0)
        L49:
            androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider r0 = (androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider) r0
            boolean r3 = r4.changed(r0)
            java.lang.Object r5 = r4.rememberedValue()
            if (r3 != 0) goto L5d
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto L6a
        L5d:
            androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt$$ExternalSyntheticLambda0 r5 = new androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt$$ExternalSyntheticLambda0
            r5.<init>(r1)
            r5.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r5)
        L6a:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r5, r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L78:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt.basicTextContextMenuProvider(kotlin.jvm.functions.Function5, androidx.compose.runtime.Composer, int):androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider");
    }
}
