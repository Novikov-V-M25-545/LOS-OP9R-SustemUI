package com.android.systemui.controls.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.UserHandle;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.android.systemui.Dumpable;
import com.android.systemui.controls.ControlsMetricsLoggerImpl;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.CustomIconCache;
import com.android.systemui.controls.controller.ControlInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.ControlsControllerImpl$removeFavorites$1;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.management.ControlsProviderSelectorActivity;
import com.android.systemui.controls.panels.AuthorizedPanelsRepositoryImpl;
import com.android.systemui.controls.panels.SelectedComponentRepository$SelectedComponent;
import com.android.systemui.controls.panels.SelectedComponentRepositoryImpl;
import com.android.systemui.controls.settings.ControlsSettingsRepository;
import com.android.systemui.controls.settings.ControlsSettingsRepositoryImpl;
import com.android.systemui.controls.ui.OverflowMenuAdapter;
import com.android.systemui.controls.ui.RenderInfo;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.utils.SafeIconLoader;
import com.android.wm.shell.R;
import com.android.wm.shell.taskview.TaskView;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl implements ControlsUiController, Dumpable {
    public Context activityContext;
    public final ActivityStarter activityStarter;
    public List allStructures;
    public final AuthorizedPanelsRepositoryImpl authorizedPanelsRepository;
    public final DelayableExecutor bgExecutor;
    public final Context context;
    public final ControlActionCoordinatorImpl controlActionCoordinator;
    public final Lazy controlsController;
    public final Lazy controlsListingController;
    public final ControlsMetricsLoggerImpl controlsMetricsLogger;
    public final ControlsSettingsRepository controlsSettingsRepository;
    public final ControlsDialogsFactory dialogsFactory;
    public final CustomIconCache iconCache;
    public final KeyguardStateController keyguardStateController;
    public ControlsUiControllerImpl$createCallback$1 listingCallback;
    public final ControlsUiControllerImpl$special$$inlined$compareBy$1 localeComparator;
    public Runnable onDismiss;
    public final ControlsUiControllerImpl$onSeedingComplete$1 onSeedingComplete;
    public Intent openAppIntent;
    public OverflowMenuAdapter overflowMenuAdapter;
    public final PackageManager packageManager;
    public ViewGroup parent;
    public ControlsPopupMenu popup;
    public final ContextThemeWrapper popupThemedContext;
    public SystemUIDialog removeAppDialog;
    public boolean retainCache;
    public final SafeIconLoader.Factory safeIconLoaderFactory;
    public final SelectedComponentRepositoryImpl selectedComponentRepository;
    public SelectionItem selectionItem;
    public PanelTaskViewController taskViewController;
    public final Optional taskViewFactory;
    public final DelayableExecutor uiExecutor;
    public final UserTracker userTracker;
    public SelectedItem selectedItem = SelectedItem.EMPTY_SELECTION;
    public final Map controlsById = new LinkedHashMap();
    public final Map controlViewsById = new LinkedHashMap();
    public boolean hidden = true;
    public List lastSelections = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$show$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ControlsUiControllerImpl controlsUiControllerImpl = (ControlsUiControllerImpl) this.receiver;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(controlsUiControllerImpl.context);
            ViewGroup viewGroup = controlsUiControllerImpl.parent;
            if (viewGroup == null) {
                viewGroup = null;
            }
            layoutInflaterFrom.inflate(R.layout.controls_no_favorites, viewGroup, true);
            ViewGroup viewGroup2 = controlsUiControllerImpl.parent;
            ((TextView) (viewGroup2 != null ? viewGroup2 : null).requireViewById(R.id.controls_subtitle)).setText(controlsUiControllerImpl.context.getResources().getString(R.string.controls_seeding_in_progress));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$show$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r4) {
            /*
                r3 = this;
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r3 = r3.receiver
                com.android.systemui.controls.ui.ControlsUiControllerImpl r3 = (com.android.systemui.controls.ui.ControlsUiControllerImpl) r3
                r3.getClass()
                if (r4 == 0) goto L12
                boolean r0 = r4.isEmpty()
                if (r0 == 0) goto L12
                goto L2a
            L12:
                java.util.Iterator r0 = r4.iterator()
            L16:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L2a
                java.lang.Object r1 = r0.next()
                com.android.systemui.controls.ui.SelectionItem r1 = (com.android.systemui.controls.ui.SelectionItem) r1
                boolean r1 = r1.isPanel
                if (r1 == 0) goto L16
                r3.showControlsView(r4)
                goto L49
            L2a:
                android.content.Intent r4 = new android.content.Intent
                android.content.Context r0 = r3.activityContext
                r1 = 0
                if (r0 != 0) goto L32
                r0 = r1
            L32:
                java.lang.Class<com.android.systemui.controls.management.ControlsProviderSelectorActivity> r2 = com.android.systemui.controls.management.ControlsProviderSelectorActivity.class
                r4.<init>(r0, r2)
                java.lang.String r0 = "back_should_exit"
                r2 = 1
                r4.putExtra(r0, r2)
                r3.startActivity(r4, r2)
                java.lang.Runnable r3 = r3.onDismiss
                if (r3 != 0) goto L45
                goto L46
            L45:
                r1 = r3
            L46:
                r1.run()
            L49:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.controls.ui.ControlsUiControllerImpl.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$show$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((ControlsUiControllerImpl) this.receiver).showControlsView((List) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$showControlsView$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ SelectionItem $selectionItem;
        public /* synthetic */ ControlsUiControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Object next;
            Intent intentAddFlags = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(this.$selectionItem.componentName.getPackageName()).addFlags(270532608);
            Iterator<T> it = this.this$0.packageManager.queryIntentActivities(intentAddFlags, PackageManager.ResolveInfoFlags.of(0L)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((ResolveInfo) next).activityInfo.exported) {
                        break;
                    }
                }
            }
            ResolveInfo resolveInfo = (ResolveInfo) next;
            if (resolveInfo != null) {
                ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
                intentAddFlags.setPackage(null);
                intentAddFlags.setComponent(resolveInfo.activityInfo.getComponentName());
                controlsUiControllerImpl.openAppIntent = intentAddFlags;
                ViewGroup viewGroup = controlsUiControllerImpl.parent;
                ViewGroup viewGroup2 = viewGroup != null ? viewGroup : null;
                ControlsUiControllerImpl$showControlsView$3$2$1 controlsUiControllerImpl$showControlsView$3$2$1 = new ControlsUiControllerImpl$showControlsView$3$2$1(0);
                controlsUiControllerImpl$showControlsView$3$2$1.this$0 = controlsUiControllerImpl;
                VarHandle.storeStoreFence();
                viewGroup2.post(controlsUiControllerImpl$showControlsView$3$2$1);
            }
        }
    }

    public ControlsUiControllerImpl(Lazy lazy, Context context, PackageManager packageManager, DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, Lazy lazy2, ControlActionCoordinatorImpl controlActionCoordinatorImpl, ActivityStarter activityStarter, CustomIconCache customIconCache, ControlsMetricsLoggerImpl controlsMetricsLoggerImpl, KeyguardStateController keyguardStateController, UserTracker userTracker, Optional optional, ControlsSettingsRepository controlsSettingsRepository, AuthorizedPanelsRepositoryImpl authorizedPanelsRepositoryImpl, SelectedComponentRepositoryImpl selectedComponentRepositoryImpl, SafeIconLoader.Factory factory, ControlsDialogsFactory controlsDialogsFactory, DumpManager dumpManager) {
        this.controlsController = lazy;
        this.context = context;
        this.packageManager = packageManager;
        this.uiExecutor = delayableExecutor;
        this.bgExecutor = delayableExecutor2;
        this.controlsListingController = lazy2;
        this.controlActionCoordinator = controlActionCoordinatorImpl;
        this.activityStarter = activityStarter;
        this.iconCache = customIconCache;
        this.controlsMetricsLogger = controlsMetricsLoggerImpl;
        this.keyguardStateController = keyguardStateController;
        this.userTracker = userTracker;
        this.taskViewFactory = optional;
        this.controlsSettingsRepository = controlsSettingsRepository;
        this.authorizedPanelsRepository = authorizedPanelsRepositoryImpl;
        this.selectedComponentRepository = selectedComponentRepositoryImpl;
        this.safeIconLoaderFactory = factory;
        this.dialogsFactory = controlsDialogsFactory;
        this.popupThemedContext = new ContextThemeWrapper(context, R.style.Control_ListPopupWindow);
        Collator collator = Collator.getInstance(context.getResources().getConfiguration().getLocales().get(0));
        ControlsUiControllerImpl$special$$inlined$compareBy$1 controlsUiControllerImpl$special$$inlined$compareBy$1 = new ControlsUiControllerImpl$special$$inlined$compareBy$1();
        controlsUiControllerImpl$special$$inlined$compareBy$1.$comparator = collator;
        VarHandle.storeStoreFence();
        this.localeComparator = controlsUiControllerImpl$special$$inlined$compareBy$1;
        ControlsUiControllerImpl$onSeedingComplete$1 controlsUiControllerImpl$onSeedingComplete$1 = new ControlsUiControllerImpl$onSeedingComplete$1();
        controlsUiControllerImpl$onSeedingComplete$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onSeedingComplete = controlsUiControllerImpl$onSeedingComplete$1;
        dumpManager.registerDumpable(this);
    }

    public static void reload$default(final ControlsUiControllerImpl controlsUiControllerImpl, final ViewGroup viewGroup) {
        if (controlsUiControllerImpl.hidden) {
            return;
        }
        ControlsListingController controlsListingController = (ControlsListingController) controlsUiControllerImpl.controlsListingController.get();
        ControlsUiControllerImpl$createCallback$1 controlsUiControllerImpl$createCallback$1 = controlsUiControllerImpl.listingCallback;
        if (controlsUiControllerImpl$createCallback$1 == null) {
            controlsUiControllerImpl$createCallback$1 = null;
        }
        ((ControlsListingControllerImpl) controlsListingController).removeCallback(controlsUiControllerImpl$createCallback$1);
        ControlsControllerImpl controlsControllerImpl = (ControlsControllerImpl) ((ControlsController) controlsUiControllerImpl.controlsController.get());
        if (controlsControllerImpl.confirmAvailability()) {
            controlsControllerImpl.bindingController.unsubscribe();
        }
        PanelTaskViewController panelTaskViewController = controlsUiControllerImpl.taskViewController;
        if (panelTaskViewController != null) {
            TaskView taskView = panelTaskViewController.taskView;
            taskView.mTaskViewController.removeTaskView(taskView.mTaskViewTaskController, null);
        }
        controlsUiControllerImpl.taskViewController = null;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator(1.0f));
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.controls.ui.ControlsUiControllerImpl$reload$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.controlViewsById.clear();
                this.this$0.controlsById.clear();
                ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
                ViewGroup viewGroup2 = viewGroup;
                Runnable runnable = controlsUiControllerImpl2.onDismiss;
                if (runnable == null) {
                    runnable = null;
                }
                Context context = controlsUiControllerImpl2.activityContext;
                controlsUiControllerImpl2.show(viewGroup2, runnable, context != null ? context : null);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.0f));
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.start();
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public final void createListView(SelectionItem selectionItem) {
        int i;
        SelectionItem selectionItem2 = selectionItem;
        SelectedItem selectedItem = this.selectedItem;
        if (selectedItem instanceof SelectedItem.StructureItem) {
            StructureInfo structureInfo = ((SelectedItem.StructureItem) selectedItem).structure;
            int i2 = selectionItem2.uid;
            String packageName = selectionItem2.componentName.getPackageName();
            Lazy lazy = this.controlsController;
            SafeIconLoader safeIconLoaderCreate = this.safeIconLoaderFactory.create(i2, packageName, ((ControlsControllerImpl) ((ControlsController) lazy.get())).currentUser.getIdentifier());
            Context context = this.activityContext;
            if (context == null) {
                context = null;
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Context context2 = this.activityContext;
            if (context2 == null) {
                context2 = null;
            }
            Resources resources = context2.getResources();
            int integer = resources.getInteger(R.integer.controls_max_columns);
            int integer2 = resources.getInteger(R.integer.controls_max_columns_adjust_below_width_dp);
            TypedValue typedValue = new TypedValue();
            int i3 = 1;
            resources.getValue(R.dimen.controls_max_columns_adjust_above_font_scale, typedValue, true);
            float f = typedValue.getFloat();
            Configuration configuration = resources.getConfiguration();
            if (configuration.orientation == 1 && (i = configuration.screenWidthDp) != 0 && i <= integer2 && configuration.fontScale >= f) {
                integer--;
            }
            ViewGroup viewGroup = this.parent;
            ViewGroup viewGroup2 = (ViewGroup) (viewGroup != null ? viewGroup : null).requireViewById(R.id.controls_list);
            viewGroup2.removeAllViews();
            layoutInflaterFrom.getClass();
            int i4 = R.layout.controls_row;
            ?? r9 = 0;
            ViewGroup viewGroup3 = (ViewGroup) layoutInflaterFrom.inflate(R.layout.controls_row, viewGroup2, false);
            viewGroup2.addView(viewGroup3);
            Iterator it = structureInfo.controls.iterator();
            while (it.hasNext()) {
                ControlKey controlKey = new ControlKey(structureInfo.componentName, ((ControlInfo) it.next()).controlId);
                ControlWithState controlWithState = (ControlWithState) this.controlsById.get(controlKey);
                if (controlWithState != null) {
                    if (viewGroup3.getChildCount() == integer) {
                        viewGroup3 = (ViewGroup) layoutInflaterFrom.inflate(i4, viewGroup2, (boolean) r9);
                        viewGroup2.addView(viewGroup3);
                    }
                    ViewGroup viewGroup4 = (ViewGroup) layoutInflaterFrom.inflate(R.layout.controls_base_item, viewGroup3, (boolean) r9);
                    viewGroup3.addView(viewGroup4);
                    if (viewGroup3.getChildCount() == i3) {
                        ((ViewGroup.MarginLayoutParams) viewGroup4.getLayoutParams()).setMarginStart(r9);
                    }
                    ControlsController controlsController = (ControlsController) lazy.get();
                    int i5 = selectionItem2.uid;
                    int identifier = ((ControlsControllerImpl) ((ControlsController) lazy.get())).currentUser.getIdentifier();
                    ControlViewHolder controlViewHolder = new ControlViewHolder();
                    controlViewHolder.layout = viewGroup4;
                    controlViewHolder.controlsController = controlsController;
                    controlViewHolder.uiExecutor = this.uiExecutor;
                    controlViewHolder.bgExecutor = this.bgExecutor;
                    controlViewHolder.controlActionCoordinator = this.controlActionCoordinator;
                    controlViewHolder.controlsMetricsLogger = this.controlsMetricsLogger;
                    controlViewHolder.uid = i5;
                    controlViewHolder.currentUserId = identifier;
                    controlViewHolder.safeIconLoader = safeIconLoaderCreate;
                    controlViewHolder.canUseIconPredicate = new CanUseIconPredicate(identifier);
                    controlViewHolder.toggleBackgroundIntensity = viewGroup4.getContext().getResources().getFraction(R.fraction.controls_toggle_bg_intensity, 1, 1);
                    controlViewHolder.icon = (ImageView) viewGroup4.requireViewById(R.id.icon);
                    TextView textView = (TextView) viewGroup4.requireViewById(R.id.status);
                    controlViewHolder.status = textView;
                    controlViewHolder.nextStatusText = "";
                    controlViewHolder.title = (TextView) viewGroup4.requireViewById(R.id.title);
                    controlViewHolder.subtitle = (TextView) viewGroup4.requireViewById(R.id.subtitle);
                    controlViewHolder.chevronIcon = (ImageView) viewGroup4.requireViewById(R.id.chevron_icon);
                    controlViewHolder.context = viewGroup4.getContext();
                    ControlViewHolder$$ExternalSyntheticLambda0 controlViewHolder$$ExternalSyntheticLambda0 = new ControlViewHolder$$ExternalSyntheticLambda0();
                    controlViewHolder$$ExternalSyntheticLambda0.f$0 = controlViewHolder;
                    VarHandle.storeStoreFence();
                    controlViewHolder.onDialogCancel = controlViewHolder$$ExternalSyntheticLambda0;
                    LayerDrawable layerDrawable = (LayerDrawable) viewGroup4.getBackground();
                    layerDrawable.mutate();
                    controlViewHolder.clipLayer = (ClipDrawable) layerDrawable.findDrawableByLayerId(R.id.clip_layer);
                    controlViewHolder.baseLayer = (GradientDrawable) layerDrawable.findDrawableByLayerId(R.id.background);
                    i3 = 1;
                    textView.setSelected(true);
                    VarHandle.storeStoreFence();
                    controlViewHolder.bindData(controlWithState, false);
                    this.controlViewsById.put(controlKey, controlViewHolder);
                }
                selectionItem2 = selectionItem;
                i4 = R.layout.controls_row;
                r9 = 0;
            }
            int size = structureInfo.controls.size() % integer;
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.control_spacing);
            for (int i6 = size == 0 ? 0 : integer - size; i6 > 0; i6--) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0, 1.0f);
                layoutParams.setMarginStart(dimensionPixelSize);
                viewGroup3.addView(new Space(this.context), layoutParams);
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("ControlsUiControllerImpl:");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            indentingPrintWriterAsIndenting.println("hidden: " + this.hidden);
            indentingPrintWriterAsIndenting.println("selectedItem: " + this.selectedItem);
            indentingPrintWriterAsIndenting.println("lastSelections: " + this.lastSelections);
            indentingPrintWriterAsIndenting.println("setting: " + ((ControlsSettingsRepositoryImpl) this.controlsSettingsRepository).allowActionOnTrivialControlsInLockscreen.$$delegate_0.getValue());
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    public final SelectedItem getPreferredSelectedItem(List list) {
        ComponentName componentName;
        Object obj;
        SelectedComponentRepository$SelectedComponent selectedComponent = this.selectedComponentRepository.getSelectedComponent(UserHandle.CURRENT);
        if (selectedComponent == null || (componentName = selectedComponent.componentName) == null) {
            componentName = StructureInfo.EMPTY_COMPONENT;
        }
        if (selectedComponent != null && selectedComponent.isPanel) {
            return new SelectedItem.PanelItem(componentName, selectedComponent.name);
        }
        if (list.isEmpty()) {
            return SelectedItem.EMPTY_SELECTION;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            StructureInfo structureInfo = (StructureInfo) next;
            if (Intrinsics.areEqual(componentName, structureInfo.componentName)) {
                if (Intrinsics.areEqual(selectedComponent != null ? selectedComponent.name : null, structureInfo.structure)) {
                    obj = next;
                    break;
                }
            }
        }
        StructureInfo structureInfo2 = (StructureInfo) obj;
        if (structureInfo2 == null) {
            structureInfo2 = (StructureInfo) ((ArrayList) list).get(0);
        }
        return new SelectedItem.StructureItem(structureInfo2);
    }

    public final boolean maybeUpdateSelectedItem(SelectionItem selectionItem) {
        SelectedItem structureItem;
        if (selectionItem.isPanel) {
            structureItem = new SelectedItem.PanelItem(selectionItem.componentName, selectionItem.appName);
        } else {
            List list = this.allStructures;
            Object obj = null;
            if (list == null) {
                list = null;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                StructureInfo structureInfo = (StructureInfo) next;
                if (Intrinsics.areEqual(structureInfo.structure, selectionItem.structure) && Intrinsics.areEqual(structureInfo.componentName, selectionItem.componentName)) {
                    obj = next;
                    break;
                }
            }
            StructureInfo structureInfo2 = (StructureInfo) obj;
            if (structureInfo2 == null) {
                ComponentName componentName = StructureInfo.EMPTY_COMPONENT;
                structureInfo2 = StructureInfo.EMPTY_STRUCTURE;
            }
            structureItem = new SelectedItem.StructureItem(structureInfo2);
        }
        if (structureItem.equals(this.selectedItem)) {
            return false;
        }
        this.selectedItem = structureItem;
        updatePreferences(structureItem);
        return true;
    }

    public final Class resolveActivity() {
        Lazy lazy = this.controlsController;
        ((ControlsControllerImpl) ((ControlsController) lazy.get())).getClass();
        List allStructures = Favorites.getAllStructures();
        SelectedItem preferredSelectedItem = getPreferredSelectedItem(allStructures);
        List currentServices = ((ControlsListingControllerImpl) ((ControlsListingController) this.controlsListingController.get())).getCurrentServices();
        int i = 1;
        boolean z = false;
        if (!currentServices.isEmpty()) {
            Iterator it = currentServices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ControlsServiceInfo) it.next()).panelActivity != null) {
                    z = true;
                    break;
                }
            }
        }
        ControlsControllerImpl controlsControllerImpl = (ControlsControllerImpl) ((ControlsController) lazy.get());
        if (!controlsControllerImpl.seedingInProgress) {
            return (preferredSelectedItem.getHasControls() || ((ArrayList) allStructures).size() > 1 || z) ? ControlsActivity.class : ControlsProviderSelectorActivity.class;
        }
        DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
        ControlsControllerImpl$removeFavorites$1 controlsControllerImpl$removeFavorites$1 = new ControlsControllerImpl$removeFavorites$1(i);
        controlsControllerImpl$removeFavorites$1.this$0 = controlsControllerImpl;
        controlsControllerImpl$removeFavorites$1.$componentName = this.onSeedingComplete;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$removeFavorites$1);
        return ControlsActivity.class;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void show(android.view.ViewGroup r15, java.lang.Runnable r16, android.content.Context r17) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.controls.ui.ControlsUiControllerImpl.show(android.view.ViewGroup, java.lang.Runnable, android.content.Context):void");
    }

    public final void showControlsView(List list) {
        Object obj;
        StructureInfo structureInfo;
        this.controlViewsById.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((SelectionItem) obj2).isPanel) {
                arrayList.add(obj2);
            } else {
                arrayList2.add(obj2);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list2 = (List) pair.component1();
        List list3 = (List) pair.component2();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((SelectionItem) it.next()).componentName);
        }
        Set set = CollectionsKt.toSet(arrayList3);
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj3 : list3) {
            linkedHashMap.put(((SelectionItem) obj3).componentName, obj3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!set.contains(entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList4 = new ArrayList();
        List<StructureInfo> list4 = this.allStructures;
        if (list4 == null) {
            list4 = null;
        }
        for (StructureInfo structureInfo2 : list4) {
            SelectionItem selectionItem = (SelectionItem) linkedHashMap2.get(structureInfo2.componentName);
            SelectionItem selectionItem2 = selectionItem != null ? new SelectionItem(selectionItem.appName, structureInfo2.structure, selectionItem.icon, selectionItem.componentName, selectionItem.uid, selectionItem.panelComponentName) : null;
            if (selectionItem2 != null) {
                arrayList4.add(selectionItem2);
            }
        }
        arrayList4.addAll(list2);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList4, this.localeComparator);
        this.lastSelections = arrayList4;
        SelectedItem selectedItem = this.selectedItem;
        int size = arrayList4.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList4.get(i2);
            i2++;
            SelectionItem selectionItem3 = (SelectionItem) obj;
            if (!Intrinsics.areEqual(selectionItem3.componentName, selectedItem.getComponentName()) ? false : (selectionItem3.isPanel || (selectedItem instanceof SelectedItem.PanelItem)) ? true : Intrinsics.areEqual(selectionItem3.structure, ((SelectedItem.StructureItem) selectedItem).structure.structure)) {
                break;
            }
        }
        SelectionItem selectionItem4 = (SelectionItem) obj;
        if (selectionItem4 == null) {
            selectionItem4 = !list2.isEmpty() ? (SelectionItem) list2.get(0) : (SelectionItem) list.get(0);
        }
        maybeUpdateSelectedItem(selectionItem4);
        boolean z = selectionItem4.isPanel;
        Context context = this.activityContext;
        if (context == null) {
            context = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ViewGroup viewGroup = this.parent;
        if (viewGroup == null) {
            viewGroup = null;
        }
        layoutInflaterFrom.inflate(R.layout.controls_with_favorites, viewGroup, true);
        ViewGroup viewGroup2 = this.parent;
        if (viewGroup2 == null) {
            viewGroup2 = null;
        }
        ImageView imageView = (ImageView) viewGroup2.requireViewById(R.id.controls_close);
        ControlsUiControllerImpl$createControlsSpaceFrame$1$1 controlsUiControllerImpl$createControlsSpaceFrame$1$1 = new ControlsUiControllerImpl$createControlsSpaceFrame$1$1();
        controlsUiControllerImpl$createControlsSpaceFrame$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        imageView.setOnClickListener(controlsUiControllerImpl$createControlsSpaceFrame$1$1);
        imageView.setVisibility(0);
        if (this.taskViewFactory.isPresent() && z) {
            ComponentName componentName = selectionItem4.panelComponentName;
            componentName.getClass();
            boolean zBooleanValue = ((Boolean) ((ControlsSettingsRepositoryImpl) this.controlsSettingsRepository).allowActionOnTrivialControlsInLockscreen.$$delegate_0.getValue()).booleanValue();
            Context context2 = this.context;
            Intent intent = new Intent();
            intent.setComponent(componentName);
            intent.putExtra("android.service.controls.extra.LOCKSCREEN_ALLOW_TRIVIAL_CONTROLS", zBooleanValue);
            intent.putExtra("android.service.controls.extra.CONTROLS_SURFACE", 0);
            PendingIntent activityAsUser = PendingIntent.getActivityAsUser(context2, 0, intent, 201326592, ActivityOptions.makeBasic().setPendingIntentCreatorBackgroundActivityStartMode(1).toBundle(), ((UserTrackerImpl) this.userTracker).getUserHandle());
            ViewGroup viewGroup3 = this.parent;
            if (viewGroup3 == null) {
                viewGroup3 = null;
            }
            viewGroup3.requireViewById(R.id.controls_scroll_view).setVisibility(8);
            ViewGroup viewGroup4 = this.parent;
            if (viewGroup4 == null) {
                viewGroup4 = null;
            }
            FrameLayout frameLayout = (FrameLayout) viewGroup4.requireViewById(R.id.controls_panel);
            frameLayout.setVisibility(0);
            ControlsUiControllerImpl$createPanelView$1 controlsUiControllerImpl$createPanelView$1 = new ControlsUiControllerImpl$createPanelView$1(i);
            controlsUiControllerImpl$createPanelView$1.this$0 = this;
            controlsUiControllerImpl$createPanelView$1.$pendingIntent = activityAsUser;
            controlsUiControllerImpl$createPanelView$1.$container = frameLayout;
            VarHandle.storeStoreFence();
            frameLayout.post(controlsUiControllerImpl$createPanelView$1);
        } else if (z) {
            Log.w("ControlsUiController", "Not TaskViewFactory to display panel " + selectionItem4);
        } else {
            this.controlsMetricsLogger.refreshBegin(selectionItem4.uid, !this.keyguardStateController.isUnlocked());
            createListView(selectionItem4);
        }
        this.selectionItem = selectionItem4;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$selectionItem = selectionItem4;
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.bgExecutor).execute(anonymousClass3);
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList4.get(i3);
            i3++;
            SelectionItem selectionItem5 = (SelectionItem) obj4;
            RenderInfo.Companion companion = RenderInfo.Companion;
            RenderInfo.appIconMap.put(selectionItem5.componentName, selectionItem5.icon);
        }
        ItemAdapter itemAdapter = new ItemAdapter(this.context, R.layout.controls_spinner_item);
        itemAdapter.resource = R.layout.controls_spinner_item;
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(itemAdapter.getContext());
        layoutInflaterFrom2.getClass();
        itemAdapter.layoutInflater = layoutInflaterFrom2;
        VarHandle.storeStoreFence();
        itemAdapter.add(selectionItem4);
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj5 = arrayList4.get(i4);
            i4++;
            if (((SelectionItem) obj5) != selectionItem4) {
                arrayList5.add(obj5);
            }
        }
        itemAdapter.addAll(CollectionsKt.sortedWith(arrayList5, new ControlsUiControllerImpl$createDropDown$lambda$21$$inlined$sortedBy$1()));
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.controls_header_app_icon_size);
        ViewGroup viewGroup5 = this.parent;
        if (viewGroup5 == null) {
            viewGroup5 = null;
        }
        TextView textView = (TextView) viewGroup5.requireViewById(R.id.app_or_structure_spinner);
        textView.setText(selectionItem4.getTitle());
        ((LayerDrawable) textView.getBackground()).getDrawable(0).setTint(textView.getContext().getResources().getColor(R.color.control_spinner_dropdown, null));
        selectionItem4.icon.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        textView.setCompoundDrawablePadding((int) (dimensionPixelSize / 2.4f));
        textView.setCompoundDrawablesRelative(selectionItem4.icon, null, null, null);
        ViewGroup viewGroup6 = this.parent;
        if (viewGroup6 == null) {
            viewGroup6 = null;
        }
        View viewRequireViewById = viewGroup6.requireViewById(R.id.app_or_structure_spinner);
        if (arrayList4.size() == 1) {
            textView.setBackground(null);
            viewRequireViewById.setOnClickListener(null);
            viewRequireViewById.setClickable(false);
        } else {
            ViewGroup viewGroup7 = this.parent;
            if (viewGroup7 == null) {
                viewGroup7 = null;
            }
            textView.setBackground(viewGroup7.getContext().getResources().getDrawable(R.drawable.control_spinner_background));
            ControlsUiControllerImpl$createDropDown$2 controlsUiControllerImpl$createDropDown$2 = new ControlsUiControllerImpl$createDropDown$2();
            controlsUiControllerImpl$createDropDown$2.this$0 = this;
            controlsUiControllerImpl$createDropDown$2.$anchor = viewRequireViewById;
            controlsUiControllerImpl$createDropDown$2.$adapter = itemAdapter;
            VarHandle.storeStoreFence();
            viewRequireViewById.setOnClickListener(controlsUiControllerImpl$createDropDown$2);
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
        int size4 = arrayList4.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj6 = arrayList4.get(i5);
            i5++;
            arrayList6.add(((SelectionItem) obj6).componentName);
        }
        Set set2 = CollectionsKt.toSet(arrayList6);
        List currentServices = ((ControlsListingControllerImpl) ((ControlsListingController) this.controlsListingController.get())).getCurrentServices();
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentServices, 10));
        Iterator it2 = currentServices.iterator();
        while (it2.hasNext()) {
            arrayList7.add(((ControlsServiceInfo) it2.next()).componentName);
        }
        boolean zIsEmpty = SetsKt.minus(CollectionsKt.toSet(arrayList7), (Iterable) set2).isEmpty();
        SelectedItem selectedItem2 = this.selectedItem;
        boolean z2 = selectedItem2 instanceof SelectedItem.PanelItem;
        SelectedItem.StructureItem structureItem = selectedItem2 instanceof SelectedItem.StructureItem ? (SelectedItem.StructureItem) selectedItem2 : null;
        if (structureItem == null || (structureInfo = structureItem.structure) == null) {
            structureInfo = StructureInfo.EMPTY_STRUCTURE;
        }
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listBuilderCreateListBuilder.add(new OverflowMenuAdapter.MenuItem(this.context.getText(R.string.controls_open_app), 0L));
        if (!zIsEmpty) {
            listBuilderCreateListBuilder.add(new OverflowMenuAdapter.MenuItem(this.context.getText(R.string.controls_menu_add_another_app), 2L));
        }
        listBuilderCreateListBuilder.add(new OverflowMenuAdapter.MenuItem(this.context.getText(R.string.controls_menu_remove), 4L));
        if (!z2) {
            listBuilderCreateListBuilder.add(new OverflowMenuAdapter.MenuItem(this.context.getText(R.string.controls_menu_edit), 3L));
        }
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        Context context3 = this.context;
        ControlsUiControllerImpl$$ExternalSyntheticLambda0 controlsUiControllerImpl$$ExternalSyntheticLambda0 = new ControlsUiControllerImpl$$ExternalSyntheticLambda0();
        controlsUiControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listBuilderBuild, 10));
        ListIterator listIterator = listBuilderBuild.listIterator(0);
        while (true) {
            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
            if (!itr.hasNext()) {
                break;
            } else {
                arrayList8.add(((OverflowMenuAdapter.MenuItem) itr.next()).text);
            }
        }
        OverflowMenuAdapter overflowMenuAdapter = new OverflowMenuAdapter(context3, R.layout.controls_more_item, arrayList8);
        overflowMenuAdapter.isEnabledInternal = controlsUiControllerImpl$$ExternalSyntheticLambda0;
        ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listBuilderBuild, 10));
        ListIterator listIterator2 = listBuilderBuild.listIterator(0);
        while (true) {
            ListBuilder.Itr itr2 = (ListBuilder.Itr) listIterator2;
            if (!itr2.hasNext()) {
                break;
            } else {
                arrayList9.add(Long.valueOf(((OverflowMenuAdapter.MenuItem) itr2.next()).id));
            }
        }
        overflowMenuAdapter.ids = arrayList9;
        VarHandle.storeStoreFence();
        ViewGroup viewGroup8 = this.parent;
        ImageView imageView2 = (ImageView) (viewGroup8 != null ? viewGroup8 : null).requireViewById(R.id.controls_more);
        ControlsUiControllerImpl$createMenu$1 controlsUiControllerImpl$createMenu$1 = new ControlsUiControllerImpl$createMenu$1();
        controlsUiControllerImpl$createMenu$1.this$0 = this;
        controlsUiControllerImpl$createMenu$1.$anchor = imageView2;
        controlsUiControllerImpl$createMenu$1.$adapter = overflowMenuAdapter;
        controlsUiControllerImpl$createMenu$1.$selectedStructure = structureInfo;
        controlsUiControllerImpl$createMenu$1.$selectionItem = selectionItem4;
        VarHandle.storeStoreFence();
        imageView2.setOnClickListener(controlsUiControllerImpl$createMenu$1);
        this.overflowMenuAdapter = overflowMenuAdapter;
    }

    public final void startActivity(Intent intent, boolean z) {
        if (z) {
            intent.putExtra("extra_animate", true);
        }
        if (((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) {
            this.activityStarter.postStartActivityDismissingKeyguard(intent, 0);
            return;
        }
        Context context = this.activityContext;
        Context context2 = context == null ? null : context;
        if (context == null) {
            context = null;
        }
        context2.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation((Activity) context, new android.util.Pair[0]).toBundle());
    }

    public final void startRemovingApp$frameworks__base__packages__SystemUI__android_common__SystemUI_core(ComponentName componentName, CharSequence charSequence) {
        ControlsUiControllerImpl$startRemovingApp$1 controlsUiControllerImpl$startRemovingApp$1 = new ControlsUiControllerImpl$startRemovingApp$1();
        controlsUiControllerImpl$startRemovingApp$1.this$0 = this;
        controlsUiControllerImpl$startRemovingApp$1.$componentName = componentName;
        controlsUiControllerImpl$startRemovingApp$1.$appName = charSequence;
        VarHandle.storeStoreFence();
        this.activityStarter.dismissKeyguardThenExecute(controlsUiControllerImpl$startRemovingApp$1, null, true);
    }

    public final void startTargetedActivity(StructureInfo structureInfo, Class cls) {
        Context context = this.activityContext;
        if (context == null) {
            context = null;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.putExtra("extra_app_label", ((ControlsListingControllerImpl) ((ControlsListingController) this.controlsListingController.get())).getAppLabel(structureInfo.componentName));
        intent.putExtra("extra_structure", structureInfo.structure);
        intent.putExtra("android.intent.extra.COMPONENT_NAME", structureInfo.componentName);
        startActivity(intent, true);
        this.retainCache = true;
    }

    public final void updatePreferences(SelectedItem selectedItem) {
        String string = selectedItem.getName().toString();
        ComponentName componentName = selectedItem.getComponentName();
        boolean z = selectedItem instanceof SelectedItem.PanelItem;
        SelectedComponentRepositoryImpl selectedComponentRepositoryImpl = this.selectedComponentRepository;
        selectedComponentRepositoryImpl.getSharedPreferencesForUser(((UserTrackerImpl) selectedComponentRepositoryImpl.userTracker).getUserId()).edit().putString("controls_component", componentName != null ? componentName.flattenToString() : null).putString("controls_structure", string).putBoolean("controls_is_panel", z).apply();
    }
}
