package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1 implements Function2 {
    public /* synthetic */ LazyLayoutItemContentFactory this$0;
    public /* synthetic */ LazyLayoutItemContentFactory.CachedItemContent this$1;

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            r4 = r8
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r9 = r7.this$0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent r7 = r7.this$1
            r0 = r8 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L15
            r0 = r2
            goto L16
        L15:
            r0 = 0
        L16:
            r8 = r8 & r2
            boolean r8 = r4.shouldExecute(r0, r8)
            if (r8 == 0) goto L9a
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L28
            java.lang.String r8 = "androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.<anonymous> (LazyLayoutItemContentFactory.kt:85)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r8)
        L28:
            androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$2$$ExternalSyntheticLambda0 r8 = r9.itemProvider
            java.lang.Object r8 = r8.invoke()
            r0 = r8
            androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider) r0
            int r8 = r7.index
            java.lang.Object r6 = r7.key
            int r1 = r0.getItemCount()
            r2 = -1
            if (r8 >= r1) goto L46
            java.lang.Object r1 = r0.getKey(r8)
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L4e
        L46:
            int r8 = r0.getIndex(r6)
            if (r8 == r2) goto L4e
            r7.index = r8
        L4e:
            if (r8 == r2) goto L63
            r1 = -1664741271(0xffffffff9cc61069, float:-1.3106783E-21)
            r4.startReplaceGroup(r1)
            androidx.compose.runtime.saveable.SaveableStateHolder r1 = r9.saveableStateHolder
            java.lang.Object r3 = r7.key
            r5 = 0
            r2 = r8
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt.m165SkippableItemJVlU9Rs(r0, r1, r2, r3, r4, r5)
            r4.endReplaceGroup()
            goto L6c
        L63:
            r8 = -1664505826(0xffffffff9cc9a81e, float:-1.3344522E-21)
            r4.startReplaceGroup(r8)
            r4.endReplaceGroup()
        L6c:
            boolean r8 = r4.changedInstance(r7)
            java.lang.Object r9 = r4.rememberedValue()
            if (r8 != 0) goto L7e
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L8b
        L7e:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$$ExternalSyntheticLambda0 r9 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$$ExternalSyntheticLambda0
            r9.<init>()
            r9.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r9)
        L8b:
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r9, r4)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L9d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L9d
        L9a:
            r4.skipToGroupEnd()
        L9d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
