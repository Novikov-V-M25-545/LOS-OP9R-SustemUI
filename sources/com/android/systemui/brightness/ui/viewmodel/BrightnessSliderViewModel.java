package com.android.systemui.brightness.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.brightness.domain.interactor.BrightnessPolicyEnforcementInteractor;
import com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor;
import com.android.systemui.brightness.ui.viewmodel.Drag;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.common.shared.model.IconKt;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.graphics.ImageLoader$loadDrawable$4;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.settings.brightness.ui.BrightnessWarningToast;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BrightnessSliderViewModel extends ExclusiveActivatable {
    public static final Companion Companion = new Companion();
    public static final BrightnessIcons icons = null;
    public ParcelableSnapshotMutableState autoMode$delegate;
    public Lazy brightnessMirrorShowingInteractorLazy;
    public StateFlow brightnessOverriddenByWindow;
    public BrightnessPolicyEnforcementInteractor brightnessPolicyEnforcementInteractor;
    public BrightnessWarningToast brightnessWarningToast;
    public ParcelableSnapshotMutableState currentBrightness$delegate;
    public FalsingInteractor falsingInteractor;
    public SliderHapticsViewModel.Factory hapticsViewModelFactory;
    public Hydrator hydrator;
    public ImageLoader imageLoader;
    public int maxBrightness;
    public Flow policyRestriction;
    public ScreenBrightnessInteractor screenBrightnessInteractor;
    public ParcelableSnapshotMutableState showMirror$delegate;
    public boolean supportsMirroring;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        BrightnessSliderViewModel create(boolean z);
    }

    /* JADX INFO: renamed from: com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel$loadImage$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $resId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, int i, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$resId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BrightnessSliderViewModel.this.new AnonymousClass2(this.$context, this.$resId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ImageLoader imageLoader = BrightnessSliderViewModel.this.imageLoader;
                Icon iconCreateWithResource = Icon.createWithResource(this.$context, this.$resId);
                this.label = 1;
                obj = BuildersKt.withContext(imageLoader.backgroundDispatcher, new ImageLoader$loadDrawable$4(imageLoader, iconCreateWithResource, imageLoader.defaultContext, 200, 200, 0, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Drawable drawable = (Drawable) obj;
            if (drawable != null) {
                return IconKt.asIcon$default(drawable, null, new Integer(this.$resId), 4);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            BrightnessSliderViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    static {
        VarHandle.storeStoreFence();
    }

    public final boolean getShowMirror() {
        return ((Boolean) this.showMirror$delegate.getValue()).booleanValue();
    }

    public final Object loadImage(int i, Context context, Continuation continuation) {
        return TimeoutKt.withTimeoutOrNull(500L, new AnonymousClass2(context, i, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel$onActivated$1 r0 = (com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel$onActivated$1 r0 = new com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.lifecycle.Hydrator r4 = r4.hydrator
            r0.label = r3
            r4.activate(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object onDrag(Drag drag, SuspendLambda suspendLambda) {
        ScreenBrightnessInteractor screenBrightnessInteractor = this.screenBrightnessInteractor;
        if (drag instanceof Drag.Dragging) {
            Object objM940setTemporaryBrightnesssaDbZGg = screenBrightnessInteractor.m940setTemporaryBrightnesssaDbZGg(((Drag.Dragging) drag).brightness, suspendLambda);
            if (objM940setTemporaryBrightnesssaDbZGg == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objM940setTemporaryBrightnesssaDbZGg;
            }
        } else {
            if (!(drag instanceof Drag.Stopped)) {
                throw new NoWhenBranchMatchedException();
            }
            Object objM939setBrightnesssaDbZGg = screenBrightnessInteractor.m939setBrightnesssaDbZGg(((Drag.Stopped) drag).brightness, suspendLambda);
            if (objM939setBrightnesssaDbZGg == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objM939setBrightnesssaDbZGg;
            }
        }
        return Unit.INSTANCE;
    }
}
