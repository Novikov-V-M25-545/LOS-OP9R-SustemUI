package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidSelectionHandles_androidKt$SelectionHandle$1 implements Function2 {
    public /* synthetic */ boolean $isLeft;
    public /* synthetic */ long $minTouchTargetSize;
    public /* synthetic */ OffsetProvider $offsetProvider;
    public /* synthetic */ Modifier $semanticsModifier;
    public /* synthetic */ ViewConfiguration $viewConfiguration;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function2 {
        public /* synthetic */ boolean $isLeft;
        public /* synthetic */ long $minTouchTargetSize;
        public /* synthetic */ OffsetProvider $offsetProvider;
        public /* synthetic */ Modifier $semanticsModifier;

        /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
        @Override // kotlin.jvm.functions.Function2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 294
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:85)");
            }
            ProvidedValue providedValueProvides = CompositionLocalsKt.LocalViewConfiguration.provides(this.$viewConfiguration);
            long j = this.$minTouchTargetSize;
            boolean z = this.$isLeft;
            Modifier modifier = this.$semanticsModifier;
            OffsetProvider offsetProvider = this.$offsetProvider;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$minTouchTargetSize = j;
            anonymousClass1.$isLeft = z;
            anonymousClass1.$semanticsModifier = modifier;
            anonymousClass1.$offsetProvider = offsetProvider;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1260045569, true, anonymousClass1, composer, 54), composer, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
