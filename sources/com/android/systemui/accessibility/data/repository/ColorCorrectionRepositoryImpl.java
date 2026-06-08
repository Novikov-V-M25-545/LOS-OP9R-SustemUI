package com.android.systemui.accessibility.data.repository;

import android.os.UserHandle;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ColorCorrectionRepositoryImpl {
    public final CoroutineContext bgCoroutineContext;
    public final CoroutineScope scope;
    public final SecureSettings secureSettings;
    public final Map userMap = new LinkedHashMap();

    /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$setIsEnabled$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isEnabled;
        final /* synthetic */ UserHandle $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$isEnabled = z;
            this.$userHandle = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ColorCorrectionRepositoryImpl.this.new AnonymousClass2(this.$isEnabled, this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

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
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SecureSettings secureSettings = ColorCorrectionRepositoryImpl.this.secureSettings;
            boolean z = this.$isEnabled;
            return Boolean.valueOf(secureSettings.putIntForUser(z ? 1 : 0, "accessibility_display_daltonizer_enabled", this.$userHandle.getIdentifier()));
        }
    }

    public ColorCorrectionRepositoryImpl(CoroutineContext coroutineContext, CoroutineScope coroutineScope, SecureSettings secureSettings) {
        this.bgCoroutineContext = coroutineContext;
        this.scope = coroutineScope;
        this.secureSettings = secureSettings;
    }

    public final Flow isEnabled(UserHandle userHandle) {
        Map map = this.userMap;
        Integer numValueOf = Integer.valueOf(userHandle.getIdentifier());
        Object objShareIn = map.get(numValueOf);
        if (objShareIn == null) {
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(this.secureSettings, userHandle.getIdentifier(), "accessibility_display_daltonizer_enabled"), new ColorCorrectionRepositoryImpl$isEnabled$1$1(2, null));
            ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1 colorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1 = new ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1();
            colorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
            colorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1.this$0 = this;
            colorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1.$userHandle$inlined = userHandle;
            VarHandle.storeStoreFence();
            objShareIn = FlowKt.shareIn(FlowKt.flowOn(FlowKt.distinctUntilChanged(colorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1), this.bgCoroutineContext), this.scope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 1);
            map.put(numValueOf, objShareIn);
        }
        return (Flow) objShareIn;
    }

    public final Object setIsEnabled(boolean z, UserHandle userHandle, Continuation continuation) {
        return BuildersKt.withContext(this.bgCoroutineContext, new AnonymousClass2(z, userHandle, null), continuation);
    }
}
