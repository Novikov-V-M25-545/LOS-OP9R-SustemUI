package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazySaveableStateHolder implements SaveableStateRegistry, SaveableStateHolder {
    public final MutableScatterSet previouslyComposedKeys;
    public final SaveableStateHolderImpl wrappedHolder;
    public final SaveableStateRegistryImpl wrappedRegistry;

    public LazySaveableStateHolder(SaveableStateRegistry saveableStateRegistry, Map map, SaveableStateHolderImpl saveableStateHolderImpl) {
        LazySaveableStateHolder$$ExternalSyntheticLambda2 lazySaveableStateHolder$$ExternalSyntheticLambda2 = new LazySaveableStateHolder$$ExternalSyntheticLambda2();
        lazySaveableStateHolder$$ExternalSyntheticLambda2.f$0 = saveableStateRegistry;
        VarHandle.storeStoreFence();
        this.wrappedRegistry = SaveableStateRegistryKt.SaveableStateRegistry(map, lazySaveableStateHolder$$ExternalSyntheticLambda2);
        this.wrappedHolder = saveableStateHolderImpl;
        MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
        this.previouslyComposedKeys = new MutableScatterSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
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
    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void SaveableStateProvider(java.lang.Object r5, kotlin.jvm.functions.Function2 r6, androidx.compose.runtime.Composer r7, int r8) {
        /*
            r4 = this;
            r0 = -858296452(0xffffffffccd76f7c, float:-1.1295024E8)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            r0 = r8 & 6
            if (r0 != 0) goto L16
            boolean r0 = r7.changedInstance(r5)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r8
            goto L17
        L16:
            r0 = r8
        L17:
            r1 = r8 & 48
            if (r1 != 0) goto L27
            boolean r1 = r7.changedInstance(r6)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r8 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L37
            boolean r1 = r7.changedInstance(r4)
            if (r1 == 0) goto L34
            r1 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r1 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r1
        L37:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            r3 = 0
            if (r1 == r2) goto L40
            r1 = 1
            goto L41
        L40:
            r1 = r3
        L41:
            r2 = r0 & 1
            boolean r1 = r7.shouldExecute(r1, r2)
            if (r1 == 0) goto L90
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L54
            java.lang.String r1 = "androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider (LazySaveableStateHolder.kt:74)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1)
        L54:
            r0 = r0 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.saveable.SaveableStateHolderImpl r1 = r4.wrappedHolder
            r1.SaveableStateProvider(r5, r6, r7, r0)
            boolean r0 = r7.changedInstance(r4)
            boolean r1 = r7.changedInstance(r5)
            r0 = r0 | r1
            java.lang.Object r1 = r7.rememberedValue()
            if (r0 != 0) goto L72
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L81
        L72:
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$$ExternalSyntheticLambda0 r1 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$$ExternalSyntheticLambda0
            r1.<init>(r3)
            r1.f$0 = r4
            r1.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r1)
        L81:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.EffectsKt.DisposableEffect(r5, r1, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L93
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L93
        L90:
            r7.skipToGroupEnd()
        L93:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto Lac
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$$ExternalSyntheticLambda1 r0 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r4
            r0.f$1 = r5
            r0.f$2 = r6
            r0.f$3 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateScope(r0)
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider(java.lang.Object, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final boolean canBeSaved(Object obj) {
        return this.wrappedRegistry.canBeSaved(obj);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final Object consumeRestored(String str) {
        return this.wrappedRegistry.consumeRestored(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map performSave() {
        /*
            r14 = this;
            androidx.collection.MutableScatterSet r0 = r14.previouslyComposedKeys
            java.lang.Object[] r1 = r0.elements
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L51
            r3 = 0
            r4 = r3
        Ld:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L4c
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L4a
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L46
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.runtime.saveable.SaveableStateHolderImpl r11 = r14.wrappedHolder
            androidx.collection.MutableScatterMap r12 = r11.registries
            java.lang.Object r12 = r12.remove(r10)
            if (r12 != 0) goto L46
            java.util.Map r11 = r11.savedStates
            r11.remove(r10)
        L46:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L4a:
            if (r7 != r8) goto L51
        L4c:
            if (r4 == r2) goto L51
            int r4 = r4 + 1
            goto Ld
        L51:
            androidx.compose.runtime.saveable.SaveableStateRegistryImpl r14 = r14.wrappedRegistry
            java.util.Map r14 = r14.performSave()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.performSave():java.util.Map");
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final SaveableStateRegistryImpl.AnonymousClass3 registerProvider(String str, Function0 function0) {
        return this.wrappedRegistry.registerProvider(str, function0);
    }
}
