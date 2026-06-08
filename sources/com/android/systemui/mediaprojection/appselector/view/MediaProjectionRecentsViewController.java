package com.android.systemui.mediaprojection.appselector.view;

import android.app.IActivityTaskManager;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorResultHandler;
import com.android.systemui.mediaprojection.appselector.view.RecentTasksAdapter;
import com.android.systemui.mediaprojection.appselector.view.TaskPreviewSizeProvider;
import com.android.wm.shell.R;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionRecentsViewController implements RecentTasksAdapter.RecentTaskClickListener, TaskPreviewSizeProvider.TaskPreviewSizeListener {
    public IActivityTaskManager activityTaskManager;
    public List lastBoundData;
    public DaggerReferenceGlobalRootComponent.MediaProjectionAppSelectorComponentImpl.SwitchingProvider.AnonymousClass1 recentTasksAdapterFactory;
    public MediaProjectionAppSelectorResultHandler resultHandler;
    public Optional splitScreen;
    public TaskPreviewSizeProvider taskViewSizeProvider;
    public Views views;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Views {
        public View progress;
        public View recentsContainer;
        public RecyclerView recycler;
        public ViewGroup root;
    }

    public final void bind(List list) {
        Views views = this.views;
        if (views != null) {
            RecyclerView recyclerView = views.recycler;
            if (list.isEmpty()) {
                views.root.setVisibility(8);
                return;
            }
            views.progress.setVisibility(8);
            recyclerView.setVisibility(0);
            views.root.setVisibility(0);
            recyclerView.setAdapter(this.recentTasksAdapterFactory.create(list, this));
        }
        this.lastBoundData = list;
    }

    @Override // com.android.systemui.mediaprojection.appselector.view.TaskPreviewSizeProvider.TaskPreviewSizeListener
    public final void onTaskSizeChanged() {
        Views views = this.views;
        if (views != null) {
            setTaskHeightSize(views.recentsContainer);
        }
    }

    public final void setTaskHeightSize(View view) {
        int dimensionPixelSize = (view.getContext().getResources().getDimensionPixelSize(R.dimen.media_projection_app_selector_task_icon_margin) * 2) + view.getContext().getResources().getDimensionPixelSize(R.dimen.media_projection_app_selector_task_icon_size) + this.taskViewSizeProvider.size.height();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = dimensionPixelSize;
        view.setLayoutParams(layoutParams);
    }
}
