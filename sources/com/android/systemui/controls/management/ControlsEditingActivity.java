package com.android.systemui.controls.management;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.CustomIconCache;
import com.android.systemui.controls.controller.ControlInfo;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.utils.SafeIconLoader;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ControlsEditingActivity extends ComponentActivity implements ControlsManagementActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public ComponentName component;
    public final ControlsControllerImpl controller;
    public final ControlsListingController controlsListingController;
    public final CustomIconCache customIconCache;
    public final ControlsEditingActivity$favoritesModelCallback$1 favoritesModelCallback;
    public boolean isFromFavoriting;
    public final ControlsEditingActivity$mOnBackInvokedCallback$1 mOnBackInvokedCallback;
    public final Executor mainExecutor;
    public FavoritesModel model;
    public final SafeIconLoader.Factory safeIconLoaderFactory;
    public View saveButton;
    public CharSequence structure;
    public TextView subtitle;
    public final UserTracker userTracker;
    public final UserTracker.Callback userTrackerCallback;

    /* JADX INFO: renamed from: com.android.systemui.controls.management.ControlsEditingActivity$animateExitAndFinish$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ControlsEditingActivity this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.finish();
        }
    }

    public ControlsEditingActivity(Executor executor, ControlsControllerImpl controlsControllerImpl, UserTracker userTracker, CustomIconCache customIconCache, ControlsListingController controlsListingController, SafeIconLoader.Factory factory) {
        this.mainExecutor = executor;
        this.controller = controlsControllerImpl;
        this.userTracker = userTracker;
        this.customIconCache = customIconCache;
        this.controlsListingController = controlsListingController;
        this.safeIconLoaderFactory = factory;
        ControlsEditingActivity$userTrackerCallback$1 controlsEditingActivity$userTrackerCallback$1 = new ControlsEditingActivity$userTrackerCallback$1();
        controlsEditingActivity$userTrackerCallback$1.this$0 = this;
        controlsEditingActivity$userTrackerCallback$1.startingUser = controlsControllerImpl.currentUser.getIdentifier();
        VarHandle.storeStoreFence();
        this.userTrackerCallback = controlsEditingActivity$userTrackerCallback$1;
        ControlsEditingActivity$mOnBackInvokedCallback$1 controlsEditingActivity$mOnBackInvokedCallback$1 = new ControlsEditingActivity$mOnBackInvokedCallback$1();
        controlsEditingActivity$mOnBackInvokedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnBackInvokedCallback = controlsEditingActivity$mOnBackInvokedCallback$1;
        ControlsEditingActivity$favoritesModelCallback$1 controlsEditingActivity$favoritesModelCallback$1 = new ControlsEditingActivity$favoritesModelCallback$1();
        controlsEditingActivity$favoritesModelCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.favoritesModelCallback = controlsEditingActivity$favoritesModelCallback$1;
    }

    public final void animateExitAndFinish() {
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.controls_management_root);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ControlsAnimations.exitAnimation(viewGroup, anonymousClass1).start();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        animateExitAndFinish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ComponentName componentName = (ComponentName) getIntent().getParcelableExtra("android.intent.extra.COMPONENT_NAME");
        if (componentName != null) {
            this.component = componentName;
        } else {
            finish();
        }
        this.isFromFavoriting = getIntent().getBooleanExtra("extra_from_favoriting", false);
        CharSequence charSequenceExtra = getIntent().getCharSequenceExtra("extra_structure");
        if (charSequenceExtra != null) {
            this.structure = charSequenceExtra;
        } else {
            finish();
        }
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
        viewStub.setLayoutResource(R.layout.controls_management_editing);
        viewStub.inflate();
        TextView textView = (TextView) requireViewById(R.id.title);
        CharSequence charSequence = this.structure;
        if (charSequence == null) {
            charSequence = null;
        }
        textView.setText(charSequence);
        CharSequence charSequence2 = this.structure;
        setTitle(charSequence2 != null ? charSequence2 : null);
        TextView textView2 = (TextView) requireViewById(R.id.subtitle);
        textView2.setText(R.string.controls_favorite_rearrange);
        this.subtitle = textView2;
        Button button = (Button) requireViewById(R.id.addControls);
        button.setEnabled(true);
        button.setVisibility(0);
        ControlsEditingActivity$bindButtons$1$1 controlsEditingActivity$bindButtons$1$1 = new ControlsEditingActivity$bindButtons$1$1();
        controlsEditingActivity$bindButtons$1$1.this$0 = this;
        controlsEditingActivity$bindButtons$1$1.$this_apply = button;
        VarHandle.storeStoreFence();
        button.setOnClickListener(controlsEditingActivity$bindButtons$1$1);
        View viewRequireViewById = requireViewById(R.id.done);
        Button button2 = (Button) viewRequireViewById;
        button2.setEnabled(this.isFromFavoriting);
        button2.setText(R.string.save);
        ControlsEditingActivity$bindButtons$2$1 controlsEditingActivity$bindButtons$2$1 = new ControlsEditingActivity$bindButtons$2$1();
        controlsEditingActivity$bindButtons$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(controlsEditingActivity$bindButtons$2$1);
        this.saveButton = viewRequireViewById;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        ((UserTrackerImpl) this.userTracker).removeCallback(this.userTrackerCallback);
        super.onDestroy();
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [com.android.systemui.controls.management.FavoritesModel$itemTouchHelperCallback$1] */
    @Override // android.app.Activity
    public final void onStart() {
        Object next;
        Iterable<ControlInfo> iterable;
        Object next2;
        int i;
        ServiceInfo serviceInfo;
        ApplicationInfo applicationInfo;
        super.onStart();
        UserTracker userTracker = this.userTracker;
        ComponentName componentName = this.component;
        if (componentName == null) {
            componentName = null;
        }
        CharSequence charSequence = this.structure;
        if (charSequence == null) {
            charSequence = null;
        }
        this.controller.getClass();
        Map map = Favorites.favMap;
        StructureInfo structureInfo = new StructureInfo(componentName, charSequence, EmptyList.INSTANCE);
        Iterator it = Favorites.getStructuresForComponent(componentName).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((StructureInfo) next).structure, structureInfo.structure)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        StructureInfo structureInfo2 = (StructureInfo) next;
        if (structureInfo2 == null || (iterable = structureInfo2.controls) == null) {
            iterable = EmptyList.INSTANCE;
        }
        ComponentName componentName2 = this.component;
        if (componentName2 == null) {
            componentName2 = null;
        }
        ControlsEditingActivity$favoritesModelCallback$1 controlsEditingActivity$favoritesModelCallback$1 = this.favoritesModelCallback;
        final FavoritesModel favoritesModel = new FavoritesModel();
        favoritesModel.customIconCache = this.customIconCache;
        favoritesModel.componentName = componentName2;
        favoritesModel.favoritesModelCallback = controlsEditingActivity$favoritesModelCallback$1;
        FavoritesModel$moveHelper$1 favoritesModel$moveHelper$1 = new FavoritesModel$moveHelper$1();
        favoritesModel$moveHelper$1.this$0 = favoritesModel;
        VarHandle.storeStoreFence();
        favoritesModel.moveHelper = favoritesModel$moveHelper$1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (ControlInfo controlInfo : iterable) {
            ComponentName componentName3 = favoritesModel.componentName;
            FavoritesModel$elements$1$1 favoritesModel$elements$1$1 = new FavoritesModel$elements$1$1(2, favoritesModel.customIconCache, CustomIconCache.class, "retrieve", "retrieve(Landroid/content/ComponentName;Ljava/lang/String;)Landroid/graphics/drawable/Icon;", 0);
            ControlInfoWrapper controlInfoWrapper = new ControlInfoWrapper();
            controlInfoWrapper.component = componentName3;
            controlInfoWrapper.controlInfo = controlInfo;
            controlInfoWrapper.favorite = true;
            int i2 = ControlInfoWrapper$customIconGetter$1.$r8$clinit;
            controlInfoWrapper.customIconGetter = favoritesModel$elements$1$1;
            VarHandle.storeStoreFence();
            arrayList.add(controlInfoWrapper);
        }
        DividerWrapper dividerWrapper = new DividerWrapper();
        dividerWrapper.showNone = false;
        dividerWrapper.showDivider = false;
        List listPlus = CollectionsKt.plus(arrayList, dividerWrapper);
        favoritesModel.elements = listPlus;
        favoritesModel.dividerPosition = ((ArrayList) listPlus).size() - 1;
        favoritesModel.itemTouchHelperCallback = new ItemTouchHelper.Callback() { // from class: com.android.systemui.controls.management.FavoritesModel$itemTouchHelperCallback$1
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean canDropOver(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
                return viewHolder2.getBindingAdapterPosition() < favoritesModel.dividerPosition;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView.ViewHolder viewHolder) {
                return viewHolder.getBindingAdapterPosition() < favoritesModel.dividerPosition ? ItemTouchHelper.Callback.makeMovementFlags(15) : ItemTouchHelper.Callback.makeMovementFlags(0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
                favoritesModel.onMoveItemInternal(viewHolder.getBindingAdapterPosition(), viewHolder2.getBindingAdapterPosition());
                return true;
            }
        };
        VarHandle.storeStoreFence();
        this.model = favoritesModel;
        float f = getResources().getFloat(R.dimen.control_card_elevation);
        RecyclerView recyclerView = (RecyclerView) requireViewById(R.id.list);
        recyclerView.setAlpha(0.0f);
        Iterator it2 = ((ControlsListingControllerImpl) this.controlsListingController).getCurrentServices().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            ComponentName componentName4 = ((ControlsServiceInfo) next2).componentName;
            ComponentName componentName5 = this.component;
            if (componentName5 == null) {
                componentName5 = null;
            }
            if (Intrinsics.areEqual(componentName4, componentName5)) {
                break;
            }
        }
        ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) next2;
        int i3 = (controlsServiceInfo == null || (serviceInfo = controlsServiceInfo.serviceInfo) == null || (applicationInfo = serviceInfo.applicationInfo) == null) ? -1 : applicationInfo.uid;
        ComponentName componentName6 = this.component;
        if (componentName6 == null) {
            componentName6 = null;
        }
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        final ControlAdapter controlAdapter = new ControlAdapter(f, userTrackerImpl.getUserId(), this.safeIconLoaderFactory.create(i3, componentName6.getPackageName(), userTrackerImpl.getUserId()));
        ControlsEditingActivity$setUpList$adapter$1$1 controlsEditingActivity$setUpList$adapter$1$1 = new ControlsEditingActivity$setUpList$adapter$1$1();
        controlsEditingActivity$setUpList$adapter$1$1.$recyclerView = recyclerView;
        VarHandle.storeStoreFence();
        controlAdapter.mObservable.registerObserver(controlsEditingActivity$setUpList$adapter$1$1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.controls_card_margin);
        MarginItemDecorator marginItemDecorator = new MarginItemDecorator(dimensionPixelSize, dimensionPixelSize);
        Resources resources = getResources();
        final int integer = resources.getInteger(R.integer.controls_max_columns);
        int integer2 = resources.getInteger(R.integer.controls_max_columns_adjust_below_width_dp);
        TypedValue typedValue = new TypedValue();
        resources.getValue(R.dimen.controls_max_columns_adjust_above_font_scale, typedValue, true);
        float f2 = typedValue.getFloat();
        Configuration configuration = resources.getConfiguration();
        if (configuration.orientation == 1 && (i = configuration.screenWidthDp) != 0 && i <= integer2 && configuration.fontScale >= f2) {
            integer--;
        }
        recyclerView.setAdapter(controlAdapter);
        recyclerView.getContext();
        ControlsEditingActivity$setUpList$1$1 controlsEditingActivity$setUpList$1$1 = new ControlsEditingActivity$setUpList$1$1(integer);
        controlsEditingActivity$setUpList$1$1.mSpanSizeLookup = new GridLayoutManager.SpanSizeLookup() { // from class: com.android.systemui.controls.management.ControlsEditingActivity$setUpList$1$2$1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i4) {
                ControlAdapter controlAdapter2 = controlAdapter;
                if (controlAdapter2 == null || controlAdapter2.getItemViewType(i4) != 1) {
                    return integer;
                }
                return 1;
            }
        };
        recyclerView.setLayoutManager(controlsEditingActivity$setUpList$1$1);
        recyclerView.addItemDecoration(marginItemDecorator);
        FavoritesModel favoritesModel2 = this.model;
        if (favoritesModel2 == null) {
            favoritesModel2 = null;
        }
        controlAdapter.model = favoritesModel2;
        controlAdapter.notifyDataSetChanged();
        FavoritesModel favoritesModel3 = this.model;
        (favoritesModel3 == null ? null : favoritesModel3).adapter = controlAdapter;
        new ItemTouchHelper((favoritesModel3 != null ? favoritesModel3 : null).itemTouchHelperCallback).attachToRecyclerView(recyclerView);
        userTrackerImpl.addCallback(this.userTrackerCallback, this.mainExecutor);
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
