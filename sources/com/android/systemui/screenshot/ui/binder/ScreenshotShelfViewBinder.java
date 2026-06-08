package com.android.systemui.screenshot.ui.binder;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy$$ExternalSyntheticLambda0;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy$$ExternalSyntheticLambda1;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController;
import com.android.systemui.screenshot.ui.ScreenshotShelfView;
import com.android.systemui.screenshot.ui.SwipeGestureListener;
import com.android.systemui.screenshot.ui.viewmodel.AnimationState;
import com.android.systemui.screenshot.ui.viewmodel.PreviewAction;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.sequences.SequenceBuilderIterator;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotShelfViewBinder {
    public ActionButtonViewBinder buttonViewBinder;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ LinearLayout $actionsContainer;
        final /* synthetic */ ImageView $badgeView;
        final /* synthetic */ LayoutInflater $layoutInflater;
        final /* synthetic */ View $previewBorder;
        final /* synthetic */ ImageView $previewView;
        final /* synthetic */ ImageView $previewViewBlur;
        final /* synthetic */ ImageView $scrollablePreview;
        final /* synthetic */ ImageView $scrollingScrim;
        final /* synthetic */ ScreenshotShelfView $view;
        final /* synthetic */ ScreenshotViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ScreenshotShelfViewBinder this$0;

        /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ LinearLayout $actionsContainer;
            final /* synthetic */ ImageView $badgeView;
            final /* synthetic */ LayoutInflater $layoutInflater;
            final /* synthetic */ View $previewBorder;
            final /* synthetic */ ImageView $previewView;
            final /* synthetic */ ImageView $previewViewBlur;
            final /* synthetic */ ImageView $scrollablePreview;
            final /* synthetic */ ImageView $scrollingScrim;
            final /* synthetic */ ScreenshotShelfView $view;
            final /* synthetic */ ScreenshotViewModel $viewModel;
            int label;
            final /* synthetic */ ScreenshotShelfViewBinder this$0;

            /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03121 extends SuspendLambda implements Function2 {
                final /* synthetic */ LinearLayout $actionsContainer;
                final /* synthetic */ ImageView $badgeView;
                final /* synthetic */ LayoutInflater $layoutInflater;
                final /* synthetic */ View $previewBorder;
                final /* synthetic */ ImageView $previewView;
                final /* synthetic */ ImageView $previewViewBlur;
                final /* synthetic */ ImageView $scrollablePreview;
                final /* synthetic */ ImageView $scrollingScrim;
                final /* synthetic */ ScreenshotShelfView $view;
                final /* synthetic */ ScreenshotViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ ScreenshotShelfViewBinder this$0;

                /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C03131 extends SuspendLambda implements Function2 {
                    final /* synthetic */ View $previewBorder;
                    final /* synthetic */ ImageView $previewView;
                    final /* synthetic */ ImageView $previewViewBlur;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;
                    final /* synthetic */ ScreenshotShelfViewBinder this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03131(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, ImageView imageView2, View view, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.this$0 = screenshotShelfViewBinder;
                        this.$previewView = imageView;
                        this.$previewViewBlur = imageView2;
                        this.$previewBorder = view;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C03131(this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((C03131) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                        StateFlowImpl stateFlowImpl = this.$viewModel.preview;
                        ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                        ImageView imageView = this.$previewView;
                        ImageView imageView2 = this.$previewViewBlur;
                        View view = this.$previewBorder;
                        AnonymousClass7.C03181 c03181 = new AnonymousClass7.C03181(2);
                        c03181.this$0 = screenshotShelfViewBinder;
                        c03181.$viewModel = imageView;
                        c03181.$view = imageView2;
                        c03181.$layoutInflater = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        stateFlowImpl.collect(c03181, this);
                        return coroutineSingletons;
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C03142 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $scrollingScrim;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$2$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C03151 implements FlowCollector {
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ ImageView $scrollingScrim;

                        public /* synthetic */ C03151(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            int i = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            switch (i) {
                                case 0:
                                    Bitmap bitmap = (Bitmap) obj;
                                    if (bitmap == null) {
                                        this.$scrollingScrim.setVisibility(8);
                                    } else {
                                        this.$scrollingScrim.setImageBitmap(bitmap);
                                        this.$scrollingScrim.setVisibility(0);
                                    }
                                    break;
                                case 1:
                                    Drawable drawable = (Drawable) obj;
                                    this.$scrollingScrim.setImageDrawable(drawable);
                                    this.$scrollingScrim.setVisibility(drawable != null ? 0 : 8);
                                    break;
                                default:
                                    PreviewAction previewAction = (PreviewAction) obj;
                                    ImageView imageView = this.$scrollingScrim;
                                    ScreenshotShelfViewBinder$bind$2$1$1$5$1$1 screenshotShelfViewBinder$bind$2$1$1$5$1$1 = new ScreenshotShelfViewBinder$bind$2$1$1$5$1$1();
                                    screenshotShelfViewBinder$bind$2$1$1$5$1$1.$action = previewAction;
                                    VarHandle.storeStoreFence();
                                    imageView.setOnClickListener(screenshotShelfViewBinder$bind$2$1$1$5$1$1);
                                    this.$scrollingScrim.setContentDescription(previewAction != null ? previewAction.contentDescription : null);
                                    break;
                            }
                            return unit;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03142(ScreenshotViewModel screenshotViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.$scrollingScrim = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C03142(this.$viewModel, this.$scrollingScrim, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((C03142) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                        StateFlowImpl stateFlowImpl = this.$viewModel.scrollingScrim;
                        ImageView imageView = this.$scrollingScrim;
                        C03151 c03151 = new C03151(0);
                        c03151.$scrollingScrim = imageView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        stateFlowImpl.collect(c03151, this);
                        return coroutineSingletons;
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass3 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $scrollablePreview;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;
                    final /* synthetic */ ScreenshotShelfViewBinder this$0;

                    /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$3$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C03161 implements FlowCollector {
                        public /* synthetic */ ImageView $scrollablePreview;
                        public /* synthetic */ ScreenshotViewModel $viewModel;
                        public /* synthetic */ ScreenshotShelfViewBinder this$0;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            if (((Rect) obj) != null) {
                                ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                                ImageView imageView = this.$scrollablePreview;
                                Bitmap bitmap = (Bitmap) this.$viewModel.preview.getValue();
                                screenshotShelfViewBinder.getClass();
                                if (bitmap != null) {
                                    float dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R.dimen.overlay_x_scale) / (imageView.getResources().getConfiguration().orientation == 1 ? bitmap.getWidth() : bitmap.getHeight());
                                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                                    layoutParams.width = (int) (r6.width() * dimensionPixelSize);
                                    layoutParams.height = (int) (r6.height() * dimensionPixelSize);
                                    Matrix matrix = new Matrix();
                                    matrix.setScale(dimensionPixelSize, dimensionPixelSize);
                                    matrix.postTranslate((-r6.left) * dimensionPixelSize, (-r6.top) * dimensionPixelSize);
                                    imageView.setTranslationX((imageView.getLayoutDirection() == 0 ? r6.left : r6.right - ((View) imageView.getParent()).getWidth()) * dimensionPixelSize);
                                    imageView.setTranslationY(dimensionPixelSize * r6.top);
                                    imageView.setImageMatrix(matrix);
                                    imageView.setImageBitmap(bitmap);
                                    imageView.setVisibility(0);
                                }
                            } else {
                                this.$scrollablePreview.setVisibility(8);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.this$0 = screenshotShelfViewBinder;
                        this.$scrollablePreview = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass3(this.$viewModel, this.this$0, this.$scrollablePreview, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                        ScreenshotViewModel screenshotViewModel = this.$viewModel;
                        StateFlowImpl stateFlowImpl = screenshotViewModel.scrollableRect;
                        ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                        ImageView imageView = this.$scrollablePreview;
                        C03161 c03161 = new C03161();
                        c03161.this$0 = screenshotShelfViewBinder;
                        c03161.$scrollablePreview = imageView;
                        c03161.$viewModel = screenshotViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        stateFlowImpl.collect(c03161, this);
                        return coroutineSingletons;
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$4, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass4 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $badgeView;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(ScreenshotViewModel screenshotViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.$badgeView = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass4(this.$viewModel, this.$badgeView, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        return CoroutineSingletons.COROUTINE_SUSPENDED;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        int i2 = 1;
                        if (i != 0) {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                        }
                        ResultKt.throwOnFailure(obj);
                        StateFlowImpl stateFlowImpl = this.$viewModel.badge;
                        ImageView imageView = this.$badgeView;
                        C03142.C03151 c03151 = new C03142.C03151(i2);
                        c03151.$scrollingScrim = imageView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        stateFlowImpl.collect(c03151, this);
                        return coroutineSingletons;
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$5, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass5 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $previewView;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(ScreenshotViewModel screenshotViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.$previewView = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass5(this.$viewModel, this.$previewView, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                        StateFlowImpl stateFlowImpl = this.$viewModel.previewAction;
                        ImageView imageView = this.$previewView;
                        C03142.C03151 c03151 = new C03142.C03151(2);
                        c03151.$scrollingScrim = imageView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        stateFlowImpl.collect(c03151, this);
                        return coroutineSingletons;
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$6, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass6 extends SuspendLambda implements Function2 {
                    final /* synthetic */ LinearLayout $actionsContainer;
                    final /* synthetic */ ImageView $previewView;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$6$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C03171 implements FlowCollector {
                        public /* synthetic */ LinearLayout $actionsContainer;
                        public /* synthetic */ ImageView $previewView;

                        /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            boolean z = !((Boolean) obj).booleanValue();
                            this.$previewView.setClickable(z);
                            SequenceBuilderIterator it = SequencesKt__SequenceBuilderKt.iterator(ConvenienceExtensionsKt.getChildren(this.$actionsContainer).$block$inlined);
                            while (it.hasNext()) {
                                ((View) it.next()).setClickable(z);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass6(ScreenshotViewModel screenshotViewModel, ImageView imageView, LinearLayout linearLayout, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.$previewView = imageView;
                        this.$actionsContainer = linearLayout;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass6(this.$viewModel, this.$previewView, this.$actionsContainer, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                        StateFlowImpl stateFlowImpl = this.$viewModel.isAnimating;
                        ImageView imageView = this.$previewView;
                        LinearLayout linearLayout = this.$actionsContainer;
                        C03171 c03171 = new C03171();
                        c03171.$previewView = imageView;
                        c03171.$actionsContainer = linearLayout;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        stateFlowImpl.collect(c03171, this);
                        return coroutineSingletons;
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$7, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass7 extends SuspendLambda implements Function2 {
                    final /* synthetic */ LayoutInflater $layoutInflater;
                    final /* synthetic */ ScreenshotShelfView $view;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;
                    final /* synthetic */ ScreenshotShelfViewBinder this$0;

                    /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$7$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C03181 implements FlowCollector {
                        public /* synthetic */ Object $layoutInflater;
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ Object $view;
                        public /* synthetic */ Object $viewModel;
                        public /* synthetic */ ScreenshotShelfViewBinder this$0;

                        public /* synthetic */ C03181(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    ScreenshotShelfViewBinder.access$updateActions(this.this$0, (List) obj, (AnimationState) ((ScreenshotViewModel) this.$viewModel).animationState.getValue(), (ScreenshotShelfView) this.$view, (LayoutInflater) this.$layoutInflater);
                                    break;
                                case 1:
                                    ScreenshotShelfViewBinder.access$updateActions(this.this$0, (List) ((ScreenshotViewModel) this.$viewModel).actions.getValue(), (AnimationState) obj, (ScreenshotShelfView) this.$view, (LayoutInflater) this.$layoutInflater);
                                    break;
                                default:
                                    Bitmap bitmap = (Bitmap) obj;
                                    ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                                    if (bitmap != null) {
                                        ScreenshotShelfViewBinder.access$setScreenshotBitmap(screenshotShelfViewBinder, (ImageView) this.$viewModel, bitmap);
                                        ScreenshotShelfViewBinder.access$setScreenshotBitmap(screenshotShelfViewBinder, (ImageView) this.$view, bitmap);
                                        ((ImageView) this.$viewModel).setVisibility(0);
                                        ((View) this.$layoutInflater).setVisibility(0);
                                    } else {
                                        ((ImageView) this.$viewModel).setVisibility(8);
                                        ((View) this.$layoutInflater).setVisibility(8);
                                    }
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass7(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ScreenshotShelfView screenshotShelfView, LayoutInflater layoutInflater, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.this$0 = screenshotShelfViewBinder;
                        this.$view = screenshotShelfView;
                        this.$layoutInflater = layoutInflater;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass7(this.$viewModel, this.this$0, this.$view, this.$layoutInflater, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                        ScreenshotViewModel screenshotViewModel = this.$viewModel;
                        StateFlowImpl stateFlowImpl = screenshotViewModel.actions;
                        ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                        ScreenshotShelfView screenshotShelfView = this.$view;
                        LayoutInflater layoutInflater = this.$layoutInflater;
                        C03181 c03181 = new C03181(0);
                        c03181.this$0 = screenshotShelfViewBinder;
                        c03181.$viewModel = screenshotViewModel;
                        c03181.$view = screenshotShelfView;
                        c03181.$layoutInflater = layoutInflater;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        stateFlowImpl.collect(c03181, this);
                        return coroutineSingletons;
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$8, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass8 extends SuspendLambda implements Function2 {
                    final /* synthetic */ LayoutInflater $layoutInflater;
                    final /* synthetic */ ScreenshotShelfView $view;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;
                    final /* synthetic */ ScreenshotShelfViewBinder this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass8(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ScreenshotShelfView screenshotShelfView, LayoutInflater layoutInflater, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.this$0 = screenshotShelfViewBinder;
                        this.$view = screenshotShelfView;
                        this.$layoutInflater = layoutInflater;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass8(this.$viewModel, this.this$0, this.$view, this.$layoutInflater, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        return CoroutineSingletons.COROUTINE_SUSPENDED;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        int i2 = 1;
                        if (i != 0) {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                        }
                        ResultKt.throwOnFailure(obj);
                        ScreenshotViewModel screenshotViewModel = this.$viewModel;
                        StateFlowImpl stateFlowImpl = screenshotViewModel.animationState;
                        ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                        ScreenshotShelfView screenshotShelfView = this.$view;
                        LayoutInflater layoutInflater = this.$layoutInflater;
                        AnonymousClass7.C03181 c03181 = new AnonymousClass7.C03181(i2);
                        c03181.this$0 = screenshotShelfViewBinder;
                        c03181.$viewModel = screenshotViewModel;
                        c03181.$view = screenshotShelfView;
                        c03181.$layoutInflater = layoutInflater;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        stateFlowImpl.collect(c03181, this);
                        return coroutineSingletons;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03121(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, ImageView imageView2, View view, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, ScreenshotShelfView screenshotShelfView, LayoutInflater layoutInflater, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = screenshotViewModel;
                    this.this$0 = screenshotShelfViewBinder;
                    this.$previewView = imageView;
                    this.$previewViewBlur = imageView2;
                    this.$previewBorder = view;
                    this.$scrollingScrim = imageView3;
                    this.$scrollablePreview = imageView4;
                    this.$badgeView = imageView5;
                    this.$actionsContainer = linearLayout;
                    this.$view = screenshotShelfView;
                    this.$layoutInflater = layoutInflater;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C03121 c03121 = new C03121(this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, this.$scrollingScrim, this.$scrollablePreview, this.$badgeView, this.$actionsContainer, this.$view, this.$layoutInflater, continuation);
                    c03121.L$0 = obj;
                    return c03121;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C03121 c03121 = (C03121) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    c03121.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03131(this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03142(this.$viewModel, this.$scrollingScrim, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.this$0, this.$scrollablePreview, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$badgeView, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$previewView, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$viewModel, this.$previewView, this.$actionsContainer, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$viewModel, this.this$0, this.$view, this.$layoutInflater, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(this.$viewModel, this.this$0, this.$view, this.$layoutInflater, null), 7);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LifecycleOwner lifecycleOwner, ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, ImageView imageView2, View view, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, ScreenshotShelfView screenshotShelfView, LayoutInflater layoutInflater, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$viewModel = screenshotViewModel;
                this.this$0 = screenshotShelfViewBinder;
                this.$previewView = imageView;
                this.$previewViewBlur = imageView2;
                this.$previewBorder = view;
                this.$scrollingScrim = imageView3;
                this.$scrollablePreview = imageView4;
                this.$badgeView = imageView5;
                this.$actionsContainer = linearLayout;
                this.$view = screenshotShelfView;
                this.$layoutInflater = layoutInflater;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$$this$repeatWhenAttached, this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, this.$scrollingScrim, this.$scrollablePreview, this.$badgeView, this.$actionsContainer, this.$view, this.$layoutInflater, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    C03121 c03121 = new C03121(this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, this.$scrollingScrim, this.$scrollablePreview, this.$badgeView, this.$actionsContainer, this.$view, this.$layoutInflater, null);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c03121, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, ImageView imageView2, View view, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, ScreenshotShelfView screenshotShelfView, LayoutInflater layoutInflater, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = screenshotViewModel;
            this.this$0 = screenshotShelfViewBinder;
            this.$previewView = imageView;
            this.$previewViewBlur = imageView2;
            this.$previewBorder = view;
            this.$scrollingScrim = imageView3;
            this.$scrollablePreview = imageView4;
            this.$badgeView = imageView5;
            this.$actionsContainer = linearLayout;
            this.$view = screenshotShelfView;
            this.$layoutInflater = layoutInflater;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, this.$scrollingScrim, this.$scrollablePreview, this.$badgeView, this.$actionsContainer, this.$view, this.$layoutInflater, (Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new AnonymousClass1(lifecycleOwner, this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, this.$scrollingScrim, this.$scrollablePreview, this.$badgeView, this.$actionsContainer, this.$view, this.$layoutInflater, null), 7);
            return Unit.INSTANCE;
        }
    }

    public static final void access$setScreenshotBitmap(ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, Bitmap bitmap) {
        screenshotShelfViewBinder.getClass();
        imageView.setImageBitmap(bitmap);
        boolean z = bitmap.getWidth() < bitmap.getHeight();
        int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R.dimen.overlay_x_scale);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (z) {
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = -2;
            imageView.setScaleType(ImageView.ScaleType.FIT_START);
        } else {
            layoutParams.width = -2;
            layoutParams.height = dimensionPixelSize;
            imageView.setScaleType(ImageView.ScaleType.FIT_END);
        }
        imageView.setLayoutParams(layoutParams);
        imageView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void access$updateActions(com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder r6, java.util.List r7, com.android.systemui.screenshot.ui.viewmodel.AnimationState r8, com.android.systemui.screenshot.ui.ScreenshotShelfView r9, android.view.LayoutInflater r10) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder.access$updateActions(com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder, java.util.List, com.android.systemui.screenshot.ui.viewmodel.AnimationState, com.android.systemui.screenshot.ui.ScreenshotShelfView, android.view.LayoutInflater):void");
    }

    public final void bind(ScreenshotShelfView screenshotShelfView, ScreenshotViewModel screenshotViewModel, ScreenshotAnimationController screenshotAnimationController, LayoutInflater layoutInflater, ScreenshotShelfViewProxy$$ExternalSyntheticLambda0 screenshotShelfViewProxy$$ExternalSyntheticLambda0, ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 screenshotShelfViewProxy$$ExternalSyntheticLambda1) {
        ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 screenshotShelfViewBinder$$ExternalSyntheticLambda0 = new ScreenshotShelfViewBinder$$ExternalSyntheticLambda0(0);
        screenshotShelfViewBinder$$ExternalSyntheticLambda0.f$0 = screenshotShelfViewProxy$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        ScreenshotShelfViewBinder$$ExternalSyntheticLambda1 screenshotShelfViewBinder$$ExternalSyntheticLambda1 = new ScreenshotShelfViewBinder$$ExternalSyntheticLambda1();
        screenshotShelfViewBinder$$ExternalSyntheticLambda1.f$0 = screenshotAnimationController;
        VarHandle.storeStoreFence();
        SwipeGestureListener swipeGestureListener = new SwipeGestureListener();
        swipeGestureListener.view = screenshotShelfView;
        swipeGestureListener.onDismiss = screenshotShelfViewBinder$$ExternalSyntheticLambda0;
        swipeGestureListener.onCancel = screenshotShelfViewBinder$$ExternalSyntheticLambda1;
        swipeGestureListener.velocityTracker = VelocityTracker.obtain();
        swipeGestureListener.displayMetrics = screenshotShelfView.getResources().getDisplayMetrics();
        VarHandle.storeStoreFence();
        ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 screenshotShelfViewBinder$$ExternalSyntheticLambda02 = new ScreenshotShelfViewBinder$$ExternalSyntheticLambda0(1);
        screenshotShelfViewBinder$$ExternalSyntheticLambda02.f$0 = swipeGestureListener;
        VarHandle.storeStoreFence();
        screenshotShelfView.onTouchInterceptListener = screenshotShelfViewBinder$$ExternalSyntheticLambda02;
        screenshotShelfView.userInteractionCallback = screenshotShelfViewProxy$$ExternalSyntheticLambda1;
        ImageView imageView = (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_preview);
        ImageView imageView2 = (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_preview_blur);
        View viewRequireViewById = screenshotShelfView.requireViewById(R.id.screenshot_preview_border);
        imageView.setClipToOutline(true);
        imageView2.setClipToOutline(true);
        LinearLayout linearLayout = (LinearLayout) screenshotShelfView.requireViewById(R.id.screenshot_actions);
        ImageView imageView3 = (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_scrolling_scrim);
        ImageView imageView4 = (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_scrollable_preview);
        ImageView imageView5 = (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_badge);
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        RepeatWhenAttachedKt.repeatWhenAttached$default(screenshotShelfView, MainDispatcherLoader.dispatcher.immediate, new AnonymousClass2(screenshotViewModel, this, imageView, imageView2, viewRequireViewById, imageView3, imageView4, imageView5, linearLayout, screenshotShelfView, layoutInflater, null), 2);
    }
}
