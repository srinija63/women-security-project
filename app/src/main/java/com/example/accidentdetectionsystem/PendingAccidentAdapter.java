package com.example.accidentdetectionsystem;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;


public class PendingAccidentAdapter extends RecyclerView.Adapter<PendingAccidentAdapter.ItemViewHolder> {

    private ArrayList<HashMap> mItemList;
    private Context mcontext;
    private String user;
    String status;

    public PendingAccidentAdapter(@NonNull ArrayList<HashMap> ItemList, Context context, String user) {
        this.mItemList = ItemList;
        this.user = user;
        this.mcontext = context;
    }


    //This method will filter the list
    //here we are passing the filtered data
    //and assigning it to the list with notifydatasetchanged method
    public void filterList(ArrayList<HashMap> ItemList) {
        this.mItemList = ItemList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.pending_accident_item, parent, false);
        return new ItemViewHolder(view);
    }


    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onBindViewHolder(@NonNull final ItemViewHolder holder, int position) {


        final HashMap request = mItemList.get(position);
        holder.txt_request_id.setText("# " + String.valueOf(request.get("key")));
        holder.txt_request_status.setText(request.get("status").toString());
        holder.txt_driver_name.setText("Person: " + request.get("name") + " (" + request.get("blood group") + " ), " + request.get("phone"));
        holder.txt_driver_emerg_cnts.setText("Emrg: " + request.get("help phone1") + ", " + request.get("help phone2") + ", " + request.get("help phone3"));
        holder.txt_driver_address.setText("Add: " + request.get("city") + ", " + request.get("land mark") + ", " + request.get("pin code"));
        TextView txt_request_finished = holder.itemView.findViewById(R.id.update);


        status = "Safe";
        if (holder.userSession.getFirstName().toLowerCase(Locale.ROOT).contains("hospital")) {
            txt_request_finished.setText("Safe");
            status = "Safe";
        } else if (holder.userSession.getFirstName().toLowerCase(Locale.ROOT).contains("police")) {
            txt_request_finished.setText("Safe");
            status = "Safe";
        } else if (holder.userSession.getFirstName().toLowerCase(Locale.ROOT).contains("ambulance")) {
            txt_request_finished.setText("Safe");
            status = "Safe";
        }


        txt_request_finished.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(v.getContext())
                        .setTitle("Task Done..? ")
                        .setMessage("Do you want to update status?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int whichButton) {

                                HashMap<String, Object> update = new HashMap<>();
                                update.put("status", status);
//                                update.put("reward", amount);
                                FirebaseDatabase.getInstance().getReference().child("Accidents").child(String.valueOf(request.get("key"))).updateChildren(update);
                                Toast.makeText(mcontext, "Updated Successfully", Toast.LENGTH_SHORT).show();

                            }
                        })
                        .setNegativeButton(android.R.string.no, null).show();
            }
        });

        holder.itemView.findViewById(R.id.direction).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mcontext.startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse(request.get("gpsLink").toString())).setFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
            }
        });


        if (holder.userSession.getLastName().equalsIgnoreCase("recentAccident") == false) {
            holder.itemView.findViewById(R.id.bottom_rel).setVisibility(View.GONE);
        }

    }


    @Override
    public int getItemCount() {
        return mItemList.size();
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder {
        private ImageView img_problem;
        private UserSession userSession;
        private TextView txt_request_id, txt_driver_emerg_cnts, txt_driver_name, txt_driver_address, txt_cost, txt_driver_info, txt_request_status, txt_request_date, txt_request_finished, txt_request_direction, txt_problem, txt_cancel_request, txt_update_status;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);

            userSession = new UserSession(mcontext);
            txt_request_id = itemView.findViewById(R.id.mech_req_id);
            txt_request_date = itemView.findViewById(R.id.mech_req_date);
            txt_update_status = itemView.findViewById(R.id.update);
            txt_request_status = itemView.findViewById(R.id.mech_req_status);
            txt_request_direction = itemView.findViewById(R.id.direction);
            txt_driver_name = itemView.findViewById(R.id.mech_driver_name);
            txt_driver_emerg_cnts = itemView.findViewById(R.id.txt_cost);
            txt_driver_address = itemView.findViewById(R.id.txt_other);

        }
    }
}
