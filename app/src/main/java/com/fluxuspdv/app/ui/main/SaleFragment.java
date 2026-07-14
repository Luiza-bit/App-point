package com.fluxuspdv.app.ui.main;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fluxuspdv.app.FluxusPdvApp;
import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.local.AppDatabase;
import com.fluxuspdv.app.data.local.entity.CustomerEntity;
import com.fluxuspdv.app.data.local.entity.ProductEntity;
import com.fluxuspdv.app.data.local.entity.ReceivableEntity;
import com.fluxuspdv.app.data.local.entity.SaleEntity;
import com.fluxuspdv.app.data.local.entity.SaleItemEntity;
import com.fluxuspdv.app.data.prefs.SessionPrefs;
import com.fluxuspdv.app.ui.adapters.CartAdapter;
import com.fluxuspdv.app.ui.adapters.ProductAdapter;
import com.fluxuspdv.app.util.DateUtil;
import com.fluxuspdv.app.util.MoneyUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * Fragment de venda (PDV). Grid de produtos + carrinho com totalização.
 */
public class SaleFragment extends Fragment {

    private RecyclerView recyclerProducts, recyclerCart;
    private EditText editSearch;
    private TextView textCartCount, textCartTotal;
    private Button btnFinish;

    private LinearLayout btnSelectCustomer;
    private TextView textSelectedCustomer, btnClearCustomer;

    private ProductAdapter productAdapter;
    private CartAdapter cartAdapter;

    private final List<ProductEntity> productList = new ArrayList<>();
    private final List<CartAdapter.CartItem> cartItems = new ArrayList<>();

    private CustomerEntity selectedCustomer = null;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_sale, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        editSearch = view.findViewById(R.id.editSearchProduct);
        recyclerProducts = view.findViewById(R.id.recyclerProducts);
        recyclerCart = view.findViewById(R.id.recyclerCart);
        textCartCount = view.findViewById(R.id.textCartCount);
        textCartTotal = view.findViewById(R.id.textCartTotal);
        btnFinish = view.findViewById(R.id.btnFinishSale);

        btnSelectCustomer = view.findViewById(R.id.btnSelectCustomer);
        textSelectedCustomer = view.findViewById(R.id.textSelectedCustomer);
        btnClearCustomer = view.findViewById(R.id.btnClearCustomer);

        // Grid de produtos
        recyclerProducts.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        productAdapter = new ProductAdapter(productList, this::addToCart);
        recyclerProducts.setAdapter(productAdapter);

        // Carrinho
        recyclerCart.setLayoutManager(new LinearLayoutManager(requireContext()));
        cartAdapter = new CartAdapter(cartItems, this::updateCartTotals);
        recyclerCart.setAdapter(cartAdapter);

