package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticLambda2;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.material3.tokens.SearchBarTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.PropertyReference0Impl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SearchBarDefaults {
    public static final SearchBarDefaults INSTANCE = new SearchBarDefaults();
    public static final float InputFieldHeight;
    public static final float ShadowElevation;
    public static final float TonalElevation;

    /* JADX INFO: renamed from: androidx.compose.material3.SearchBarDefaults$InputField$23, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass23 implements Function3 {
        public /* synthetic */ TextFieldColors $colors;
        public /* synthetic */ boolean $enabled;
        public /* synthetic */ boolean $focused;
        public /* synthetic */ MutableInteractionSource $interactionSource;
        public /* synthetic */ Function2 $leadingIcon;
        public /* synthetic */ Function2 $placeholder;
        public /* synthetic */ String $query;

        /* JADX INFO: renamed from: androidx.compose.material3.SearchBarDefaults$InputField$23$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass3 implements Function2 {
            public /* synthetic */ TextFieldColors $colors;
            public /* synthetic */ boolean $enabled;
            public /* synthetic */ boolean $focused;

            /* JADX INFO: renamed from: androidx.compose.material3.SearchBarDefaults$InputField$23$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final /* synthetic */ class AnonymousClass1 extends PropertyReference0Impl {
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public final Object get() {
                    return ((State) this.receiver).getValue();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Composer composer = (Composer) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:1718)");
                    }
                    State stateM11animateColorAsStateeuL9pac = SingleValueAnimationKt.m11animateColorAsStateeuL9pac(this.$colors.m305containerColorXeAY9LY$material3(this.$enabled, false, this.$focused), MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composer), null, composer, 0, 12);
                    Modifier.Companion companion = Modifier.Companion;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(stateM11animateColorAsStateeuL9pac, State.class, "value", "getValue()Ljava/lang/Object;", 0);
                    SearchBarKt$sam$androidx_compose_ui_graphics_ColorProducer$0 searchBarKt$sam$androidx_compose_ui_graphics_ColorProducer$0 = new SearchBarKt$sam$androidx_compose_ui_graphics_ColorProducer$0();
                    searchBarKt$sam$androidx_compose_ui_graphics_ColorProducer$0.function = anonymousClass1;
                    VarHandle.storeStoreFence();
                    SearchBarDefaults searchBarDefaults = SearchBarDefaults.INSTANCE;
                    Shape inputFieldShape = SearchBarDefaults.getInputFieldShape(composer);
                    float f = TextFieldImplKt.TextFieldPadding;
                    TextFieldImplKt$$ExternalSyntheticLambda2 textFieldImplKt$$ExternalSyntheticLambda2 = new TextFieldImplKt$$ExternalSyntheticLambda2(0);
                    textFieldImplKt$$ExternalSyntheticLambda2.f$0 = inputFieldShape;
                    textFieldImplKt$$ExternalSyntheticLambda2.f$1 = searchBarKt$sam$androidx_compose_ui_graphics_ColorProducer$0;
                    VarHandle.storeStoreFence();
                    BoxKt.Box(DrawModifierKt.drawWithCache(companion, textFieldImplKt$$ExternalSyntheticLambda2), composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            ComposableLambda composableLambdaRememberComposableLambda;
            TextFieldColors textFieldColors = this.$colors;
            Function2 function2 = (Function2) obj;
            Composer composer = (Composer) obj2;
            int iIntValue = ((Number) obj3).intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= composer.changedInstance(function2) ? 4 : 2;
            }
            if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.kt:1698)");
                }
                TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
                int i = iIntValue;
                String str = this.$query;
                boolean z = this.$enabled;
                MutableInteractionSource mutableInteractionSource = this.$interactionSource;
                Function2 function22 = this.$placeholder;
                Function2 function23 = this.$leadingIcon;
                if (function23 == null) {
                    composer.startReplaceGroup(1691265870);
                    composer.endReplaceGroup();
                    composableLambdaRememberComposableLambda = null;
                } else {
                    composer.startReplaceGroup(1691265871);
                    SearchBarDefaults$InputField$23$1$1 searchBarDefaults$InputField$23$1$1 = new SearchBarDefaults$InputField$23$1$1();
                    searchBarDefaults$InputField$23$1$1.$leading = function23;
                    VarHandle.storeStoreFence();
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1718822048, true, searchBarDefaults$InputField$23$1$1, composer, 54);
                    composer.endReplaceGroup();
                }
                composer.startReplaceGroup(1691490155);
                composer.endReplaceGroup();
                SearchBarDefaults searchBarDefaults = SearchBarDefaults.INSTANCE;
                Shape inputFieldShape = SearchBarDefaults.getInputFieldShape(composer);
                float f = TextFieldImplKt.TextFieldPadding;
                ComposableLambda composableLambda = composableLambdaRememberComposableLambda;
                PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(f, f, f, f);
                boolean z2 = this.$enabled;
                boolean z3 = this.$focused;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.$colors = textFieldColors;
                anonymousClass3.$enabled = z2;
                anonymousClass3.$focused = z3;
                VarHandle.storeStoreFence();
                textFieldDefaults.DecorationBox(str, function2, z, mutableInteractionSource, function22, composableLambda, null, inputFieldShape, textFieldColors, paddingValuesImpl, ComposableLambdaKt.rememberComposableLambda(-1197464330, true, anonymousClass3, composer, 54), composer, ((i << 3) & 112) | 27648);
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
        float f = ElevationTokens.Level0;
        float f2 = ElevationTokens.Level0;
        TonalElevation = f2;
        ShadowElevation = f2;
        ColorSchemeKeyTokens colorSchemeKeyTokens = SearchBarTokens.ContainerColor;
        InputFieldHeight = SearchBarTokens.ContainerHeight;
    }

    public static Shape getInputFieldShape(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.SearchBarDefaults.<get-inputFieldShape> (SearchBar.kt:1044)");
        }
        Shape value = ShapesKt.getValue(SearchBarTokens.ContainerShape, composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void InputField(java.lang.String r40, kotlin.jvm.functions.Function1 r41, kotlin.jvm.functions.Function1 r42, kotlin.jvm.functions.Function1 r43, androidx.compose.ui.Modifier r44, boolean r45, kotlin.jvm.functions.Function2 r46, kotlin.jvm.functions.Function2 r47, androidx.compose.material3.TextFieldColors r48, androidx.compose.runtime.Composer r49, int r50) {
        /*
            Method dump skipped, instruction units count: 756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarDefaults.InputField(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material3.TextFieldColors, androidx.compose.runtime.Composer, int):void");
    }
}
