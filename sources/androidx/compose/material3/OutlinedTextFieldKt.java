package androidx.compose.material3;

import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation$Companion;
import androidx.compose.ui.text.input.VisualTransformation$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.Dp;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class OutlinedTextFieldKt {
    public static final float OutlinedTextFieldInnerPadding = Dp.m739constructorimpl(4);

    /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Function2 {
        public /* synthetic */ TextFieldColors $colors;
        public /* synthetic */ boolean $enabled;
        public /* synthetic */ MutableInteractionSource $interactionSource;
        public /* synthetic */ boolean $isError;
        public /* synthetic */ KeyboardActions $keyboardActions;
        public /* synthetic */ KeyboardOptions $keyboardOptions;
        public /* synthetic */ int $maxLines;
        public /* synthetic */ TextStyle $mergedTextStyle;
        public /* synthetic */ int $minLines;
        public /* synthetic */ Modifier $modifier;
        public /* synthetic */ Function1 $onValueChange;
        public /* synthetic */ Function2 $placeholder;
        public /* synthetic */ Function2 $prefix;
        public /* synthetic */ Shape $shape;
        public /* synthetic */ boolean $singleLine;
        public /* synthetic */ Function2 $trailingIcon;
        public /* synthetic */ VisualTransformation$Companion$$ExternalSyntheticLambda0 $visualTransformation;

        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements Function3 {
            public /* synthetic */ TextFieldColors $colors;
            public /* synthetic */ boolean $enabled;
            public /* synthetic */ MutableInteractionSource $interactionSource;
            public /* synthetic */ boolean $isError;
            public /* synthetic */ Function2 $placeholder;
            public /* synthetic */ Function2 $prefix;
            public /* synthetic */ Shape $shape;
            public /* synthetic */ boolean $singleLine;
            public /* synthetic */ Function2 $trailingIcon;
            public /* synthetic */ VisualTransformation$Companion$$ExternalSyntheticLambda0 $visualTransformation;

            /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$3$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements Function2 {
                public /* synthetic */ TextFieldColors $colors;
                public /* synthetic */ boolean $enabled;
                public /* synthetic */ MutableInteractionSource $interactionSource;
                public /* synthetic */ boolean $isError;
                public /* synthetic */ Shape $shape;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer = (Composer) obj;
                    int iIntValue = ((Number) obj2).intValue();
                    if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart("androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous>.<anonymous> (OutlinedTextField.kt:456)");
                        }
                        OutlinedTextFieldDefaults.INSTANCE.m278Container4EFweAY(this.$enabled, this.$isError, this.$interactionSource, null, this.$colors, this.$shape, 0.0f, 0.0f, composer, 100663296, 200);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
                Function2 function2 = (Function2) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changedInstance(function2) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:439)");
                    }
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                    int i = iIntValue;
                    boolean z = this.$enabled;
                    boolean z2 = this.$singleLine;
                    VisualTransformation$Companion$$ExternalSyntheticLambda0 visualTransformation$Companion$$ExternalSyntheticLambda0 = this.$visualTransformation;
                    MutableInteractionSource mutableInteractionSource = this.$interactionSource;
                    boolean z3 = this.$isError;
                    Function2 function22 = this.$placeholder;
                    Function2 function23 = this.$trailingIcon;
                    Function2 function24 = this.$prefix;
                    TextFieldColors textFieldColors = this.$colors;
                    Shape shape = this.$shape;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$enabled = z;
                    anonymousClass1.$isError = z3;
                    anonymousClass1.$interactionSource = mutableInteractionSource;
                    anonymousClass1.$colors = textFieldColors;
                    anonymousClass1.$shape = shape;
                    VarHandle.storeStoreFence();
                    outlinedTextFieldDefaults.DecorationBox(function2, z, z2, visualTransformation$Companion$$ExternalSyntheticLambda0, mutableInteractionSource, z3, function22, function23, function24, textFieldColors, null, ComposableLambdaKt.rememberComposableLambda(-656940872, true, anonymousClass1, composer, 54), composer, (i << 3) & 112);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            TextFieldColors textFieldColors = this.$colors;
            boolean z = this.$isError;
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.OutlinedTextField.<anonymous> (OutlinedTextField.kt:405)");
                }
                Modifier modifier = this.$modifier;
                composer.startReplaceGroup(-903106918);
                composer.endReplaceGroup();
                Modifier modifierThen = modifier.then(Modifier.Companion);
                String strM318getString2EP1pXo = Strings_androidKt.m318getString2EP1pXo(composer, R.string.default_error_message);
                float f = TextFieldImplKt.TextFieldPadding;
                if (z) {
                    TextFieldImplKt$$ExternalSyntheticLambda1 textFieldImplKt$$ExternalSyntheticLambda1 = new TextFieldImplKt$$ExternalSyntheticLambda1(0);
                    textFieldImplKt$$ExternalSyntheticLambda1.f$0 = strM318getString2EP1pXo;
                    VarHandle.storeStoreFence();
                    modifierThen = SemanticsModifierKt.semantics(modifierThen, false, textFieldImplKt$$ExternalSyntheticLambda1);
                }
                Modifier modifierM129defaultMinSizeVpY3zN4 = SizeKt.m129defaultMinSizeVpY3zN4(modifierThen, OutlinedTextFieldDefaults.MinWidth, OutlinedTextFieldDefaults.MinHeight);
                SolidColor solidColor = new SolidColor(z ? textFieldColors.errorCursorColor : textFieldColors.cursorColor);
                Function1 function1 = this.$onValueChange;
                boolean z2 = this.$enabled;
                TextStyle textStyle = this.$mergedTextStyle;
                KeyboardOptions keyboardOptions = this.$keyboardOptions;
                KeyboardActions keyboardActions = this.$keyboardActions;
                boolean z3 = this.$singleLine;
                int i = this.$maxLines;
                int i2 = this.$minLines;
                VisualTransformation$Companion$$ExternalSyntheticLambda0 visualTransformation$Companion$$ExternalSyntheticLambda0 = this.$visualTransformation;
                MutableInteractionSource mutableInteractionSource = this.$interactionSource;
                Function2 function2 = this.$placeholder;
                Function2 function22 = this.$trailingIcon;
                Function2 function23 = this.$prefix;
                Shape shape = this.$shape;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$enabled = z2;
                anonymousClass2.$singleLine = z3;
                anonymousClass2.$visualTransformation = visualTransformation$Companion$$ExternalSyntheticLambda0;
                anonymousClass2.$interactionSource = mutableInteractionSource;
                anonymousClass2.$isError = z;
                anonymousClass2.$placeholder = function2;
                anonymousClass2.$trailingIcon = function22;
                anonymousClass2.$prefix = function23;
                anonymousClass2.$colors = textFieldColors;
                anonymousClass2.$shape = shape;
                VarHandle.storeStoreFence();
                BasicTextFieldKt.BasicTextField("", function1, modifierM129defaultMinSizeVpY3zN4, z2, textStyle, keyboardOptions, keyboardActions, z3, i, i2, visualTransformation$Companion$$ExternalSyntheticLambda0, null, mutableInteractionSource, solidColor, ComposableLambdaKt.rememberComposableLambda(-1189274459, true, anonymousClass2, composer, 54), composer, 0, LineageHardwareManager.FEATURE_AUTO_CONTRAST);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    public static final void OutlinedTextField(Function1 function1, Modifier modifier, boolean z, TextStyle textStyle, Function2 function2, Function2 function22, Function2 function23, boolean z2, VisualTransformation$Companion$$ExternalSyntheticLambda0 visualTransformation$Companion$$ExternalSyntheticLambda0, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3, int i, int i2, Shape shape, TextFieldColors textFieldColors, Composer composer, int i3, int i4) {
        int i5;
        int i6;
        boolean z4;
        TextStyle textStyle2;
        VisualTransformation$Companion$$ExternalSyntheticLambda0 visualTransformation$Companion$$ExternalSyntheticLambda02;
        KeyboardOptions keyboardOptions2;
        KeyboardActions keyboardActions2;
        int i7;
        Composer composer2;
        int i8;
        int i9;
        KeyboardActions keyboardActions3;
        int i10;
        KeyboardOptions keyboardOptions3;
        TextStyle textStyle3;
        boolean z5;
        Function2 function24 = function22;
        Function2 function25 = function23;
        Shape shape2 = shape;
        Composer composerStartRestartGroup = composer.startRestartGroup(1901501544);
        if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed("") ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        int i11 = i5 | 27648;
        if ((i3 & 196608) == 0) {
            i11 = 93184 | i5;
        }
        int i12 = 1572864 | i11;
        if ((i3 & 12582912) == 0) {
            i12 |= composerStartRestartGroup.changedInstance(function2) ? 8388608 : 4194304;
        }
        int i13 = i12 | 100663296;
        if ((i3 & 805306368) == 0) {
            i13 |= composerStartRestartGroup.changedInstance(function24) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = (composerStartRestartGroup.changedInstance(function25) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i14 = i6 | 432;
        if ((i4 & 3072) == 0) {
            i14 |= composerStartRestartGroup.changed(z2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i15 = i14 | 1794048;
        if ((i4 & 12582912) == 0) {
            i15 |= composerStartRestartGroup.changed(z3) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i15 |= 33554432;
        }
        if (composerStartRestartGroup.shouldExecute(((i13 & 306783379) == 306783378 && ((i15 | 805306368) & 306783379) == 306783378 && (((6 | (composerStartRestartGroup.changed(shape2) ? ' ' : (char) 16)) | (composerStartRestartGroup.changed(textFieldColors) ? (char) 256 : (char) 128)) & 147) == 146) ? false : true, i13 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i3 & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                TextStyle textStyle4 = (TextStyle) composerStartRestartGroup.consume(TextKt.LocalTextStyle);
                KeyboardOptions keyboardOptions4 = KeyboardOptions.Default;
                i9 = 1;
                keyboardActions3 = KeyboardActions.Default;
                i10 = z3 ? 1 : Integer.MAX_VALUE;
                visualTransformation$Companion$$ExternalSyntheticLambda02 = VisualTransformation$Companion.None;
                keyboardOptions3 = keyboardOptions4;
                textStyle3 = textStyle4;
                z5 = true;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z5 = z;
                textStyle3 = textStyle;
                visualTransformation$Companion$$ExternalSyntheticLambda02 = visualTransformation$Companion$$ExternalSyntheticLambda0;
                keyboardOptions3 = keyboardOptions;
                keyboardActions3 = keyboardActions;
                i10 = i;
                i9 = i2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.OutlinedTextField (OutlinedTextField.kt:393)");
            }
            composerStartRestartGroup.startReplaceGroup(1310051731);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1981927842);
            long jM685getColor0d7_KjU = textStyle3.m685getColor0d7_KjU();
            if (jM685getColor0d7_KjU == 16) {
                jM685getColor0d7_KjU = textFieldColors.m307textColorXeAY9LY$material3(z5, z2, ((Boolean) FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource, composerStartRestartGroup, 0).getValue()).booleanValue());
            }
            long j = jM685getColor0d7_KjU;
            composerStartRestartGroup.endReplaceGroup();
            TextStyle textStyleMerge = textStyle3.merge(new TextStyle(j, 0L, null, null, 0L, 0, 0, 0L, 16777214));
            TextStyle textStyle5 = textStyle3;
            ProvidedValue providedValueProvides = TextSelectionColorsKt.LocalTextSelectionColors.provides(textFieldColors.textSelectionColors);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.$modifier = modifier;
            anonymousClass3.$isError = z2;
            anonymousClass3.$colors = textFieldColors;
            anonymousClass3.$onValueChange = function1;
            anonymousClass3.$enabled = z5;
            anonymousClass3.$mergedTextStyle = textStyleMerge;
            anonymousClass3.$keyboardOptions = keyboardOptions3;
            anonymousClass3.$keyboardActions = keyboardActions3;
            anonymousClass3.$singleLine = z3;
            anonymousClass3.$maxLines = i10;
            anonymousClass3.$minLines = i9;
            anonymousClass3.$visualTransformation = visualTransformation$Companion$$ExternalSyntheticLambda02;
            anonymousClass3.$interactionSource = mutableInteractionSource;
            anonymousClass3.$placeholder = function2;
            function24 = function22;
            anonymousClass3.$trailingIcon = function24;
            function25 = function23;
            anonymousClass3.$prefix = function25;
            int i16 = i9;
            shape2 = shape;
            anonymousClass3.$shape = shape2;
            VarHandle.storeStoreFence();
            int i17 = i10;
            KeyboardActions keyboardActions4 = keyboardActions3;
            boolean z6 = z5;
            KeyboardOptions keyboardOptions5 = keyboardOptions3;
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1874034984, true, anonymousClass3, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            textStyle2 = textStyle5;
            keyboardOptions2 = keyboardOptions5;
            i7 = i17;
            keyboardActions2 = keyboardActions4;
            z4 = z6;
            composer2 = composerStartRestartGroup;
            i8 = i16;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            z4 = z;
            textStyle2 = textStyle;
            visualTransformation$Companion$$ExternalSyntheticLambda02 = visualTransformation$Companion$$ExternalSyntheticLambda0;
            keyboardOptions2 = keyboardOptions;
            keyboardActions2 = keyboardActions;
            i7 = i;
            composer2 = composerStartRestartGroup;
            i8 = i2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            OutlinedTextFieldKt$$ExternalSyntheticLambda3 outlinedTextFieldKt$$ExternalSyntheticLambda3 = new OutlinedTextFieldKt$$ExternalSyntheticLambda3();
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$1 = function1;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$2 = modifier;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$3 = z4;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$5 = textStyle2;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$7 = function2;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$9 = function24;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$10 = function25;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$13 = z2;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$14 = visualTransformation$Companion$$ExternalSyntheticLambda02;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$15 = keyboardOptions2;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$16 = keyboardActions2;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$17 = z3;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$18 = i7;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$19 = i8;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$21 = shape2;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$22 = textFieldColors;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$23 = i3;
            outlinedTextFieldKt$$ExternalSyntheticLambda3.f$24 = i4;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(outlinedTextFieldKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0607  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void OutlinedTextFieldLayout(androidx.compose.ui.Modifier r36, kotlin.jvm.functions.Function2 r37, kotlin.jvm.functions.Function3 r38, kotlin.jvm.functions.Function2 r39, kotlin.jvm.functions.Function2 r40, kotlin.jvm.functions.Function2 r41, kotlin.jvm.functions.Function2 r42, kotlin.jvm.functions.Function2 r43, boolean r44, androidx.compose.material3.TextFieldLabelPosition$Attached r45, androidx.compose.material3.internal.TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 r46, kotlin.jvm.functions.Function1 r47, kotlin.jvm.functions.Function2 r48, kotlin.jvm.functions.Function2 r49, androidx.compose.foundation.layout.PaddingValues r50, androidx.compose.runtime.Composer r51, int r52, int r53) {
        /*
            Method dump skipped, instruction units count: 1966
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextFieldLayout(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.material3.TextFieldLabelPosition$Attached, androidx.compose.material3.internal.TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int, int):void");
    }
}