        // Busca
        editSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                loadProducts(s.toString().trim());
            }
        });

        // Cliente
        btnSelectCustomer.setOnClickListener(v -> showCustomerDialog());
        btnClearCustomer.setOnClickListener(v -> setCustomer(null));

        // Finalizar venda
        btnFinish.setOnClickListener(v -> showPaymentDialog());

        loadProducts("");
    }

    private void loadProducts(String query) {
        new Thread(() -> {
            AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
            String email = FluxusPdvApp.getInstance().getSessionPrefs().getOwnerEmail();
            List<ProductEntity> products;
            if (query.isEmpty()) {
                products = db.productDao().getActiveByOwner(email);
            } else {
                products = db.productDao().searchByName(email, query);
            }
            if (isAdded()) {
                requireActivity().runOnUiThread(() -> {
                    productList.clear();
                    productList.addAll(products);
                    productAdapter.notifyDataSetChanged();
                });
            }
        }).start();
    }

    private void addToCart(ProductEntity product) {
        for (CartAdapter.CartItem item : cartItems) {
            if (item.product.localId == product.localId) {
                item.quantity++;
                cartAdapter.notifyDataSetChanged();
                updateCartTotals();
                return;
            }
        }
        cartItems.add(new CartAdapter.CartItem(product, 1));
        cartAdapter.notifyDataSetChanged();
        updateCartTotals();
    }

    private void updateCartTotals() {
        int totalItems = 0;
        double totalValue = 0;
        for (CartAdapter.CartItem item : cartItems) {
            if (item.quantity <= 0) continue;
            totalItems += item.quantity;
            totalValue += item.product.price * item.quantity;
        }
        cartItems.removeIf(i -> i.quantity <= 0);
        cartAdapter.notifyDataSetChanged();

        textCartCount.setText(totalItems + " itens");
        textCartTotal.setText(MoneyUtil.format(totalValue));
        btnFinish.setEnabled(totalItems > 0);
    }

    private void showCustomerDialog() {
        new Thread(() -> {
            AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
            String email = FluxusPdvApp.getInstance().getSessionPrefs().getOwnerEmail();
            List<CustomerEntity> customers = db.customerDao().getActiveByOwner(email);

            if (isAdded()) {
                requireActivity().runOnUiThread(() -> {
                    if (customers.isEmpty()) {
                        Toast.makeText(requireContext(), "Nenhum cliente cadastrado", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    String[] names = new String[customers.size()];
                    for (int i = 0; i < customers.size(); i++) names[i] = customers.get(i).name;

                    new AlertDialog.Builder(requireContext(), R.style.FluxusDialog)
                            .setTitle(R.string.sale_select_customer)
                            .setItems(names, (dialog, which) -> {
                                setCustomer(customers.get(which));
                            })
                            .setNegativeButton(R.string.cancel, null)
                            .show();
                });
            }
        }).start();
    }

    private void setCustomer(CustomerEntity c) {
        this.selectedCustomer = c;
        if (c != null) {
            textSelectedCustomer.setText(c.name);
            btnClearCustomer.setVisibility(View.VISIBLE);
        } else {
            textSelectedCustomer.setText(R.string.sale_select_customer);
            btnClearCustomer.setVisibility(View.GONE);
        }
    }

    private void showPaymentDialog() {
        if (cartItems.isEmpty()) return;

        final String[] methods = {"DINHEIRO", "PIX", "CARTAO_DEBITO", "CARTAO_CREDITO", "CREDIARIO"};
        final String[] labels = {"Dinheiro", "Pix", "Cartão Débito", "Cartão Crédito", "Crediário"};

        new AlertDialog.Builder(requireContext(), R.style.FluxusDialog)
                .setTitle(R.string.sale_select_payment)
                .setItems(labels, (dialog, which) -> {
                    String method = methods[which];
                    if ("CREDIARIO".equals(method) && selectedCustomer == null) {
                        Toast.makeText(requireContext(), "Selecione um cliente para vender a prazo", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    finishSale(method);
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void finishSale(String paymentMethod) {
        new Thread(() -> {
            try {
                AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
                SessionPrefs prefs = FluxusPdvApp.getInstance().getSessionPrefs();
                String email = prefs.getOwnerEmail();
                long now = DateUtil.nowMs();

                double subtotal = 0;
                for (CartAdapter.CartItem item : cartItems) {
                    subtotal += item.product.price * item.quantity;
                }

                // Criar venda
                SaleEntity sale = new SaleEntity();
                sale.ownerEmail = email;
                sale.userLocalId = prefs.getCurrentUserLocalId();
                sale.customerLocalId = (selectedCustomer != null) ? selectedCustomer.localId : null;
                sale.paymentMethod = paymentMethod;
                sale.subtotal = subtotal;
                sale.discount = 0;
                sale.total = subtotal;
                sale.status = "CONCLUIDA";
                sale.createdAtMs = now;
                sale.synced = false;

                long saleId = db.saleDao().insert(sale);

                // Criar itens
                for (CartAdapter.CartItem ci : cartItems) {
                    SaleItemEntity item = new SaleItemEntity();
                    item.ownerEmail = email;
                    item.saleLocalId = saleId;
                    item.productLocalId = ci.product.localId;
                    item.productNameSnapshot = ci.product.name;
                    item.unitPriceSnapshot = ci.product.price;
                    item.quantity = ci.quantity;
                    item.totalPrice = ci.product.price * ci.quantity;
                    item.paidQuantity = "CREDIARIO".equals(paymentMethod) ? 0 : ci.quantity;
                    item.synced = false;
                    db.saleItemDao().insert(item);
                }

                // Se for crediário, gerar recebível
                if ("CREDIARIO".equals(paymentMethod) && selectedCustomer != null) {
                    ReceivableEntity r = new ReceivableEntity();
                    r.ownerEmail = email;
                    r.customerLocalId = selectedCustomer.localId;
                    r.saleLocalId = saleId;
                    r.originalAmount = subtotal;
                    r.paidAmount = 0;
                    r.remainingAmount = subtotal;
                    r.status = "PENDENTE_CREDIARIO";
                    r.createdAtMs = now;
                    r.dueDateMs = now + (30L * 24 * 60 * 60 * 1000); // 30 dias
                    r.synced = false;
                    
                    db.receivableDao().insert(r);
                }

                if (isAdded()) {
                    requireActivity().runOnUiThread(() -> {
                        Toast.makeText(requireContext(), getString(R.string.sale_success), Toast.LENGTH_SHORT).show();
                        cartItems.clear();
                        cartAdapter.notifyDataSetChanged();
                        updateCartTotals();
                        setCustomer(null);
                    });
                }
            } catch (Exception e) {
                if (isAdded()) {
                    requireActivity().runOnUiThread(() ->
                        Toast.makeText(requireContext(), getString(R.string.error_generic), Toast.LENGTH_SHORT).show()
                    );
                }
            }
        }).start();
    }
}

