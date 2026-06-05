package com.example.coffeshopgroup3;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.coffeshopgroup3.Order;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class ViewOrdersActivity extends AppCompatActivity {

    private ListView lvOrders;
    private List<Order> orderList;
    private DatabaseReference ordersDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_orders);

        lvOrders = findViewById(R.id.lvOrders);
        orderList = new ArrayList<>();
        ordersDB = FirebaseDatabase.getInstance().getReference("Orders");

        loadOrdersFromFirebase();
    }

    private void loadOrdersFromFirebase() {
        ordersDB.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                orderList.clear();
                if (!snapshot.exists()) {
                    Toast.makeText(ViewOrdersActivity.this, "📭 No orders found yet!", Toast.LENGTH_SHORT).show();
                    return;
                }
                for (DataSnapshot data : snapshot.getChildren()) {
                    Order order = data.getValue(Order.class);
                    if (order != null) {
                        orderList.add(order);
                    }
                }
                lvOrders.setAdapter(new OrderAdapter());
                Toast.makeText(ViewOrdersActivity.this, "✅ Loaded " + orderList.size() + " orders", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ViewOrdersActivity.this, "❌ Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    class OrderAdapter extends BaseAdapter {
        @Override public int getCount() { return orderList.size(); }
        @Override public Object getItem(int position) { return orderList.get(position); }
        @Override public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getApplicationContext()).inflate(R.layout.order_item, parent, false);
            }
            Order order = orderList.get(position);
            TextView tvDetails = convertView.findViewById(R.id.tvOrderDetails);
            tvDetails.setText(
                    "☕ Type: " + order.getCoffeeType() +
                            "\n🔢 Quantity: " + order.getQuantity() +
                            "\n🍞 Toppings: " + order.getToppings()
            );
            return convertView;
        }
    }
}