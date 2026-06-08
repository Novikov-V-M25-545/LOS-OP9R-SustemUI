package com.android.systemui.user.ui.binder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.Utils;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.user.UserSwitcherPopupMenu;
import com.android.systemui.user.UserSwitcherRootView;
import com.android.systemui.user.shared.model.UserActionModel;
import com.android.systemui.user.ui.viewmodel.UserActionViewModel;
import com.android.systemui.user.ui.viewmodel.UserSwitcherViewModel;
import com.android.systemui.user.ui.viewmodel.UserSwitcherViewModel$special$$inlined$map$1;
import com.android.systemui.user.ui.viewmodel.UserSwitcherViewModel$special$$inlined$map$5;
import com.android.systemui.user.ui.viewmodel.UserViewModel;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UserSwitcherViewBinder {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MenuAdapter extends BaseAdapter {
        public LayoutInflater layoutInflater;
        public List sections;

        @Override // android.widget.Adapter
        public final int getCount() {
            return this.sections.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            return (List) this.sections.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            List list = (List) this.sections.get(i);
            Context context = viewGroup.getContext();
            LinearLayout linearLayout = view instanceof LinearLayout ? (LinearLayout) view : null;
            int i2 = 2;
            if (linearLayout == null) {
                linearLayout = new LinearLayout(context, null);
                linearLayout.setOrientation(1);
                linearLayout.setBackground(viewGroup.getResources().getDrawable(R.drawable.bouncer_user_switcher_popup_bg, context.getTheme()));
                linearLayout.setShowDividers(2);
                linearLayout.setDividerDrawable(context.getDrawable(R.drawable.fullscreen_userswitcher_menu_item_divider));
            }
            linearLayout.removeAllViewsInLayout();
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                UserActionViewModel userActionViewModel = (UserActionViewModel) obj;
                View viewInflate = this.layoutInflater.inflate(R.layout.user_switcher_fullscreen_popup_item, (ViewGroup) null);
                ((ImageView) viewInflate.requireViewById(R.id.icon)).setImageResource(userActionViewModel.iconResourceId);
                ((TextView) viewInflate.requireViewById(R.id.text)).setText(viewInflate.getResources().getString(userActionViewModel.textResourceId));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(i2);
                anonymousClass2.$viewModel = userActionViewModel;
                VarHandle.storeStoreFence();
                viewInflate.setOnClickListener(anonymousClass2);
                linearLayout.addView(viewInflate);
                if (i3 == 0 && i == 0) {
                    UserSwitcherViewBinder$MenuAdapter$getView$1$2 userSwitcherViewBinder$MenuAdapter$getView$1$2 = new UserSwitcherViewBinder$MenuAdapter$getView$1$2();
                    userSwitcherViewBinder$MenuAdapter$getView$1$2.$view = viewInflate;
                    VarHandle.storeStoreFence();
                    viewInflate.postDelayed(userSwitcherViewBinder$MenuAdapter$getView$1$2, 200L);
                }
                i3 = i4;
            }
            return linearLayout;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Gefingerpoken {
        public /* synthetic */ FalsingCollector $falsingCollector;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            this.$falsingCollector.onTouchEvent(motionEvent);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $viewModel;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    StateFlowImpl stateFlowImpl = ((UserSwitcherViewModel) this.$viewModel)._isMenuVisible;
                    Boolean bool = Boolean.TRUE;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, bool);
                    break;
                case 1:
                    StateFlowImpl stateFlowImpl2 = ((UserSwitcherViewModel) this.$viewModel).hasCancelButtonBeenClicked;
                    Boolean bool2 = Boolean.TRUE;
                    stateFlowImpl2.getClass();
                    stateFlowImpl2.updateState(null, bool2);
                    break;
                default:
                    ((UserActionViewModel) this.$viewModel).onClicked.invoke();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        final /* synthetic */ View $addButton;
        final /* synthetic */ Flow $flowWidget;
        final /* synthetic */ UserSwitcherRootView $gridContainerView;
        final /* synthetic */ LayoutInflater $layoutInflater;
        final /* synthetic */ Function0 $onFinish;
        final /* synthetic */ Ref$ObjectRef $popupMenu;
        final /* synthetic */ MenuAdapter $popupMenuAdapter;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ UserSwitcherViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ Function0 $onFinish;
            final /* synthetic */ Ref$ObjectRef $popupMenu;
            final /* synthetic */ UserSwitcherViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C04731 extends SuspendLambda implements Function2 {
                final /* synthetic */ Function0 $onFinish;
                final /* synthetic */ Ref$ObjectRef $popupMenu;
                final /* synthetic */ UserSwitcherViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C04741 extends SuspendLambda implements Function2 {
                    final /* synthetic */ Function0 $onFinish;
                    final /* synthetic */ Ref$ObjectRef $popupMenu;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$1$1$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class AnonymousClass2 implements FlowCollector {
                        public /* synthetic */ Function0 $onFinish;
                        public /* synthetic */ Ref$ObjectRef $popupMenu;
                        public /* synthetic */ UserSwitcherViewModel $viewModel;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            ((Boolean) obj).getClass();
                            UserSwitcherPopupMenu userSwitcherPopupMenu = (UserSwitcherPopupMenu) this.$popupMenu.element;
                            if (userSwitcherPopupMenu != null) {
                                userSwitcherPopupMenu.dismiss();
                            }
                            this.$onFinish.invoke();
                            UserSwitcherViewModel userSwitcherViewModel = this.$viewModel;
                            StateFlowImpl stateFlowImpl = userSwitcherViewModel.hasCancelButtonBeenClicked;
                            Boolean bool = Boolean.FALSE;
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, bool);
                            StateFlowImpl stateFlowImpl2 = userSwitcherViewModel.isFinishRequiredDueToExecutedAction;
                            stateFlowImpl2.getClass();
                            stateFlowImpl2.updateState(null, bool);
                            StateFlowImpl stateFlowImpl3 = userSwitcherViewModel.userSwitched;
                            stateFlowImpl3.getClass();
                            stateFlowImpl3.updateState(null, bool);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04741(UserSwitcherViewModel userSwitcherViewModel, Ref$ObjectRef ref$ObjectRef, Function0 function0, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$popupMenu = ref$ObjectRef;
                        this.$onFinish = function0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04741(this.$viewModel, this.$popupMenu, this.$onFinish, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04741) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        Unit unit = Unit.INSTANCE;
                        if (i != 0) {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        ResultKt.throwOnFailure(obj);
                        UserSwitcherViewModel userSwitcherViewModel = this.$viewModel;
                        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = userSwitcherViewModel.isFinishRequested;
                        Ref$ObjectRef ref$ObjectRef = this.$popupMenu;
                        Function0 function0 = this.$onFinish;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                        anonymousClass2.$popupMenu = ref$ObjectRef;
                        anonymousClass2.$onFinish = function0;
                        anonymousClass2.$viewModel = userSwitcherViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        UserSwitcherViewBinder$bind$4$1$1$1$invokeSuspend$$inlined$filter$1$2 userSwitcherViewBinder$bind$4$1$1$1$invokeSuspend$$inlined$filter$1$2 = new UserSwitcherViewBinder$bind$4$1$1$1$invokeSuspend$$inlined$filter$1$2();
                        userSwitcherViewBinder$bind$4$1$1$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = anonymousClass2;
                        VarHandle.storeStoreFence();
                        Object objCollect = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.collect(userSwitcherViewBinder$bind$4$1$1$1$invokeSuspend$$inlined$filter$1$2, this);
                        if (objCollect != coroutineSingletons) {
                            objCollect = unit;
                        }
                        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04731(UserSwitcherViewModel userSwitcherViewModel, Ref$ObjectRef ref$ObjectRef, Function0 function0, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = userSwitcherViewModel;
                    this.$popupMenu = ref$ObjectRef;
                    this.$onFinish = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C04731 c04731 = new C04731(this.$viewModel, this.$popupMenu, this.$onFinish, continuation);
                    c04731.L$0 = obj;
                    return c04731;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C04731 c04731 = (C04731) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    c04731.invokeSuspend(unit);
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
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04741(this.$viewModel, this.$popupMenu, this.$onFinish, null), 7);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LifecycleOwner lifecycleOwner, UserSwitcherViewModel userSwitcherViewModel, Ref$ObjectRef ref$ObjectRef, Function0 function0, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$viewModel = userSwitcherViewModel;
                this.$popupMenu = ref$ObjectRef;
                this.$onFinish = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$$this$repeatWhenAttached, this.$viewModel, this.$popupMenu, this.$onFinish, continuation);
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
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C04731 c04731 = new C04731(this.$viewModel, this.$popupMenu, this.$onFinish, null);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c04731, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ View $addButton;
            final /* synthetic */ Flow $flowWidget;
            final /* synthetic */ UserSwitcherRootView $gridContainerView;
            final /* synthetic */ LayoutInflater $layoutInflater;
            final /* synthetic */ Ref$ObjectRef $popupMenu;
            final /* synthetic */ MenuAdapter $popupMenuAdapter;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ UserSwitcherViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $addButton;
                final /* synthetic */ Flow $flowWidget;
                final /* synthetic */ UserSwitcherRootView $gridContainerView;
                final /* synthetic */ LayoutInflater $layoutInflater;
                final /* synthetic */ Ref$ObjectRef $popupMenu;
                final /* synthetic */ MenuAdapter $popupMenuAdapter;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ UserSwitcherViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C04751 extends SuspendLambda implements Function2 {
                    final /* synthetic */ View $addButton;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C04761 implements FlowCollector {
                        public /* synthetic */ Object $addButton;
                        public final /* synthetic */ int $r8$classId;

                        public /* synthetic */ C04761(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            int i = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            switch (i) {
                                case 0:
                                    ((View) this.$addButton).setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                    break;
                                case 1:
                                    List list = (List) obj;
                                    MenuAdapter menuAdapter = (MenuAdapter) this.$addButton;
                                    menuAdapter.getClass();
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : list) {
                                        long j = ((UserActionViewModel) obj2).viewKey;
                                        UserActionModel userActionModel = UserActionModel.ENTER_GUEST_MODE;
                                        if (j != 3) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj3 : list) {
                                        long j2 = ((UserActionViewModel) obj3).viewKey;
                                        UserActionModel userActionModel2 = UserActionModel.ENTER_GUEST_MODE;
                                        if (j2 == 3) {
                                            arrayList2.add(obj3);
                                        }
                                    }
                                    menuAdapter.sections = Arrays.asList(arrayList, arrayList2);
                                    menuAdapter.notifyDataSetChanged();
                                    break;
                                default:
                                    int iIntValue = ((Number) obj).intValue();
                                    Flow flow = (Flow) this.$addButton;
                                    flow.mFlow.mMaxElementsWrap = iIntValue;
                                    flow.requestLayout();
                                    break;
                            }
                            return unit;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04751(UserSwitcherViewModel userSwitcherViewModel, View view, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$addButton = view;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04751(this.$viewModel, this.$addButton, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04751) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            UserSwitcherViewModel$special$$inlined$map$5 userSwitcherViewModel$special$$inlined$map$5 = this.$viewModel.isOpenMenuButtonVisible;
                            View view = this.$addButton;
                            C04761 c04761 = new C04761(0);
                            c04761.$addButton = view;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (userSwitcherViewModel$special$$inlined$map$5.collect(c04761, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C04772 extends SuspendLambda implements Function2 {
                    final /* synthetic */ View $addButton;
                    final /* synthetic */ Ref$ObjectRef $popupMenu;
                    final /* synthetic */ MenuAdapter $popupMenuAdapter;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$2$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C04781 implements FlowCollector {
                        public /* synthetic */ View $addButton;
                        public /* synthetic */ Ref$ObjectRef $popupMenu;
                        public /* synthetic */ MenuAdapter $popupMenuAdapter;
                        public /* synthetic */ ViewGroup $view;
                        public /* synthetic */ UserSwitcherViewModel $viewModel;

                        /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$2$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                        public final class RunnableC04791 implements Runnable {
                            public /* synthetic */ View $addButton;
                            public /* synthetic */ Ref$ObjectRef $popupMenu;
                            public /* synthetic */ MenuAdapter $popupMenuAdapter;
                            public /* synthetic */ ViewGroup $view;
                            public /* synthetic */ UserSwitcherViewModel $viewModel;

                            /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                            final /* synthetic */ class C04801 extends FunctionReferenceImpl implements Function0 {
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    StateFlowImpl stateFlowImpl = ((UserSwitcherViewModel) this.receiver)._isMenuVisible;
                                    Boolean bool = Boolean.FALSE;
                                    stateFlowImpl.getClass();
                                    stateFlowImpl.updateState(null, bool);
                                    return Unit.INSTANCE;
                                }
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                Ref$ObjectRef ref$ObjectRef = this.$popupMenu;
                                Context context = this.$view.getContext();
                                View view = this.$addButton;
                                MenuAdapter menuAdapter = this.$popupMenuAdapter;
                                C04801 c04801 = new C04801(0, this.$viewModel, UserSwitcherViewModel.class, "onMenuClosed", "onMenuClosed()V", 0);
                                UserSwitcherPopupMenu userSwitcherPopupMenu = new UserSwitcherPopupMenu(context);
                                userSwitcherPopupMenu.context = context;
                                userSwitcherPopupMenu.res = context.getResources();
                                userSwitcherPopupMenu.setBackgroundDrawable(null);
                                userSwitcherPopupMenu.setModal(false);
                                userSwitcherPopupMenu.setOverlapAnchor(true);
                                VarHandle.storeStoreFence();
                                userSwitcherPopupMenu.setDropDownGravity(8388613);
                                userSwitcherPopupMenu.setAnchorView(view);
                                userSwitcherPopupMenu.setAdapter(menuAdapter);
                                UserSwitcherViewBinder$createAndShowPopupMenu$1$1 userSwitcherViewBinder$createAndShowPopupMenu$1$1 = new UserSwitcherViewBinder$createAndShowPopupMenu$1$1();
                                userSwitcherViewBinder$createAndShowPopupMenu$1$1.$onDismissed = c04801;
                                VarHandle.storeStoreFence();
                                userSwitcherPopupMenu.setOnDismissListener(userSwitcherViewBinder$createAndShowPopupMenu$1$1);
                                userSwitcherPopupMenu.show();
                                ref$ObjectRef.element = userSwitcherPopupMenu;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            UserSwitcherPopupMenu userSwitcherPopupMenu;
                            UserSwitcherPopupMenu userSwitcherPopupMenu2;
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            Ref$ObjectRef ref$ObjectRef = this.$popupMenu;
                            if (zBooleanValue && ((userSwitcherPopupMenu2 = (UserSwitcherPopupMenu) ref$ObjectRef.element) == null || !userSwitcherPopupMenu2.isShowing())) {
                                UserSwitcherPopupMenu userSwitcherPopupMenu3 = (UserSwitcherPopupMenu) ref$ObjectRef.element;
                                if (userSwitcherPopupMenu3 != null) {
                                    userSwitcherPopupMenu3.dismiss();
                                }
                                ViewGroup viewGroup = this.$view;
                                View view = this.$addButton;
                                MenuAdapter menuAdapter = this.$popupMenuAdapter;
                                UserSwitcherViewModel userSwitcherViewModel = this.$viewModel;
                                RunnableC04791 runnableC04791 = new RunnableC04791();
                                runnableC04791.$popupMenu = ref$ObjectRef;
                                runnableC04791.$view = viewGroup;
                                runnableC04791.$addButton = view;
                                runnableC04791.$popupMenuAdapter = menuAdapter;
                                runnableC04791.$viewModel = userSwitcherViewModel;
                                VarHandle.storeStoreFence();
                                viewGroup.post(runnableC04791);
                            } else if (!zBooleanValue && (userSwitcherPopupMenu = (UserSwitcherPopupMenu) ref$ObjectRef.element) != null && userSwitcherPopupMenu.isShowing()) {
                                UserSwitcherPopupMenu userSwitcherPopupMenu4 = (UserSwitcherPopupMenu) ref$ObjectRef.element;
                                if (userSwitcherPopupMenu4 != null) {
                                    userSwitcherPopupMenu4.dismiss();
                                }
                                ref$ObjectRef.element = null;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04772(UserSwitcherViewModel userSwitcherViewModel, Ref$ObjectRef ref$ObjectRef, ViewGroup viewGroup, View view, MenuAdapter menuAdapter, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$popupMenu = ref$ObjectRef;
                        this.$view = viewGroup;
                        this.$addButton = view;
                        this.$popupMenuAdapter = menuAdapter;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04772(this.$viewModel, this.$popupMenu, this.$view, this.$addButton, this.$popupMenuAdapter, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04772) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i != 0) {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                        UserSwitcherViewModel userSwitcherViewModel = this.$viewModel;
                        StateFlowImpl stateFlowImpl = userSwitcherViewModel.isMenuVisible;
                        Ref$ObjectRef ref$ObjectRef = this.$popupMenu;
                        ViewGroup viewGroup = this.$view;
                        View view = this.$addButton;
                        MenuAdapter menuAdapter = this.$popupMenuAdapter;
                        C04781 c04781 = new C04781();
                        c04781.$popupMenu = ref$ObjectRef;
                        c04781.$view = viewGroup;
                        c04781.$addButton = view;
                        c04781.$popupMenuAdapter = menuAdapter;
                        c04781.$viewModel = userSwitcherViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        stateFlowImpl.collect(c04781, this);
                        return coroutineSingletons;
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass3 extends SuspendLambda implements Function2 {
                    final /* synthetic */ MenuAdapter $popupMenuAdapter;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(UserSwitcherViewModel userSwitcherViewModel, MenuAdapter menuAdapter, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$popupMenuAdapter = menuAdapter;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass3(this.$viewModel, this.$popupMenuAdapter, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$1 = this.$viewModel.menu;
                            MenuAdapter menuAdapter = this.$popupMenuAdapter;
                            C04751.C04761 c04761 = new C04751.C04761(i2);
                            c04761.$addButton = menuAdapter;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (userSwitcherViewModel$special$$inlined$map$1.collect(c04761, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$4, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C04814 extends SuspendLambda implements Function2 {
                    final /* synthetic */ Flow $flowWidget;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04814(UserSwitcherViewModel userSwitcherViewModel, Flow flow, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$flowWidget = flow;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04814(this.$viewModel, this.$flowWidget, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04814) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$1 = this.$viewModel.maximumUserColumns;
                            Flow flow = this.$flowWidget;
                            C04751.C04761 c04761 = new C04751.C04761(2);
                            c04761.$addButton = flow;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (userSwitcherViewModel$special$$inlined$map$1.collect(c04761, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$5, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass5 extends SuspendLambda implements Function2 {
                    final /* synthetic */ Flow $flowWidget;
                    final /* synthetic */ UserSwitcherRootView $gridContainerView;
                    final /* synthetic */ LayoutInflater $layoutInflater;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$5$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C04821 implements FlowCollector {
                        public /* synthetic */ Flow $flowWidget;
                        public /* synthetic */ UserSwitcherRootView $gridContainerView;
                        public /* synthetic */ LayoutInflater $layoutInflater;
                        public /* synthetic */ ViewGroup $view;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            View viewInflate;
                            String string;
                            List<UserViewModel> list = (List) obj;
                            UserSwitcherRootView userSwitcherRootView = this.$gridContainerView;
                            FilteringSequence filteringSequenceFilter = SequencesKt.filter(ConvenienceExtensionsKt.getChildren(userSwitcherRootView), new UserSwitcherViewBinder$bind$4$2$1$5$1$$ExternalSyntheticLambda0());
                            ArrayList arrayList = new ArrayList();
                            Iterator it = filteringSequenceFilter.iterator();
                            while (true) {
                                FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
                                if (!anonymousClass1.hasNext()) {
                                    break;
                                }
                                arrayList.add(anonymousClass1.next());
                            }
                            Flow flow = this.$flowWidget;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                View view = (View) obj2;
                                userSwitcherRootView.removeView(view);
                                flow.removeView(view);
                            }
                            LayoutInflater layoutInflater = this.$layoutInflater;
                            ViewGroup viewGroup = this.$view;
                            for (UserViewModel userViewModel : list) {
                                if (arrayList.isEmpty()) {
                                    viewInflate = layoutInflater.inflate(R.layout.user_switcher_fullscreen_item, viewGroup, false);
                                    viewInflate.setTag("user_view");
                                } else {
                                    viewInflate = (View) arrayList.remove(0);
                                }
                                viewInflate.setId(View.generateViewId());
                                userSwitcherRootView.addView(viewInflate);
                                flow.addView(viewInflate);
                                TextView textView = (TextView) viewInflate.requireViewById(R.id.user_switcher_text);
                                Text text = userViewModel.name;
                                if (text instanceof Text.Resource) {
                                    string = textView.getContext().getString(((Text.Resource) text).res);
                                } else {
                                    if (!(text instanceof Text.Loaded)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    string = ((Text.Loaded) text).text;
                                }
                                textView.setText(string);
                                ImageView imageView = (ImageView) viewInflate.requireViewById(R.id.user_switcher_icon);
                                Context context = viewInflate.getContext();
                                Resources resources = context.getResources();
                                Resources.Theme theme = context.getTheme();
                                ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                                Drawable drawable = resources.getDrawable(R.drawable.user_switcher_icon_large, theme);
                                if (drawable == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                LayerDrawable layerDrawable = (LayerDrawable) drawable.mutate();
                                if (userViewModel.isSelectionMarkerVisible) {
                                    ((GradientDrawable) layerDrawable.findDrawableByLayerId(R.id.ring)).setStroke(context.getResources().getDimensionPixelSize(R.dimen.user_switcher_icon_selected_width), Utils.getColorAttrDefaultColor(android.R.^attr-private.colorAccentPrimary, 0, context));
                                }
                                layerDrawable.setDrawableByLayerId(R.id.user_avatar, userViewModel.image);
                                imageView.setImageDrawable(layerDrawable);
                                viewInflate.setAlpha(userViewModel.alpha);
                                if (userViewModel.onClicked != null) {
                                    UserViewBinder$bind$1 userViewBinder$bind$1 = new UserViewBinder$bind$1();
                                    userViewBinder$bind$1.$viewModel = userViewModel;
                                    VarHandle.storeStoreFence();
                                    viewInflate.setOnClickListener(userViewBinder$bind$1);
                                } else {
                                    viewInflate.setOnClickListener(null);
                                }
                            }
                            this.$view.setVisibility(0);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(UserSwitcherViewModel userSwitcherViewModel, UserSwitcherRootView userSwitcherRootView, ViewGroup viewGroup, Flow flow, LayoutInflater layoutInflater, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$gridContainerView = userSwitcherRootView;
                        this.$view = viewGroup;
                        this.$flowWidget = flow;
                        this.$layoutInflater = layoutInflater;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass5(this.$viewModel, this.$gridContainerView, this.$view, this.$flowWidget, this.$layoutInflater, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$1 = this.$viewModel.users;
                            UserSwitcherRootView userSwitcherRootView = this.$gridContainerView;
                            ViewGroup viewGroup = this.$view;
                            Flow flow = this.$flowWidget;
                            LayoutInflater layoutInflater = this.$layoutInflater;
                            C04821 c04821 = new C04821();
                            c04821.$gridContainerView = userSwitcherRootView;
                            c04821.$view = viewGroup;
                            c04821.$flowWidget = flow;
                            c04821.$layoutInflater = layoutInflater;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (userSwitcherViewModel$special$$inlined$map$1.collect(c04821, this) == coroutineSingletons) {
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
                public AnonymousClass1(UserSwitcherViewModel userSwitcherViewModel, View view, Ref$ObjectRef ref$ObjectRef, ViewGroup viewGroup, MenuAdapter menuAdapter, Flow flow, UserSwitcherRootView userSwitcherRootView, LayoutInflater layoutInflater, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = userSwitcherViewModel;
                    this.$addButton = view;
                    this.$popupMenu = ref$ObjectRef;
                    this.$view = viewGroup;
                    this.$popupMenuAdapter = menuAdapter;
                    this.$flowWidget = flow;
                    this.$gridContainerView = userSwitcherRootView;
                    this.$layoutInflater = layoutInflater;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$addButton, this.$popupMenu, this.$view, this.$popupMenuAdapter, this.$flowWidget, this.$gridContainerView, this.$layoutInflater, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    anonymousClass1.invokeSuspend(unit);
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
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04751(this.$viewModel, this.$addButton, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04772(this.$viewModel, this.$popupMenu, this.$view, this.$addButton, this.$popupMenuAdapter, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$popupMenuAdapter, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04814(this.$viewModel, this.$flowWidget, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$gridContainerView, this.$view, this.$flowWidget, this.$layoutInflater, null), 7);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(LifecycleOwner lifecycleOwner, UserSwitcherViewModel userSwitcherViewModel, View view, Ref$ObjectRef ref$ObjectRef, ViewGroup viewGroup, MenuAdapter menuAdapter, Flow flow, UserSwitcherRootView userSwitcherRootView, LayoutInflater layoutInflater, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$viewModel = userSwitcherViewModel;
                this.$addButton = view;
                this.$popupMenu = ref$ObjectRef;
                this.$view = viewGroup;
                this.$popupMenuAdapter = menuAdapter;
                this.$flowWidget = flow;
                this.$gridContainerView = userSwitcherRootView;
                this.$layoutInflater = layoutInflater;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$$this$repeatWhenAttached, this.$viewModel, this.$addButton, this.$popupMenu, this.$view, this.$popupMenuAdapter, this.$flowWidget, this.$gridContainerView, this.$layoutInflater, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$addButton, this.$popupMenu, this.$view, this.$popupMenuAdapter, this.$flowWidget, this.$gridContainerView, this.$layoutInflater, null);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(UserSwitcherViewModel userSwitcherViewModel, Ref$ObjectRef ref$ObjectRef, Function0 function0, View view, ViewGroup viewGroup, MenuAdapter menuAdapter, Flow flow, UserSwitcherRootView userSwitcherRootView, LayoutInflater layoutInflater, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = userSwitcherViewModel;
            this.$popupMenu = ref$ObjectRef;
            this.$onFinish = function0;
            this.$addButton = view;
            this.$view = viewGroup;
            this.$popupMenuAdapter = menuAdapter;
            this.$flowWidget = flow;
            this.$gridContainerView = userSwitcherRootView;
            this.$layoutInflater = layoutInflater;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$viewModel, this.$popupMenu, this.$onFinish, this.$addButton, this.$view, this.$popupMenuAdapter, this.$flowWidget, this.$gridContainerView, this.$layoutInflater, (Continuation) obj3);
            anonymousClass4.L$0 = (LifecycleOwner) obj;
            Unit unit = Unit.INSTANCE;
            anonymousClass4.invokeSuspend(unit);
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
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new AnonymousClass1(lifecycleOwner, this.$viewModel, this.$popupMenu, this.$onFinish, null), 7);
            CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(lifecycleOwner.getLifecycle()), null, null, null, new AnonymousClass2(lifecycleOwner, this.$viewModel, this.$addButton, this.$popupMenu, this.$view, this.$popupMenuAdapter, this.$flowWidget, this.$gridContainerView, this.$layoutInflater, null), 7);
            return Unit.INSTANCE;
        }
    }

    public static void bind(ViewGroup viewGroup, UserSwitcherViewModel userSwitcherViewModel, LayoutInflater layoutInflater, FalsingCollector falsingCollector, Function0 function0) {
        UserSwitcherRootView userSwitcherRootView = (UserSwitcherRootView) viewGroup.requireViewById(R.id.user_switcher_grid_container);
        Flow flow = (Flow) userSwitcherRootView.requireViewById(R.id.flow);
        View viewRequireViewById = viewGroup.requireViewById(R.id.add);
        View viewRequireViewById2 = viewGroup.requireViewById(R.id.cancel);
        MenuAdapter menuAdapter = new MenuAdapter();
        menuAdapter.layoutInflater = layoutInflater;
        menuAdapter.sections = EmptyList.INSTANCE;
        VarHandle.storeStoreFence();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$falsingCollector = falsingCollector;
        VarHandle.storeStoreFence();
        userSwitcherRootView.touchHandler = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.$viewModel = userSwitcherViewModel;
        VarHandle.storeStoreFence();
        viewRequireViewById.setOnClickListener(anonymousClass2);
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.$viewModel = userSwitcherViewModel;
        VarHandle.storeStoreFence();
        viewRequireViewById2.setOnClickListener(anonymousClass22);
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass4(userSwitcherViewModel, ref$ObjectRef, function0, viewRequireViewById, viewGroup, menuAdapter, flow, userSwitcherRootView, layoutInflater, null), 3);
    }
}
