package com.android.wm.shell.desktopmode.education;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.ColorFilter;
import androidx.compose.material3.ColorScheme;
import androidx.compose.ui.graphics.Color;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.android.wm.shell.R;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LottieAnimationUtilsKt {

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.education.LottieAnimationUtilsKt$getLottieDrawable$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $lottieRes;
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, int i, ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$lottieRes = i;
            this.$taskInfo = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$context, this.$lottieRes, this.$taskInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            int i = this.$lottieRes;
            LottieComposition lottieComposition = LottieCompositionFactory.fromRawResSync(context, LottieCompositionFactory.rawResCacheKey(i, context), i).value;
            LottieDrawable lottieDrawable = new LottieDrawable();
            Context context2 = this.$context;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
            lottieDrawable.setComposition(lottieComposition);
            lottieDrawable.setRepeatCount(-1);
            ColorScheme colorScheme = new DecorThemeUtil(context2).getColorScheme(runningTaskInfo);
            for (Map.Entry entry : MapsKt.mapOf(new Pair(".primary", Color.m434boximpl(colorScheme.primary)), new Pair(".onPrimary", Color.m434boximpl(colorScheme.onPrimary)), new Pair(".tertiary", Color.m434boximpl(colorScheme.tertiary)), new Pair(".surface", Color.m434boximpl(colorScheme.surface)), new Pair(".onSurface", Color.m434boximpl(colorScheme.onSurface)), new Pair(".sContainerHighest", Color.m434boximpl(colorScheme.surfaceContainerHighest)), new Pair(".inverseSurface", Color.m434boximpl(colorScheme.inverseSurface))).entrySet()) {
                String str = (String) entry.getKey();
                long j = ((Color) entry.getValue()).value;
                KeyPath keyPath = new KeyPath("**", str, "**");
                ColorFilter colorFilter = LottieProperty.COLOR_FILTER;
                final LottieAnimationUtilsKt$applyDynamicColors$1$1 lottieAnimationUtilsKt$applyDynamicColors$1$1 = new LottieAnimationUtilsKt$applyDynamicColors$1$1();
                lottieAnimationUtilsKt$applyDynamicColors$1$1.$color = j;
                VarHandle.storeStoreFence();
                lottieDrawable.addValueCallback(keyPath, colorFilter, new LottieValueCallback() { // from class: com.airbnb.lottie.LottieDrawable.1
                    public AnonymousClass1() {
                    }

                    @Override // com.airbnb.lottie.value.LottieValueCallback
                    public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                        return lottieAnimationUtilsKt$applyDynamicColors$1$1.getValue();
                    }
                });
            }
            lottieDrawable.playAnimation();
            return lottieDrawable;
        }
    }

    public static final Object getLottieDrawable(Context context, ActivityManager.RunningTaskInfo runningTaskInfo, HandlerContext handlerContext, Continuation continuation) {
        return BuildersKt.withContext(handlerContext, new AnonymousClass2(context, R.raw.app_to_web_education_image, runningTaskInfo, null), continuation);
    }
}
