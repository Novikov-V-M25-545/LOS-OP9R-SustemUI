package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.window.DesktopExperienceFlags;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.common.ui.view.ViewExtKt$onLayoutChanged$2;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.SnapshotViewBindingKt;
import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeStatusBarTouchExclusionRegionBinder {
    public static final HomeStatusBarTouchExclusionRegionBinder INSTANCE = null;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarTouchExclusionRegionBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ AppHandlesViewModel $appHandlesViewModel;
        final /* synthetic */ PhoneStatusBarView $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PhoneStatusBarView phoneStatusBarView, AppHandlesViewModel appHandlesViewModel, Continuation continuation) {
            super(3, continuation);
            this.$view = phoneStatusBarView;
            this.$appHandlesViewModel = appHandlesViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            new AnonymousClass2(this.$view, this.$appHandlesViewModel, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            PhoneStatusBarView phoneStatusBarView = this.$view;
            AppHandlesViewModel appHandlesViewModel = this.$appHandlesViewModel;
            HomeStatusBarTouchExclusionRegionBinder$bind$2$$ExternalSyntheticLambda0 homeStatusBarTouchExclusionRegionBinder$bind$2$$ExternalSyntheticLambda0 = new HomeStatusBarTouchExclusionRegionBinder$bind$2$$ExternalSyntheticLambda0();
            homeStatusBarTouchExclusionRegionBinder$bind$2$$ExternalSyntheticLambda0.f$0 = phoneStatusBarView;
            homeStatusBarTouchExclusionRegionBinder$bind$2$$ExternalSyntheticLambda0.f$1 = appHandlesViewModel;
            VarHandle.storeStoreFence();
            SnapshotViewBindingKt.setSnapshotBinding$default(phoneStatusBarView, homeStatusBarTouchExclusionRegionBinder$bind$2$$ExternalSyntheticLambda0);
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarTouchExclusionRegionBinder$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements View.OnLayoutChangeListener {
        public /* synthetic */ AppHandlesViewModel $appHandlesViewModel;
        public /* synthetic */ PhoneStatusBarView $view;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (i2 == i6 && i == i5 && i3 == i7 && i4 == i8) {
                return;
            }
            HomeStatusBarTouchExclusionRegionBinder.access$updateTouchableRegion(this.$view, (Region) this.$appHandlesViewModel.touchableExclusionRegion$delegate.getValue());
        }
    }

    public static final void access$updateTouchableRegion(PhoneStatusBarView phoneStatusBarView, Region region) {
        Rect rect = new Rect();
        phoneStatusBarView.getBoundsOnScreen(rect);
        Region regionObtain = Region.obtain();
        regionObtain.set(rect);
        regionObtain.op(region, Region.Op.DIFFERENCE);
        phoneStatusBarView.mTouchableRegion.set(regionObtain);
        phoneStatusBarView.getViewRootImpl().setTouchableRegion(regionObtain);
        regionObtain.recycle();
    }

    public static DisposableHandle bind(PhoneStatusBarView phoneStatusBarView, AppHandlesViewModel appHandlesViewModel) {
        if (!DesktopExperienceFlags.ENABLE_REMOVE_STATUS_BAR_INPUT_LAYER.isTrue()) {
            return AnonymousClass1.INSTANCE;
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(phoneStatusBarView, null, new AnonymousClass2(phoneStatusBarView, appHandlesViewModel, null), 3);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$view = phoneStatusBarView;
        anonymousClass3.$appHandlesViewModel = appHandlesViewModel;
        VarHandle.storeStoreFence();
        phoneStatusBarView.addOnLayoutChangeListener(anonymousClass3);
        ViewExtKt$onLayoutChanged$2 viewExtKt$onLayoutChanged$2 = new ViewExtKt$onLayoutChanged$2();
        viewExtKt$onLayoutChanged$2.$this_onLayoutChanged = phoneStatusBarView;
        viewExtKt$onLayoutChanged$2.$listener = anonymousClass3;
        VarHandle.storeStoreFence();
        return viewExtKt$onLayoutChanged$2;
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarTouchExclusionRegionBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisposableHandle {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
        }
    }
}
