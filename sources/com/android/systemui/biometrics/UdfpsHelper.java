package com.android.systemui.biometrics;

import android.animation.ValueAnimator;
import android.hardware.display.DisplayManager;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsHelper {
    public ValueAnimator alphaAnimator;
    public Map brightnessAlphaMap;
    public BrightnessMirrorShowingInteractor brightnessMirrorShowingInteractor;
    public WindowManager.LayoutParams dimLayoutParams;
    public UdfpsHelper$displayListener$1 displayListener;
    public DisplayManager displayManager;
    public boolean isKeyguard;
    public float maxBrightness;
    public int maxPanelBrightness;
    public float minBrightness;
    public ShadeInteractor shadeInteractor;
    public View view;
    public WindowManager windowManager;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsHelper$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsHelper$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ UdfpsHelper this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UdfpsHelper udfpsHelper, Continuation continuation) {
                super(2, continuation);
                this.this$0 = udfpsHelper;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
            
                if (kotlinx.coroutines.BuildersKt.launch$default(r0, null, null, new com.android.systemui.biometrics.UdfpsHelper$listenForShadeTouchability$2(r8, null), 3) == r1) goto L17;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = r7.L$0
                    kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                    kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r7.label
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    r6 = 0
                    if (r2 == 0) goto L22
                    if (r2 == r5) goto L1e
                    if (r2 != r4) goto L16
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L50
                L16:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1e:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L3a
                L22:
                    kotlin.ResultKt.throwOnFailure(r8)
                    com.android.systemui.biometrics.UdfpsHelper r8 = r7.this$0
                    r7.L$0 = r0
                    r7.label = r5
                    r8.getClass()
                    com.android.systemui.biometrics.UdfpsHelper$listenForBrightnessMirror$2 r2 = new com.android.systemui.biometrics.UdfpsHelper$listenForBrightnessMirror$2
                    r2.<init>(r8, r6)
                    kotlinx.coroutines.StandaloneCoroutine r8 = kotlinx.coroutines.BuildersKt.launch$default(r0, r6, r6, r2, r3)
                    if (r8 != r1) goto L3a
                    goto L4f
                L3a:
                    com.android.systemui.biometrics.UdfpsHelper r8 = r7.this$0
                    boolean r2 = r8.isKeyguard
                    if (r2 == 0) goto L50
                    r7.L$0 = r6
                    r7.label = r4
                    com.android.systemui.biometrics.UdfpsHelper$listenForShadeTouchability$2 r7 = new com.android.systemui.biometrics.UdfpsHelper$listenForShadeTouchability$2
                    r7.<init>(r8, r6)
                    kotlinx.coroutines.StandaloneCoroutine r7 = kotlinx.coroutines.BuildersKt.launch$default(r0, r6, r6, r7, r3)
                    if (r7 != r1) goto L50
                L4f:
                    return r1
                L50:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.UdfpsHelper.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = UdfpsHelper.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(UdfpsHelper.this, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void brightnessToAlpha() {
        float fIntValue;
        int iCoerceIn = (int) (RangesKt.coerceIn(this.displayManager.getBrightness(0), this.minBrightness, this.maxBrightness) * this.maxPanelBrightness);
        if (((Integer) this.brightnessAlphaMap.get(Integer.valueOf(iCoerceIn))) != null) {
            fIntValue = r2.intValue() / 255.0f;
        } else {
            Object obj = null;
            Object obj2 = null;
            for (Object obj3 : this.brightnessAlphaMap.entrySet()) {
                if (((Number) ((Map.Entry) obj3).getKey()).intValue() <= iCoerceIn) {
                    obj2 = obj3;
                }
            }
            Map.Entry entry = (Map.Entry) obj2;
            fIntValue = 0.0f;
            if (entry != null) {
                Iterator it = this.brightnessAlphaMap.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((Number) ((Map.Entry) next).getKey()).intValue() >= iCoerceIn) {
                        obj = next;
                        break;
                    }
                }
                if (((Map.Entry) obj) != null) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    fIntValue = ((((iCoerceIn - iIntValue) * (((Number) r4.getValue()).intValue() - r5)) / (((Number) r4.getKey()).intValue() - iIntValue)) + ((Number) entry.getValue()).intValue()) / 255.0f;
                }
            }
        }
        Log.i("UdfpsHelper", "Adjusted Brightness: " + iCoerceIn + ", Alpha: " + fIntValue);
        this.alphaAnimator.setFloatValues(this.view.getAlpha(), fIntValue);
        this.view.setAlpha(fIntValue);
        this.dimLayoutParams.alpha = fIntValue;
    }
}
