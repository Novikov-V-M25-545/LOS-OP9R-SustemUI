package com.android.systemui.controls.management;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.management.ControlsProviderSelectorActivity;
import com.android.systemui.util.PluralMessageFormaterKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppAdapter extends RecyclerView.Adapter {
    public Set authorizedPanels;
    public FavoritesRenderer favoritesRenderer;
    public LayoutInflater layoutInflater;
    public List listOfServices;
    public Function1 onAppSelected;
    public Resources resources;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Holder extends RecyclerView.ViewHolder {
        public FavoritesRenderer favRenderer;
        public TextView favorites;
        public ImageView icon;
        public TextView title;
        public View view;
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.management.AppAdapter$onBindViewHolder$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ int $index;
        public /* synthetic */ AppAdapter this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AppAdapter appAdapter = this.this$0;
            appAdapter.onAppSelected.invoke(appAdapter.listOfServices.get(this.$index));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.listOfServices.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Holder holder = (Holder) viewHolder;
        ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) this.listOfServices.get(i);
        holder.icon.setImageDrawable(controlsServiceInfo.loadIcon());
        holder.title.setText(controlsServiceInfo.loadLabel());
        String strIcuMessageFormat = null;
        if (controlsServiceInfo.panelActivity == null) {
            FavoritesRenderer favoritesRenderer = holder.favRenderer;
            int iIntValue = ((Number) ((ControlsProviderSelectorActivity.AnonymousClass2) favoritesRenderer.favoriteFunction).invoke(controlsServiceInfo.componentName)).intValue();
            if (iIntValue != 0) {
                strIcuMessageFormat = PluralMessageFormaterKt.icuMessageFormat(favoritesRenderer.resources, R.string.controls_number_of_favorites, iIntValue);
            }
        }
        holder.favorites.setText(strIcuMessageFormat);
        holder.favorites.setVisibility(strIcuMessageFormat == null ? 8 : 0);
        View view = holder.view;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$index = i;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
        View viewInflate = this.layoutInflater.inflate(R.layout.controls_app_item, viewGroup, false);
        FavoritesRenderer favoritesRenderer = this.favoritesRenderer;
        Holder holder = new Holder(viewInflate);
        holder.favRenderer = favoritesRenderer;
        holder.view = viewInflate;
        holder.icon = (ImageView) viewInflate.requireViewById(android.R.id.icon);
        holder.title = (TextView) viewInflate.requireViewById(android.R.id.title);
        holder.favorites = (TextView) viewInflate.requireViewById(R.id.favorites);
        VarHandle.storeStoreFence();
        return holder;
    }
}
