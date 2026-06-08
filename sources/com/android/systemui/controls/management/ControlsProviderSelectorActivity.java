package com.android.systemui.controls.management;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.panels.AuthorizedPanelsRepository;
import com.android.systemui.controls.panels.AuthorizedPanelsRepositoryImpl;
import com.android.systemui.controls.ui.ControlsActivity;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ControlsProviderSelectorActivity extends ComponentActivity implements ControlsManagementActivity {
    public final AuthorizedPanelsRepository authorizedPanelsRepository;
    public final Executor backExecutor;
    public boolean backShouldExit;
    public final ControlsController controlsController;
    public SystemUIDialog dialog;
    public final Executor executor;
    public final ControlsListingController listingController;
    public final ControlsProviderSelectorActivity$mOnBackInvokedCallback$1 mOnBackInvokedCallback;
    public final PanelConfirmationDialogFactory panelConfirmationDialogFactory;
    public RecyclerView recyclerView;
    public final UserTracker userTracker;
    public final UserTracker.Callback userTrackerCallback;

    /* JADX INFO: renamed from: com.android.systemui.controls.management.ControlsProviderSelectorActivity$onStart$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) obj;
            ControlsProviderSelectorActivity controlsProviderSelectorActivity = (ControlsProviderSelectorActivity) this.receiver;
            SystemUIDialog systemUIDialog = controlsProviderSelectorActivity.dialog;
            if (systemUIDialog != null) {
                systemUIDialog.cancel();
            }
            if (controlsServiceInfo.panelActivity == null) {
                ComponentName componentName = controlsServiceInfo.componentName;
                Executor executor = controlsProviderSelectorActivity.executor;
                ControlsProviderSelectorActivity$launchFavoritingActivity$1 controlsProviderSelectorActivity$launchFavoritingActivity$1 = new ControlsProviderSelectorActivity$launchFavoritingActivity$1();
                controlsProviderSelectorActivity$launchFavoritingActivity$1.$component = componentName;
                controlsProviderSelectorActivity$launchFavoritingActivity$1.this$0 = controlsProviderSelectorActivity;
                VarHandle.storeStoreFence();
                executor.execute(controlsProviderSelectorActivity$launchFavoritingActivity$1);
            } else {
                CharSequence charSequenceLoadLabel = controlsServiceInfo.loadLabel();
                PanelConfirmationDialogFactory panelConfirmationDialogFactory = controlsProviderSelectorActivity.panelConfirmationDialogFactory;
                ControlsProviderSelectorActivity$onAppSelected$1 controlsProviderSelectorActivity$onAppSelected$1 = new ControlsProviderSelectorActivity$onAppSelected$1();
                controlsProviderSelectorActivity$onAppSelected$1.this$0 = controlsProviderSelectorActivity;
                controlsProviderSelectorActivity$onAppSelected$1.$serviceInfo = controlsServiceInfo;
                controlsProviderSelectorActivity$onAppSelected$1.$appName = charSequenceLoadLabel;
                VarHandle.storeStoreFence();
                panelConfirmationDialogFactory.getClass();
                PanelConfirmationDialogFactory$createConfirmationDialog$listener$1 panelConfirmationDialogFactory$createConfirmationDialog$listener$1 = new PanelConfirmationDialogFactory$createConfirmationDialog$listener$1();
                panelConfirmationDialogFactory$createConfirmationDialog$listener$1.$response = controlsProviderSelectorActivity$onAppSelected$1;
                VarHandle.storeStoreFence();
                SystemUIDialog systemUIDialogCreate = panelConfirmationDialogFactory.dialogFactory.create(controlsProviderSelectorActivity);
                systemUIDialogCreate.setTitle(systemUIDialogCreate.getContext().getString(R.string.controls_panel_authorization_title, charSequenceLoadLabel));
                systemUIDialogCreate.setMessage(systemUIDialogCreate.getContext().getString(R.string.controls_panel_authorization, charSequenceLoadLabel));
                systemUIDialogCreate.setCanceledOnTouchOutside(true);
                PanelConfirmationDialogFactory$createConfirmationDialog$1$1 panelConfirmationDialogFactory$createConfirmationDialog$1$1 = new PanelConfirmationDialogFactory$createConfirmationDialog$1$1();
                panelConfirmationDialogFactory$createConfirmationDialog$1$1.$response = controlsProviderSelectorActivity$onAppSelected$1;
                VarHandle.storeStoreFence();
                systemUIDialogCreate.setOnCancelListener(panelConfirmationDialogFactory$createConfirmationDialog$1$1);
                systemUIDialogCreate.setPositiveButton(R.string.controls_dialog_ok, panelConfirmationDialogFactory$createConfirmationDialog$listener$1);
                systemUIDialogCreate.setNeutralButton(R.string.cancel, panelConfirmationDialogFactory$createConfirmationDialog$listener$1, true);
                systemUIDialogCreate.show();
                controlsProviderSelectorActivity.dialog = systemUIDialogCreate;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.management.ControlsProviderSelectorActivity$onStart$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((ControlsControllerImpl) ((ControlsController) this.receiver)).getClass();
            return Integer.valueOf(((ArrayList) Favorites.getControlsForComponent((ComponentName) obj)).size());
        }
    }

    public ControlsProviderSelectorActivity(Executor executor, Executor executor2, ControlsListingController controlsListingController, ControlsController controlsController, UserTracker userTracker, AuthorizedPanelsRepository authorizedPanelsRepository, PanelConfirmationDialogFactory panelConfirmationDialogFactory) {
        this.executor = executor;
        this.backExecutor = executor2;
        this.listingController = controlsListingController;
        this.controlsController = controlsController;
        this.userTracker = userTracker;
        this.authorizedPanelsRepository = authorizedPanelsRepository;
        this.panelConfirmationDialogFactory = panelConfirmationDialogFactory;
        ControlsProviderSelectorActivity$userTrackerCallback$1 controlsProviderSelectorActivity$userTrackerCallback$1 = new ControlsProviderSelectorActivity$userTrackerCallback$1();
        controlsProviderSelectorActivity$userTrackerCallback$1.this$0 = this;
        controlsProviderSelectorActivity$userTrackerCallback$1.startingUser = ((ControlsListingControllerImpl) controlsListingController).currentUserId;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = controlsProviderSelectorActivity$userTrackerCallback$1;
        ControlsProviderSelectorActivity$mOnBackInvokedCallback$1 controlsProviderSelectorActivity$mOnBackInvokedCallback$1 = new ControlsProviderSelectorActivity$mOnBackInvokedCallback$1();
        controlsProviderSelectorActivity$mOnBackInvokedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnBackInvokedCallback = controlsProviderSelectorActivity$mOnBackInvokedCallback$1;
    }

    public void animateExitAndFinish$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.controls_management_root);
        ControlsProviderSelectorActivity$animateExitAndFinish$1 controlsProviderSelectorActivity$animateExitAndFinish$1 = new ControlsProviderSelectorActivity$animateExitAndFinish$1();
        controlsProviderSelectorActivity$animateExitAndFinish$1.this$0 = this;
        VarHandle.storeStoreFence();
        ControlsAnimations.exitAnimation(viewGroup, controlsProviderSelectorActivity$animateExitAndFinish$1).start();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (!this.backShouldExit) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(getApplicationContext(), (Class<?>) ControlsActivity.class));
            startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle());
        }
        animateExitAndFinish$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.controls_management);
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.controls_management_root);
        Window window = getWindow();
        Intent intent = getIntent();
        ControlsAnimations$observerForAnimations$1 controlsAnimations$observerForAnimations$1 = new ControlsAnimations$observerForAnimations$1();
        controlsAnimations$observerForAnimations$1.$view = viewGroup;
        controlsAnimations$observerForAnimations$1.$window = window;
        controlsAnimations$observerForAnimations$1.showAnimation = intent.getBooleanExtra("extra_animate", false);
        viewGroup.setTransitionGroup(true);
        viewGroup.setTransitionAlpha(0.0f);
        if (ControlsAnimations.translationY == -1.0f) {
            ControlsAnimations.translationY = viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.global_actions_controls_y_translation);
        }
        VarHandle.storeStoreFence();
        this.lifecycleRegistry.addObserver(controlsAnimations$observerForAnimations$1);
        ControlsManagementActivityKt.applyInsets(this, R.id.controls_management_root);
        ViewStub viewStub = (ViewStub) requireViewById(R.id.stub);
        viewStub.setLayoutResource(R.layout.controls_management_apps);
        viewStub.inflate();
        RecyclerView recyclerView = (RecyclerView) requireViewById(R.id.list);
        this.recyclerView = recyclerView;
        if (recyclerView == null) {
            recyclerView = null;
        }
        getApplicationContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        TextView textView = (TextView) requireViewById(R.id.title);
        textView.setText(textView.getResources().getText(R.string.controls_providers_title));
        Button button = (Button) requireViewById(R.id.other_apps);
        button.setVisibility(0);
        button.setText(android.R.string.cancel);
        ControlsProviderSelectorActivity$onCreate$3$1 controlsProviderSelectorActivity$onCreate$3$1 = new ControlsProviderSelectorActivity$onCreate$3$1();
        controlsProviderSelectorActivity$onCreate$3$1.this$0 = this;
        VarHandle.storeStoreFence();
        button.setOnClickListener(controlsProviderSelectorActivity$onCreate$3$1);
        requireViewById(R.id.done).setVisibility(8);
        this.backShouldExit = getIntent().getBooleanExtra("back_should_exit", false);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        ((UserTrackerImpl) this.userTracker).removeCallback(this.userTrackerCallback);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        ((UserTrackerImpl) this.userTracker).addCallback(this.userTrackerCallback, this.executor);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            recyclerView = null;
        }
        recyclerView.setAlpha(0.0f);
        RecyclerView recyclerView2 = this.recyclerView;
        RecyclerView recyclerView3 = recyclerView2 != null ? recyclerView2 : null;
        Executor executor = this.backExecutor;
        Executor executor2 = this.executor;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1, this, ControlsProviderSelectorActivity.class, "onAppSelected", "onAppSelected(Lcom/android/systemui/controls/ControlsServiceInfo;)V", 0);
        Resources resources = getResources();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1, this.controlsController, ControlsController.class, "countFavoritesForComponent", "countFavoritesForComponent(Landroid/content/ComponentName;)I", 0);
        FavoritesRenderer favoritesRenderer = new FavoritesRenderer();
        favoritesRenderer.resources = resources;
        favoritesRenderer.favoriteFunction = anonymousClass2;
        VarHandle.storeStoreFence();
        Resources resources2 = getResources();
        AuthorizedPanelsRepositoryImpl authorizedPanelsRepositoryImpl = (AuthorizedPanelsRepositoryImpl) this.authorizedPanelsRepository;
        Set<String> stringSet = authorizedPanelsRepositoryImpl.instantiateSharedPrefs(((UserTrackerImpl) authorizedPanelsRepositoryImpl.userTracker).getUserHandle()).getStringSet("authorized_panels", EmptySet.INSTANCE);
        stringSet.getClass();
        AppAdapter appAdapter = new AppAdapter();
        appAdapter.layoutInflater = layoutInflaterFrom;
        appAdapter.onAppSelected = anonymousClass1;
        appAdapter.favoritesRenderer = favoritesRenderer;
        appAdapter.resources = resources2;
        appAdapter.authorizedPanels = stringSet;
        appAdapter.listOfServices = EmptyList.INSTANCE;
        AppAdapter$callback$1 appAdapter$callback$1 = new AppAdapter$callback$1();
        appAdapter$callback$1.$backgroundExecutor = executor;
        appAdapter$callback$1.this$0 = appAdapter;
        appAdapter$callback$1.$uiExecutor = executor2;
        VarHandle.storeStoreFence();
        this.listingController.observe(this.lifecycleRegistry, appAdapter$callback$1);
        VarHandle.storeStoreFence();
        ControlsProviderSelectorActivity$onStart$3$1 controlsProviderSelectorActivity$onStart$3$1 = new ControlsProviderSelectorActivity$onStart$3$1();
        controlsProviderSelectorActivity$onStart$3$1.this$0 = this;
        VarHandle.storeStoreFence();
        appAdapter.mObservable.registerObserver(controlsProviderSelectorActivity$onStart$3$1);
        recyclerView3.setAdapter(appAdapter);
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.mOnBackInvokedCallback);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        ((UserTrackerImpl) this.userTracker).removeCallback(this.userTrackerCallback);
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mOnBackInvokedCallback);
        SystemUIDialog systemUIDialog = this.dialog;
        if (systemUIDialog != null) {
            systemUIDialog.cancel();
        }
    }

    @Override // com.android.systemui.controls.management.ControlsManagementActivity
    public final Activity getActivity() {
        return this;
    }
}
