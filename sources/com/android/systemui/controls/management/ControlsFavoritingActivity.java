package com.android.systemui.controls.management;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.Prefs;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.TooltipManager;
import com.android.systemui.controls.TooltipManager$$ExternalSyntheticLambda0;
import com.android.systemui.controls.TooltipManager$dismissView$1$1;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.ControlsControllerImpl$removeFavorites$1;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.ui.ControlsActivity;
import com.android.systemui.recents.TriangleShape;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.utils.SafeIconLoader;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.text.Collator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ControlsFavoritingActivity extends ComponentActivity implements ControlsManagementActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public CharSequence appName;
    public Runnable cancelLoadRunnable;
    public ControlsFavoritingActivity$onCreate$$inlined$compareBy$1 comparator;
    public ComponentName component;
    public final ControlsControllerImpl controller;
    public final ControlsListingController controlsListingController;
    public final ControlsFavoritingActivity$controlsModelCallback$1 controlsModelCallback;
    public View doneButton;
    public final Executor executor;
    public boolean isPagerLoaded;
    public List listOfStructures = EmptyList.INSTANCE;
    public final ControlsFavoritingActivity$mOnBackInvokedCallback$1 mOnBackInvokedCallback;
    public TooltipManager mTooltipManager;
    public byte openSource;
    public ManagementPageIndicator pageIndicator;
    public Button rearrangeButton;
    public final SafeIconLoader.Factory safeIconLoaderFactory;
    public TextView statusText;
    public CharSequence structureExtra;
    public ViewPager2 structurePager;
    public TextView subtitleView;
    public TextView titleView;
    public final UserTracker userTracker;
    public final UserTracker.Callback userTrackerCallback;

    public ControlsFavoritingActivity(Executor executor, ControlsControllerImpl controlsControllerImpl, UserTracker userTracker, SafeIconLoader.Factory factory, ControlsListingController controlsListingController) {
        this.executor = executor;
        this.controller = controlsControllerImpl;
        this.userTracker = userTracker;
        this.safeIconLoaderFactory = factory;
        this.controlsListingController = controlsListingController;
        ControlsFavoritingActivity$userTrackerCallback$1 controlsFavoritingActivity$userTrackerCallback$1 = new ControlsFavoritingActivity$userTrackerCallback$1();
        controlsFavoritingActivity$userTrackerCallback$1.this$0 = this;
        controlsFavoritingActivity$userTrackerCallback$1.startingUser = controlsControllerImpl.currentUser.getIdentifier();
        VarHandle.storeStoreFence();
        this.userTrackerCallback = controlsFavoritingActivity$userTrackerCallback$1;
        ControlsFavoritingActivity$mOnBackInvokedCallback$1 controlsFavoritingActivity$mOnBackInvokedCallback$1 = new ControlsFavoritingActivity$mOnBackInvokedCallback$1();
        controlsFavoritingActivity$mOnBackInvokedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnBackInvokedCallback = controlsFavoritingActivity$mOnBackInvokedCallback$1;
        ControlsFavoritingActivity$controlsModelCallback$1 controlsFavoritingActivity$controlsModelCallback$1 = new ControlsFavoritingActivity$controlsModelCallback$1();
        controlsFavoritingActivity$controlsModelCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.controlsModelCallback = controlsFavoritingActivity$controlsModelCallback$1;
    }

    public static final void access$saveFavorites(ControlsFavoritingActivity controlsFavoritingActivity) {
        for (StructureContainer structureContainer : controlsFavoritingActivity.listOfStructures) {
            List favorites = structureContainer.model.getFavorites();
            ControlsControllerImpl controlsControllerImpl = controlsFavoritingActivity.controller;
            ComponentName componentName = controlsFavoritingActivity.component;
            componentName.getClass();
            StructureInfo structureInfo = new StructureInfo(componentName, structureContainer.structureName, favorites);
            if (controlsControllerImpl.confirmAvailability()) {
                DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
                ControlsControllerImpl$removeFavorites$1 controlsControllerImpl$removeFavorites$1 = new ControlsControllerImpl$removeFavorites$1(3);
                controlsControllerImpl$removeFavorites$1.$componentName = structureInfo;
                controlsControllerImpl$removeFavorites$1.this$0 = controlsControllerImpl;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$removeFavorites$1);
            }
        }
    }

    public void animateExitAndFinish$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.controls_management_root);
        ControlsFavoritingActivity$animateExitAndFinish$1 controlsFavoritingActivity$animateExitAndFinish$1 = new ControlsFavoritingActivity$animateExitAndFinish$1();
        controlsFavoritingActivity$animateExitAndFinish$1.this$0 = this;
        VarHandle.storeStoreFence();
        ControlsAnimations.exitAnimation(viewGroup, controlsFavoritingActivity$animateExitAndFinish$1).start();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.openSource == 2) {
            animateExitAndFinish$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
        }
        if (this.openSource != 1) {
            startActivity(new Intent(getApplicationContext(), (Class<?>) ControlsActivity.class), ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle());
        }
        animateExitAndFinish$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TooltipManager tooltipManager = this.mTooltipManager;
        if (tooltipManager != null) {
            tooltipManager.hide(false);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = 0;
        Collator collator = Collator.getInstance(getResources().getConfiguration().getLocales().get(0));
        collator.getClass();
        ControlsFavoritingActivity$onCreate$$inlined$compareBy$1 controlsFavoritingActivity$onCreate$$inlined$compareBy$1 = new ControlsFavoritingActivity$onCreate$$inlined$compareBy$1();
        controlsFavoritingActivity$onCreate$$inlined$compareBy$1.$comparator = collator;
        VarHandle.storeStoreFence();
        this.comparator = controlsFavoritingActivity$onCreate$$inlined$compareBy$1;
        this.appName = getIntent().getCharSequenceExtra("extra_app_label");
        this.structureExtra = getIntent().getCharSequenceExtra("extra_structure");
        this.component = (ComponentName) getIntent().getParcelableExtra("android.intent.extra.COMPONENT_NAME");
        this.openSource = getIntent().getByteExtra("extra_source", (byte) 0);
        setContentView(R.layout.controls_management);
        ControlsManagementActivityKt.applyInsets(this, R.id.controls_management_root);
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
        ViewStub viewStub = (ViewStub) requireViewById(R.id.stub);
        viewStub.setLayoutResource(R.layout.controls_management_favorites);
        viewStub.inflate();
        this.statusText = (TextView) requireViewById(R.id.status_message);
        if (Prefs.get(getApplicationContext()).getInt("ControlsStructureSwipeTooltipCount", 0) < 2) {
            TextView textView = this.statusText;
            if (textView == null) {
                textView = null;
            }
            Context context = textView.getContext();
            TooltipManager tooltipManager = new TooltipManager();
            tooltipManager.shown = Prefs.get(context).getInt("ControlsStructureSwipeTooltipCount", 0);
            ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.controls_onboarding, (ViewGroup) null);
            tooltipManager.layout = viewGroup2;
            TooltipManager$$ExternalSyntheticLambda0 tooltipManager$$ExternalSyntheticLambda0 = new TooltipManager$$ExternalSyntheticLambda0();
            tooltipManager$$ExternalSyntheticLambda0.f$0 = context;
            tooltipManager$$ExternalSyntheticLambda0.f$1 = tooltipManager;
            VarHandle.storeStoreFence();
            tooltipManager.preferenceStorer = tooltipManager$$ExternalSyntheticLambda0;
            viewGroup2.setAlpha(0.0f);
            tooltipManager.textView = (TextView) viewGroup2.requireViewById(R.id.onboarding_text);
            View viewRequireViewById = viewGroup2.requireViewById(R.id.dismiss);
            TooltipManager$dismissView$1$1 tooltipManager$dismissView$1$1 = new TooltipManager$dismissView$1$1();
            tooltipManager$dismissView$1$1.this$0 = tooltipManager;
            VarHandle.storeStoreFence();
            viewRequireViewById.setOnClickListener(tooltipManager$dismissView$1$1);
            View viewRequireViewById2 = viewGroup2.requireViewById(R.id.arrow);
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.colorAccent, typedValue, true);
            int color = context.getResources().getColor(typedValue.resourceId, context.getTheme());
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.recents_onboarding_toast_arrow_corner_radius);
            ViewGroup.LayoutParams layoutParams = viewRequireViewById2.getLayoutParams();
            float f = layoutParams.width;
            float f2 = layoutParams.height;
            int i2 = TriangleShape.$r8$clinit;
            Path path = new Path();
            path.moveTo(0.0f, f2);
            path.lineTo(f, f2);
            path.lineTo(f / 2.0f, 0.0f);
            path.close();
            ShapeDrawable shapeDrawable = new ShapeDrawable(new TriangleShape(path, f, f2));
            Paint paint = shapeDrawable.getPaint();
            paint.setColor(color);
            paint.setPathEffect(new CornerPathEffect(dimensionPixelSize));
            viewRequireViewById2.setBackground(shapeDrawable);
            VarHandle.storeStoreFence();
            this.mTooltipManager = tooltipManager;
            addContentView(viewGroup2, new FrameLayout.LayoutParams(-2, -2, 51));
        }
        ManagementPageIndicator managementPageIndicator = (ManagementPageIndicator) requireViewById(R.id.structure_page_indicator);
        ControlsFavoritingActivity$$ExternalSyntheticLambda0 controlsFavoritingActivity$$ExternalSyntheticLambda0 = new ControlsFavoritingActivity$$ExternalSyntheticLambda0();
        controlsFavoritingActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        managementPageIndicator.visibilityListener = controlsFavoritingActivity$$ExternalSyntheticLambda0;
        this.pageIndicator = managementPageIndicator;
        CharSequence text = this.structureExtra;
        if (text == null && (text = this.appName) == null) {
            text = getResources().getText(R.string.controls_favorite_default_title);
        }
        TextView textView2 = (TextView) requireViewById(R.id.title);
        textView2.setText(text);
        this.titleView = textView2;
        TextView textView3 = (TextView) requireViewById(R.id.subtitle);
        textView3.setText(textView3.getResources().getText(R.string.controls_favorite_subtitle));
        this.subtitleView = textView3;
        ViewPager2 viewPager2 = (ViewPager2) requireViewById(R.id.structure_pager);
        this.structurePager = viewPager2;
        ViewPager2 viewPager22 = viewPager2 != null ? viewPager2 : null;
        ControlsFavoritingActivity$bindViews$5 controlsFavoritingActivity$bindViews$5 = new ControlsFavoritingActivity$bindViews$5(i);
        controlsFavoritingActivity$bindViews$5.this$0 = this;
        VarHandle.storeStoreFence();
        viewPager22.mExternalPageChangeCallbacks.mCallbacks.add(controlsFavoritingActivity$bindViews$5);
        Button button = (Button) requireViewById(R.id.rearrange);
        button.setText(this.openSource == 2 ? getString(R.string.controls_favorite_back_to_editing) : getString(R.string.controls_favorite_rearrange_button));
        button.setEnabled(false);
        button.setVisibility(0);
        ControlsFavoritingActivity$bindButtons$1$1 controlsFavoritingActivity$bindButtons$1$1 = new ControlsFavoritingActivity$bindButtons$1$1();
        controlsFavoritingActivity$bindButtons$1$1.this$0 = this;
        controlsFavoritingActivity$bindButtons$1$1.$this_apply = button;
        VarHandle.storeStoreFence();
        button.setOnClickListener(controlsFavoritingActivity$bindButtons$1$1);
        this.rearrangeButton = button;
        View viewRequireViewById3 = requireViewById(R.id.done);
        Button button2 = (Button) viewRequireViewById3;
        button2.setEnabled(false);
        ControlsFavoritingActivity$bindButtons$2$1 controlsFavoritingActivity$bindButtons$2$1 = new ControlsFavoritingActivity$bindButtons$2$1();
        controlsFavoritingActivity$bindButtons$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(controlsFavoritingActivity$bindButtons$2$1);
        this.doneButton = viewRequireViewById3;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Runnable runnable = this.cancelLoadRunnable;
        if (runnable != null) {
            runnable.run();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        TooltipManager tooltipManager = this.mTooltipManager;
        if (tooltipManager != null) {
            tooltipManager.hide(false);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        Object next;
        String packageName;
        ServiceInfo serviceInfo;
        ApplicationInfo applicationInfo;
        super.onResume();
        if (this.isPagerLoaded) {
            return;
        }
        UserTracker userTracker = this.userTracker;
        ViewPager2 viewPager2 = this.structurePager;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        viewPager2.setAlpha(0.0f);
        ManagementPageIndicator managementPageIndicator = this.pageIndicator;
        if (managementPageIndicator == null) {
            managementPageIndicator = null;
        }
        managementPageIndicator.setAlpha(0.0f);
        Iterator it = ((ControlsListingControllerImpl) this.controlsListingController).getCurrentServices().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((ControlsServiceInfo) next).componentName, this.component)) {
                    break;
                }
            }
        }
        ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) next;
        int i = (controlsServiceInfo == null || (serviceInfo = controlsServiceInfo.serviceInfo) == null || (applicationInfo = serviceInfo.applicationInfo) == null) ? -1 : applicationInfo.uid;
        ComponentName componentName = getComponentName();
        if (componentName == null || (packageName = componentName.getPackageName()) == null) {
            packageName = "";
        }
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        SafeIconLoader safeIconLoaderCreate = this.safeIconLoaderFactory.create(i, packageName, userTrackerImpl.getUserId());
        ViewPager2 viewPager22 = this.structurePager;
        if (viewPager22 == null) {
            viewPager22 = null;
        }
        viewPager22.setAdapter(new StructureAdapter(EmptyList.INSTANCE, userTrackerImpl.getUserId(), safeIconLoaderCreate));
        ControlsFavoritingActivity$bindViews$5 controlsFavoritingActivity$bindViews$5 = new ControlsFavoritingActivity$bindViews$5(1);
        controlsFavoritingActivity$bindViews$5.this$0 = this;
        VarHandle.storeStoreFence();
        viewPager22.mExternalPageChangeCallbacks.mCallbacks.add(controlsFavoritingActivity$bindViews$5);
        ComponentName componentName2 = this.component;
        if (componentName2 != null) {
            TextView textView = this.statusText;
            (textView != null ? textView : null).setText(getResources().getText(android.R.string.lockscreen_access_pattern_cell_added));
            CharSequence text = getResources().getText(R.string.controls_favorite_other_zone_header);
            ControlsFavoritingActivity$loadControls$1$1 controlsFavoritingActivity$loadControls$1$1 = new ControlsFavoritingActivity$loadControls$1$1();
            controlsFavoritingActivity$loadControls$1$1.this$0 = this;
            controlsFavoritingActivity$loadControls$1$1.$componentName = componentName2;
            controlsFavoritingActivity$loadControls$1$1.$emptyZoneString = text;
            VarHandle.storeStoreFence();
            ControlsFavoritingActivity$loadControls$1$2 controlsFavoritingActivity$loadControls$1$2 = new ControlsFavoritingActivity$loadControls$1$2();
            controlsFavoritingActivity$loadControls$1$2.this$0 = this;
            VarHandle.storeStoreFence();
            this.controller.loadForComponent(componentName2, controlsFavoritingActivity$loadControls$1$1, controlsFavoritingActivity$loadControls$1$2);
        }
        this.isPagerLoaded = true;
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        ((UserTrackerImpl) this.userTracker).addCallback(this.userTrackerCallback, this.executor);
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.mOnBackInvokedCallback);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        ((UserTrackerImpl) this.userTracker).removeCallback(this.userTrackerCallback);
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mOnBackInvokedCallback);
    }

    @Override // com.android.systemui.controls.management.ControlsManagementActivity
    public final Activity getActivity() {
        return this;
    }
}
