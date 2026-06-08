package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LazyLayoutItemAnimation$animateDisappearance$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ GraphicsLayer $layer;
    final /* synthetic */ FiniteAnimationSpec $spec;
    int label;
    final /* synthetic */ LazyLayoutItemAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutItemAnimation$animateDisappearance$1(LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec finiteAnimationSpec, GraphicsLayer graphicsLayer, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lazyLayoutItemAnimation;
        this.$spec = finiteAnimationSpec;
        this.$layer = graphicsLayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyLayoutItemAnimation$animateDisappearance$1(this.this$0, this.$spec, this.$layer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyLayoutItemAnimation$animateDisappearance$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        LazyLayoutItemAnimation$animateDisappearance$1 lazyLayoutItemAnimation$animateDisappearance$1;
        Float f;
        FiniteAnimationSpec finiteAnimationSpec;
        GraphicsLayer graphicsLayer;
        LazyLayoutItemAnimation lazyLayoutItemAnimation;
        LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0 lazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0;
        Throwable th;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Animatable animatable = this.this$0.visibilityAnimation;
                try {
                    f = new Float(0.0f);
                    finiteAnimationSpec = this.$spec;
                    graphicsLayer = this.$layer;
                    lazyLayoutItemAnimation = this.this$0;
                    lazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0 = new LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0(i2);
                } catch (Throwable th2) {
                    th = th2;
                    lazyLayoutItemAnimation$animateDisappearance$1 = this;
                }
                try {
                    lazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0.f$0 = graphicsLayer;
                    lazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0.f$1 = lazyLayoutItemAnimation;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    lazyLayoutItemAnimation$animateDisappearance$1 = this;
                    try {
                        if (Animatable.animateTo$default(animatable, f, finiteAnimationSpec, null, lazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0, lazyLayoutItemAnimation$animateDisappearance$1, 4) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        LazyLayoutItemAnimation lazyLayoutItemAnimation2 = lazyLayoutItemAnimation$animateDisappearance$1.this$0;
                        int i3 = LazyLayoutItemAnimation.$r8$clinit;
                        lazyLayoutItemAnimation2.setDisappearanceAnimationInProgress(false);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    lazyLayoutItemAnimation$animateDisappearance$1 = this;
                    th = th;
                    LazyLayoutItemAnimation lazyLayoutItemAnimation22 = lazyLayoutItemAnimation$animateDisappearance$1.this$0;
                    int i32 = LazyLayoutItemAnimation.$r8$clinit;
                    lazyLayoutItemAnimation22.setDisappearanceAnimationInProgress(false);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                lazyLayoutItemAnimation$animateDisappearance$1 = this;
                th = th;
                LazyLayoutItemAnimation lazyLayoutItemAnimation222 = lazyLayoutItemAnimation$animateDisappearance$1.this$0;
                int i322 = LazyLayoutItemAnimation.$r8$clinit;
                lazyLayoutItemAnimation222.setDisappearanceAnimationInProgress(false);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
                lazyLayoutItemAnimation$animateDisappearance$1 = this;
            } catch (Throwable th6) {
                th = th6;
                lazyLayoutItemAnimation$animateDisappearance$1 = this;
                LazyLayoutItemAnimation lazyLayoutItemAnimation2222 = lazyLayoutItemAnimation$animateDisappearance$1.this$0;
                int i3222 = LazyLayoutItemAnimation.$r8$clinit;
                lazyLayoutItemAnimation2222.setDisappearanceAnimationInProgress(false);
                throw th;
            }
        }
        try {
        } catch (Throwable th7) {
            th = th7;
        }
        try {
            lazyLayoutItemAnimation$animateDisappearance$1.this$0.isDisappearanceAnimationFinished$delegate.setValue(Boolean.TRUE);
            lazyLayoutItemAnimation$animateDisappearance$1.this$0.setDisappearanceAnimationInProgress(false);
            return Unit.INSTANCE;
        } catch (Throwable th8) {
            th = th8;
            th = th;
            LazyLayoutItemAnimation lazyLayoutItemAnimation22222 = lazyLayoutItemAnimation$animateDisappearance$1.this$0;
            int i32222 = LazyLayoutItemAnimation.$r8$clinit;
            lazyLayoutItemAnimation22222.setDisappearanceAnimationInProgress(false);
            throw th;
        }
    }
}
