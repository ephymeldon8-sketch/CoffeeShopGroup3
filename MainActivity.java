//package com.example.coffeeshopapp;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//import android.widget.CheckBox;
//import android.widget.EditText;
//import android.widget.TextView;
//import android.widget.Toast;
//import androidx.appcompat.app.AppCompatActivity;
//import com.google.firebase.database.DatabaseReference;
//import com.google.firebase.database.FirebaseDatabase;
//import java.util.ArrayList;
//import java.util.List;
//
//public class MainActivity extends AppCompatActivity {
//
//    private EditText etCoffeeType;
//    private TextView tvQuantity;
//    private Button btnMinus, btnPlus, btnPlaceOrder, btnViewOrders;
//    private CheckBox cbChapati, cbMandazi, cbBread, cbGitheri;
//    private int quantity = 2;
//    private DatabaseReference ordersDB;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_main);
//
//        // Firebase reference
//        ordersDB = FirebaseDatabase.getInstance().getReference("Orders");
//
//        // Link views
//        etCoffeeType = findViewById(R.id.etCoffeeType;
//        tvQuantity = findViewById(R.id.tvQuantity);
//        btnMinus = findViewById(R.id.btnMinus);
//        btnPlus = findViewById(R.id.btnPlus);
//        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);
//        btnViewOrders = findViewById(R.id.btnViewOrders);
//
//        cbChapati = findViewById(R.id.cbChapati);
//        cbMandazi = findViewById(R.id.cbMandazi);
//        cbBread = findViewById(R.id.cbBread);
//        cbGitheri = findViewById(R.id.cbGitheri);
//
//        // Quantity controls
//        btnMinus.setOnClickListener(v -> {
//            if (quantity > 1) {
//                quantity--;
//                tvQuantity.setText(String.valueOf(quantity));
//            }
//        });
//
//        btnPlus.setOnClickListener(v -> {
//            quantity++;
//            tvQuantity.setText(String.valueOf(quantity));
//        });
//
//        // Place Order → NOW WITH CLEAR FEEDBACK
//        btnPlaceOrder.setOnClickListener(v -> saveOrderToFirebase());
//
//        // View Orders
//        btnViewOrders.setOnClickListener(v -> startActivity(new Intent(this, ViewOrdersActivity.class)));
//    }
//
//    private void saveOrderToFirebase() {
//        String coffeeType = etCoffeeType.getText().toString().trim();
//        if (coffeeType.isEmpty()) coffeeType = "Standard Coffee";
//
//        List<String> toppings = new ArrayList<>();
//        if (cbChapati.isChecked()) toppings.add("Chapati");
//        if (cbMandazi.isChecked()) toppings.add("Mandazi");
//        if (cbBread.isChecked()) toppings.add("Bread");
//        if (cbGitheri.isChecked()) toppings.add("Githeri");
//
//        String toppingsText = toppings.isEmpty() ? "None" : String.join(", ", toppings);
//
//        // Create order object
//        Order newOrder = new Order(coffeeType, quantity, toppingsText);
//
//        // Save to Firebase
//        String orderId = ordersDB.push().getKey();
//        if (orderId != null) {
//            ordersDB.child(orderId).setValue(newOrder)
//                    .addOnSuccessListener(aVoid -> {
//                        Toast.makeText(MainActivity.this, "✅ ORDER SAVED SUCCESSFULLY!", Toast.LENGTH_LONG).show();
//                        // Clear input
//                        etCoffeeType.setText("");
//                    })
//                    .addOnFailureListener(e ->
//                            Toast.makeText(MainActivity.this, "❌ ERROR: " + e.getMessage(), Toast.LENGTH_LONG).show()
//                    );
//        }
//    }
//}
package com.example.coffeshopgroup3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etCoffeeType;
    private TextView tvQuantity;
    private Button btnMinus, btnPlus, btnPlaceOrder, btnViewOrders;
    private CheckBox cbChapati, cbMandazi, cbBread, cbGitheri;
    private int quantity = 2;
    private DatabaseReference ordersDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ordersDB = FirebaseDatabase.getInstance().getReference("Orders");

        etCoffeeType = findViewById(R.id.etCoffeeType);
        tvQuantity = findViewById(R.id.tvQuantity);
        btnMinus = findViewById(R.id.btnMinus);
        btnPlus = findViewById(R.id.btnPlus);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);
        btnViewOrders = findViewById(R.id.btnViewOrders);

        cbChapati = findViewById(R.id.cbChapati);
        cbMandazi = findViewById(R.id.cbMandazi);
        cbBread = findViewById(R.id.cbBread);
        cbGitheri = findViewById(R.id.cbGitheri);

        btnMinus.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                tvQuantity.setText(String.valueOf(quantity));
            }
        });

        btnPlus.setOnClickListener(v -> {
            quantity++;
            tvQuantity.setText(String.valueOf(quantity));
        });

        btnPlaceOrder.setOnClickListener(v -> saveOrder());
        btnViewOrders.setOnClickListener(v -> startActivity(new Intent(this, ViewOrdersActivity.class)));
    }

    private void saveOrder() {
        String type = etCoffeeType.getText().toString().trim();
        if (type.isEmpty()) type = "Standard Coffee"; // ✅ Default if empty — NO ALERT

        List<String> toppings = new ArrayList<>();
        if (cbChapati.isChecked()) toppings.add("Chapati");
        if (cbMandazi.isChecked()) toppings.add("Mandazi");
        if (cbBread.isChecked()) toppings.add("Bread");
        if (cbGitheri.isChecked()) toppings.add("Githeri");

        String toppingsText = toppings.isEmpty() ? "None" : String.join(", ", toppings);
        Order order = new Order(type, quantity, toppingsText);

        String id = ordersDB.push().getKey();
        if (id != null) {
            ordersDB.child(id).setValue(order)
                    .addOnSuccessListener(aVoid -> Toast.makeText(this, "Order Saved!", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e -> Toast.makeText(this, "Error: "+e.getMessage(), Toast.LENGTH_SHORT).show());
        }
    }
}