import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;

/**
 * KalaCart - handmade marketplace desktop UI.
 * Keep Product.java, ProductCatalog.java and CartItem.java in the same project.
 */
public class KalaCart {
    private final ArrayList<CartItem> cartItems = new ArrayList<>();
    private final ArrayList<ArrayList<OrderItem>> completedOrders = new ArrayList<>();
    private final ArrayList<String> orderPaymentModes = new ArrayList<>();

    private JFrame frame;
    private JPanel contentPanel;
    private JPanel productGrid;
    private JTextField searchField;
    private JComboBox<String> categoryBox;
    private JLabel cartCountLabel;
    private JLabel pageTitle;

    private final Color ink = new Color(47, 37, 31);
    private final Color brown = new Color(105, 70, 49);
    private final Color brownDark = new Color(67, 43, 31);
    private final Color terracotta = new Color(174, 103, 75);
    private final Color cream = new Color(250, 247, 241);
    private final Color sand = new Color(237, 225, 208);
    private final Color pale = new Color(255, 253, 249);
    private final Color muted = new Color(133, 119, 107);
    private final Color line = new Color(229, 218, 205);

    public KalaCart() {
        SwingUtilities.invokeLater(this::createWindow);
    }

    private void createWindow() {
        frame = new JFrame("KalaCart | Handmade Marketplace");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1180, 800);
        frame.setMinimumSize(new Dimension(900, 650));
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(cream);

        frame.add(createTopBar(), BorderLayout.NORTH);
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(cream);
        frame.add(contentPanel, BorderLayout.CENTER);

        showHome();
        frame.setVisible(true);
    }

    private JPanel createTopBar() {
        JPanel bar = new JPanel(new BorderLayout(18, 0));
        bar.setBackground(pale);
        bar.setBorder(new EmptyBorder(17, 28, 17, 28));

        JPanel brand = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        brand.setOpaque(false);
        JLabel mark = new JLabel("✦");
        mark.setForeground(terracotta);
        mark.setFont(new Font("Serif", Font.BOLD, 28));
        JLabel logo = new JLabel("KalaCart");
        logo.setFont(new Font("Serif", Font.BOLD, 27));
        logo.setForeground(ink);
        brand.add(mark);
        brand.add(logo);

        JPanel nav = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        nav.setOpaque(false);
        nav.add(navButton("Home", e -> showHome()));
        nav.add(navButton("Shop", e -> showShop("All Categories")));
        nav.add(navButton("Our Story", e -> showStory()));
        nav.add(navButton("Orders", e -> showOrders()));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        JButton login = outlineButton("Log in");
        login.addActionListener(e -> loginUser());
        JButton register = solidButton("Create account");
        register.addActionListener(e -> registerUser());
        JButton cart = outlineButton("Cart");
        cartCountLabel = new JLabel("(" + cartQuantity() + ")");
        cartCountLabel.setForeground(brown);
        cart.addActionListener(e -> showCart());
        actions.add(login);
        actions.add(register);
        actions.add(cart);
        actions.add(cartCountLabel);

        bar.add(brand, BorderLayout.WEST);
        bar.add(nav, BorderLayout.CENTER);
        bar.add(actions, BorderLayout.EAST);
        bar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, line));
        return bar;
    }

    private JButton navButton(String text, ActionListener listener) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.PLAIN, 14));
        b.setForeground(ink);
        b.setBackground(pale);
        b.setBorder(new EmptyBorder(10, 14, 10, 14));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(listener);
        return b;
    }

    private JButton solidButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setForeground(Color.WHITE);
        b.setBackground(brownDark);
        b.setBorder(new EmptyBorder(12, 18, 12, 18));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton outlineButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setForeground(brownDark);
        b.setBackground(pale);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(line),
                new EmptyBorder(11, 16, 11, 16)));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void showHome() {
        JPanel page = new JPanel(new BorderLayout(0, 24));
        page.setBackground(cream);
        page.setBorder(new EmptyBorder(24, 30, 28, 30));

        page.add(createHero(), BorderLayout.NORTH);

        JPanel lower = new JPanel(new BorderLayout(0, 14));
        lower.setOpaque(false);
        JPanel titleRow = new JPanel(new BorderLayout());
        titleRow.setOpaque(false);
        JLabel title = sectionTitle("Shop by category");
        titleRow.add(title, BorderLayout.WEST);
        JButton viewAll = textButton("View all products  →");
        viewAll.addActionListener(e -> showShop("All Categories"));
        titleRow.add(viewAll, BorderLayout.EAST);

        JPanel categoryTiles = new JPanel(new GridLayout(1, 4, 14, 14));
        categoryTiles.setOpaque(false);
        categoryTiles.add(categoryTile("Pottery", "Clay, ceramics & décor", "◉"));
        categoryTiles.add(categoryTile("Handicrafts", "Crafted by local makers", "✧"));
        categoryTiles.add(categoryTile("Jewellery", "Small details, big beauty", "◇"));
        categoryTiles.add(categoryTile("Paintings", "Art for your space", "▧"));

        lower.add(titleRow, BorderLayout.NORTH);
        lower.add(categoryTiles, BorderLayout.CENTER);

        JPanel homeContent = new JPanel(new BorderLayout(0, 22));
        homeContent.setOpaque(false);
        homeContent.add(lower, BorderLayout.NORTH);
        homeContent.add(createFeaturedStrip(), BorderLayout.CENTER);

        page.add(homeContent, BorderLayout.CENTER);
        replaceContent(page);
    }

    private JPanel createHero() {
        RoundedPanel hero = new RoundedPanel(28, new Color(232, 216, 195));
        hero.setLayout(new GridLayout(1, 2, 20, 0));
        hero.setBorder(new EmptyBorder(35, 40, 35, 40));

        JPanel copy = new JPanel();
        copy.setOpaque(false);
        copy.setLayout(new BoxLayout(copy, BoxLayout.Y_AXIS));

        JLabel eyebrow = new JLabel("THE ART OF HANDMADE");
        eyebrow.setFont(new Font("SansSerif", Font.BOLD, 12));
        eyebrow.setForeground(terracotta);
        JLabel heading = new JLabel("<html>Discover<br>handmade treasures.</html>");
        heading.setFont(new Font("Serif", Font.BOLD, 38));
        heading.setForeground(ink);
        JLabel subtitle = new JLabel("<html>Beautiful things, made slowly<br>and thoughtfully by talented artisans.</html>");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 15));
        subtitle.setForeground(brown);
        JButton explore = solidButton("Explore the collection  →");
        explore.addActionListener(e -> showShop("All Categories"));

        copy.add(eyebrow);
        copy.add(Box.createVerticalStrut(13));
        copy.add(heading);
        copy.add(Box.createVerticalStrut(14));
        copy.add(subtitle);
        copy.add(Box.createVerticalStrut(22));
        copy.add(explore);

        RoundedPanel art = new RoundedPanel(22, new Color(216, 193, 165));
        art.setLayout(new GridBagLayout());
        JLabel artText = new JLabel("<html><div style='text-align:center'>✿<br><br><b>Made by hand</b><br><span style='font-size:12px'>Loved for a lifetime</span></div></html>");
        artText.setFont(new Font("Serif", Font.PLAIN, 32));
        artText.setForeground(brownDark);
        art.add(artText);

        hero.add(copy);
        hero.add(art);
        return hero;
    }

    private JPanel categoryTile(String category, String description, String symbol) {
        RoundedPanel tile = new RoundedPanel(18, pale);
        tile.setLayout(new BoxLayout(tile, BoxLayout.Y_AXIS));
        tile.setBorder(new EmptyBorder(18, 18, 18, 18));
        tile.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel icon = new JLabel(symbol);
        icon.setFont(new Font("Serif", Font.BOLD, 29));
        icon.setForeground(terracotta);
        icon.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel name = new JLabel(category);
        name.setFont(new Font("Serif", Font.BOLD, 18));
        name.setForeground(ink);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel desc = new JLabel("<html>" + description + "</html>");
        desc.setFont(new Font("SansSerif", Font.PLAIN, 12));
        desc.setForeground(muted);
        desc.setAlignmentX(Component.LEFT_ALIGNMENT);

        tile.add(icon);
        tile.add(Box.createVerticalStrut(10));
        tile.add(name);
        tile.add(Box.createVerticalStrut(6));
        tile.add(desc);
        tile.add(Box.createVerticalGlue());

        MouseAdapter open = new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { showShop(category); }
        };
        tile.addMouseListener(open);
        for (Component c : tile.getComponents()) c.addMouseListener(open);
        return tile;
    }

    private JPanel createFeaturedStrip() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setOpaque(false);
        JLabel heading = sectionTitle("A little something special");
        JLabel note = new JLabel("Find your next favourite handmade piece.");
        note.setFont(new Font("SansSerif", Font.PLAIN, 13));
        note.setForeground(muted);

        JPanel titleBox = new JPanel(new BorderLayout());
        titleBox.setOpaque(false);
        titleBox.add(heading, BorderLayout.WEST);
        titleBox.add(note, BorderLayout.EAST);

        JPanel cards = new JPanel(new GridLayout(1, 3, 14, 14));
        cards.setOpaque(false);
        ArrayList<Product> products = ProductCatalog.products;
        int count = Math.min(3, products.size());
        for (int i = 0; i < count; i++) cards.add(productCard(products.get(i)));
        if (count == 0) {
            JLabel empty = new JLabel("Add products to ProductCatalog.java to display featured items.");
            empty.setForeground(muted);
            cards.add(empty);
        }

        panel.add(titleBox, BorderLayout.NORTH);
        panel.add(cards, BorderLayout.CENTER);
        return panel;
    }

    private void showShop(String category) {
        JPanel page = new JPanel(new BorderLayout(18, 18));
        page.setBackground(cream);
        page.setBorder(new EmptyBorder(24, 30, 28, 30));

        JPanel header = new JPanel(new BorderLayout(14, 12));
        header.setOpaque(false);
        JPanel headingStack = new JPanel();
        headingStack.setOpaque(false);
        headingStack.setLayout(new BoxLayout(headingStack, BoxLayout.Y_AXIS));
        pageTitle = sectionTitle("The collection");
        JLabel subtitle = new JLabel("Thoughtfully made. Beautifully yours.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(muted);
        headingStack.add(pageTitle);
        headingStack.add(Box.createVerticalStrut(5));
        headingStack.add(subtitle);

        JPanel searchArea = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchArea.setOpaque(false);
        searchField = new JTextField(17);
        searchField.setPreferredSize(new Dimension(190, 38));
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(line), new EmptyBorder(8, 10, 8, 10)));
        categoryBox = new JComboBox<>(new String[]{
                "All Categories", "Pottery", "Handicrafts", "Jewellery", "Paintings"
        });
        categoryBox.setSelectedItem(category);
        categoryBox.setPreferredSize(new Dimension(150, 38));
        JButton search = solidButton("Search");
        JButton reset = outlineButton("Reset");
        searchArea.add(searchField);
        searchArea.add(categoryBox);
        searchArea.add(search);
        searchArea.add(reset);

        header.add(headingStack, BorderLayout.WEST);
        header.add(searchArea, BorderLayout.EAST);

        productGrid = new JPanel(new GridLayout(0, 3, 16, 16));
        productGrid.setBackground(cream);
        productGrid.setBorder(new EmptyBorder(2, 2, 10, 2));

        search.addActionListener(e -> filterProducts());
        searchField.addActionListener(e -> filterProducts());
        categoryBox.addActionListener(e -> {
            filterProducts();
        });
        reset.addActionListener(e -> {
            searchField.setText("");
            categoryBox.setSelectedItem("All Categories");
            filterProducts();
        });

        JPanel gridWrap = new JPanel(new BorderLayout());
        gridWrap.setOpaque(false);
        gridWrap.add(productGrid, BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(gridWrap);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(cream);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        page.add(header, BorderLayout.NORTH);
        page.add(scroll, BorderLayout.CENTER);
        replaceContent(page);
        filterProducts();
    }

    private void filterProducts() {
        if (productGrid == null || searchField == null || categoryBox == null) return;
        String query = searchField.getText().trim().toLowerCase(Locale.ROOT);
        String category = String.valueOf(categoryBox.getSelectedItem());

        productGrid.removeAll();
        int matches = 0;
        for (Product p : ProductCatalog.products) {
            boolean textMatch = p.getName().toLowerCase(Locale.ROOT).contains(query)
                    || p.getDescription().toLowerCase(Locale.ROOT).contains(query)
                    || p.getCategory().toLowerCase(Locale.ROOT).contains(query);
            boolean categoryMatch = category.equals("All Categories")
                    || p.getCategory().equalsIgnoreCase(category);
            if (textMatch && categoryMatch) {
                productGrid.add(productCard(p));
                matches++;
            }
        }
        if (matches == 0) {
            JPanel empty = new JPanel(new BorderLayout());
            empty.setOpaque(false);
            JLabel message = new JLabel("No products found. Try another search or category.", JLabel.CENTER);
            message.setForeground(muted);
            message.setFont(new Font("SansSerif", Font.PLAIN, 15));
            empty.add(message, BorderLayout.CENTER);
            productGrid.add(empty);
        }
        productGrid.revalidate();
        productGrid.repaint();
    }

    private JPanel productCard(Product p) {
        RoundedPanel card = new RoundedPanel(18, pale);
        card.setLayout(new BorderLayout(0, 12));
        card.setBorder(new EmptyBorder(14, 14, 14, 14));

        JPanel imageArea = new JPanel(new BorderLayout());
        imageArea.setBackground(sand);
        imageArea.setPreferredSize(new Dimension(220, 155));
        JLabel imageLabel = new JLabel("", JLabel.CENTER);
        ImageIcon image = loadImage(p.getImagePath(), 240, 155);
        if (image != null) imageLabel.setIcon(image);
        else {
            imageLabel.setText("Handmade ✦");
            imageLabel.setFont(new Font("Serif", Font.ITALIC, 20));
            imageLabel.setForeground(brown);
        }
        imageArea.add(imageLabel, BorderLayout.CENTER);

        JPanel details = new JPanel();
        details.setOpaque(false);
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        JLabel category = new JLabel(p.getCategory().toUpperCase(Locale.ROOT));
        category.setFont(new Font("SansSerif", Font.BOLD, 10));
        category.setForeground(terracotta);
        JLabel name = new JLabel(p.getName());
        name.setFont(new Font("Serif", Font.BOLD, 19));
        name.setForeground(ink);
        JLabel description = new JLabel("<html><div style='width:220px'>" + p.getDescription() + "</div></html>");
        description.setFont(new Font("SansSerif", Font.PLAIN, 12));
        description.setForeground(muted);
        JLabel price = new JLabel("₹ " + p.getPrice());
        price.setFont(new Font("SansSerif", Font.BOLD, 17));
        price.setForeground(brownDark);

        details.add(category);
        details.add(Box.createVerticalStrut(5));
        details.add(name);
        details.add(Box.createVerticalStrut(5));
        details.add(description);
        details.add(Box.createVerticalStrut(10));
        details.add(price);

        JButton add = solidButton("Add to bag  +");
        add.addActionListener(e -> addToCart(p));

        card.add(imageArea, BorderLayout.NORTH);
        card.add(details, BorderLayout.CENTER);
        card.add(add, BorderLayout.SOUTH);
        return card;
    }

    private ImageIcon loadImage(String path, int width, int height) {
        if (path == null || path.trim().isEmpty()) return null;
        File file = new File(path);
        if (!file.exists()) return null;
        ImageIcon original = new ImageIcon(path);
        Image scaled = original.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private void addToCart(Product product) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getId() == product.getId()) {
                item.setQuantity(item.getQuantity() + 1);
                updateCartCount();
                showCartFeedback(product, item.getQuantity(), true);
                return;
            }
        }
        cartItems.add(new CartItem(product, 1));
        updateCartCount();
        showCartFeedback(product, 1, false);
    }

    private void showCartFeedback(Product product, int quantity, boolean quantityUpdated) {
        JDialog dialog = new JDialog(frame, "KalaCart", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        RoundedPanel panel = new RoundedPanel(22, pale);
        panel.setLayout(new BorderLayout(18, 18));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(line),
                new EmptyBorder(22, 24, 20, 24)));

        JPanel message = new JPanel();
        message.setOpaque(false);
        message.setLayout(new BoxLayout(message, BoxLayout.Y_AXIS));
        JLabel heading = new JLabel(quantityUpdated ? "Bag updated" : "Added to your bag");
        heading.setFont(new Font("Serif", Font.BOLD, 24));
        heading.setForeground(ink);
        JLabel itemName = new JLabel(product.getName());
        itemName.setFont(new Font("SansSerif", Font.BOLD, 15));
        itemName.setForeground(brownDark);
        JLabel itemDetails = new JLabel("₹ " + product.getPrice() + "   ·   Quantity: " + quantity);
        itemDetails.setFont(new Font("SansSerif", Font.PLAIN, 13));
        itemDetails.setForeground(muted);
        message.add(heading);
        message.add(Box.createVerticalStrut(12));
        message.add(itemName);
        message.add(Box.createVerticalStrut(6));
        message.add(itemDetails);

        JPanel itemImagePanel = new JPanel(new BorderLayout());
        itemImagePanel.setBackground(sand);
        itemImagePanel.setPreferredSize(new Dimension(90, 90));
        JLabel imageLabel = new JLabel("", JLabel.CENTER);
        ImageIcon image = loadImage(product.getImagePath(), 90, 90);
        if (image != null) {
            imageLabel.setIcon(image);
        } else {
            imageLabel.setText("✦");
            imageLabel.setFont(new Font("Serif", Font.BOLD, 32));
            imageLabel.setForeground(terracotta);
        }
        itemImagePanel.add(imageLabel, BorderLayout.CENTER);

        JPanel details = new JPanel(new BorderLayout(18, 0));
        details.setOpaque(false);
        details.add(itemImagePanel, BorderLayout.WEST);
        details.add(message, BorderLayout.CENTER);
        panel.add(details, BorderLayout.CENTER);

        JButton continueShopping = outlineButton("Continue shopping");
        continueShopping.addActionListener(e -> dialog.dispose());
        JButton viewBag = solidButton("View bag");
        viewBag.addActionListener(e -> {
            dialog.dispose();
            showCart();
        });
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);
        actions.add(continueShopping);
        actions.add(viewBag);
        panel.add(actions, BorderLayout.SOUTH);

        dialog.setContentPane(panel);
        dialog.pack();
        dialog.setMinimumSize(new Dimension(430, 190));
        dialog.setLocationRelativeTo(frame);
        dialog.setVisible(true);
    }

    private void showCart() {
        JDialog dialog = new JDialog(frame, "Your shopping bag", true);
        dialog.setSize(650, 520);
        dialog.setLocationRelativeTo(frame);
        dialog.setLayout(new BorderLayout(12, 12));
        dialog.getContentPane().setBackground(cream);

        JPanel rows = new JPanel();
        rows.setBackground(cream);
        rows.setBorder(new EmptyBorder(18, 18, 18, 18));
        rows.setLayout(new BoxLayout(rows, BoxLayout.Y_AXIS));

        if (cartItems.isEmpty()) {
            JLabel empty = new JLabel("Your bag is waiting for something lovely.", JLabel.CENTER);
            empty.setForeground(muted);
            rows.add(empty);
        } else {
            for (CartItem item : new ArrayList<>(cartItems)) {
                JPanel row = new JPanel(new BorderLayout(12, 8));
                row.setBackground(pale);
                row.setBorder(new EmptyBorder(12, 14, 12, 14));
                JLabel name = new JLabel("<html><b>" + item.getProduct().getName()
                        + "</b><br>Qty: " + item.getQuantity() + " &nbsp; | &nbsp; ₹ "
                        + item.getTotal() + "</html>");
                name.setForeground(ink);
                JButton remove = outlineButton("Remove");
                remove.addActionListener(e -> {
                    cartItems.remove(item);
                    updateCartCount();
                    dialog.dispose();
                    showCart();
                });
                row.add(name, BorderLayout.CENTER);
                row.add(remove, BorderLayout.EAST);
                rows.add(row);
                rows.add(Box.createVerticalStrut(8));
            }
        }

        double total = cartTotal();
        JPanel bottom = new JPanel(new BorderLayout(10, 10));
        bottom.setBackground(pale);
        bottom.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel totalLabel = new JLabel("Total  ₹ " + String.format(Locale.US, "%.2f", total));
        totalLabel.setFont(new Font("Serif", Font.BOLD, 22));
        totalLabel.setForeground(ink);
        JButton checkout = solidButton("Place Order");
        checkout.addActionListener(e -> {
            dialog.dispose();
            checkout();
        });
        bottom.add(totalLabel, BorderLayout.WEST);
        bottom.add(checkout, BorderLayout.EAST);

        dialog.add(new JScrollPane(rows), BorderLayout.CENTER);
        dialog.add(bottom, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void checkout() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Your shopping bag is empty.");
            return;
        }

        JTextField name = new JTextField(20);
        JTextField phone = new JTextField(20);
        JTextArea address = new JTextArea(3, 20);
        address.setLineWrap(true);
        address.setWrapStyleWord(true);
        JComboBox<String> paymentMode = new JComboBox<>(
                new String[]{"Cash on Delivery", "UPI", "Credit / Debit Card"});
        JLabel validationMessage = new JLabel(" ");
        validationMessage.setForeground(new Color(170, 55, 45));
        boolean[] confirmed = {false};

        JDialog orderDialog = new JDialog(frame, "Place your order", true);
        orderDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel form = formPanel();
        form.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(formLabel("Full name"), gbc);
        gbc.gridx = 1;
        form.add(name, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(formLabel("Phone number"), gbc);
        gbc.gridx = 1;
        form.add(phone, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        form.add(formLabel("Delivery address"), gbc);
        gbc.gridx = 1;
        form.add(new JScrollPane(address), gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        form.add(formLabel("Payment mode"), gbc);
        gbc.gridx = 1;
        form.add(paymentMode, gbc);

        name.addActionListener(e -> phone.requestFocusInWindow());
        phone.addActionListener(e -> address.requestFocusInWindow());

        JButton cancel = outlineButton("Cancel");
        cancel.addActionListener(e -> orderDialog.dispose());
        JButton placeOrder = solidButton("Place Order");
        placeOrder.addActionListener(e -> {
            if (name.getText().trim().isEmpty()
                    || phone.getText().trim().isEmpty()
                    || address.getText().trim().isEmpty()) {
                validationMessage.setText("Please complete your name, phone number, and address.");
                return;
            }
            confirmed[0] = true;
            orderDialog.dispose();
        });

        JPanel footer = new JPanel(new BorderLayout(8, 8));
        footer.setBackground(cream);
        footer.setBorder(new EmptyBorder(0, 12, 12, 12));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(cancel);
        buttons.add(placeOrder);
        footer.add(validationMessage, BorderLayout.NORTH);
        footer.add(buttons, BorderLayout.SOUTH);

        orderDialog.setLayout(new BorderLayout());
        orderDialog.add(form, BorderLayout.CENTER);
        orderDialog.add(footer, BorderLayout.SOUTH);
        orderDialog.getRootPane().setDefaultButton(null);
        orderDialog.pack();
        orderDialog.setMinimumSize(new Dimension(420, 310));
        orderDialog.setLocationRelativeTo(frame);
        orderDialog.setVisible(true);
        if (!confirmed[0]) return;

        String selectedPaymentMode = String.valueOf(paymentMode.getSelectedItem());

        ArrayList<OrderItem> orderItems = new ArrayList<>();
        StringBuilder bill = new StringBuilder("KALACART — ORDER SUMMARY\n\n");
        for (CartItem item : cartItems) {
            orderItems.add(new OrderItem(
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getProduct().getPrice()));
            bill.append(item.getProduct().getName())
                    .append(" × ").append(item.getQuantity())
                    .append("    ₹ ").append(item.getTotal()).append('\n');
        }
        completedOrders.add(orderItems);
        orderPaymentModes.add(selectedPaymentMode);
        bill.append("\nTotal: ₹ ").append(String.format(Locale.US, "%.2f", cartTotal()));
        bill.append("\nPayment mode: ").append(selectedPaymentMode);
        bill.append("\nCustomer: ").append(name.getText().trim());
        bill.append("\nPhone: ").append(phone.getText().trim());
        bill.append("\nDelivery address: ").append(address.getText().trim());
        bill.append("\n\nThank you for supporting handmade artists!");
        showOrderSuccess(bill.toString());
        cartItems.clear();
        updateCartCount();
    }

    private void showOrderSuccess(String orderSummary) {
        JDialog dialog = new JDialog(frame, "Order placed", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setLayout(new BorderLayout(12, 12));
        dialog.getContentPane().setBackground(cream);

        JPanel header = new JPanel(new BorderLayout(14, 0));
        header.setBackground(pale);
        header.setBorder(new EmptyBorder(20, 22, 18, 22));
        JLabel check = new JLabel("✓", JLabel.CENTER);
        check.setFont(new Font("SansSerif", Font.BOLD, 30));
        check.setForeground(new Color(55, 125, 78));
        check.setPreferredSize(new Dimension(48, 48));
        JLabel successText = new JLabel(
                "<html><b>Order placed successfully!</b><br>"
                        + "<span style='font-size:12px'>Your order is confirmed. Thank you for shopping handmade.</span></html>");
        successText.setFont(new Font("Serif", Font.PLAIN, 20));
        successText.setForeground(ink);
        header.add(check, BorderLayout.WEST);
        header.add(successText, BorderLayout.CENTER);

        JTextArea area = new JTextArea(orderSummary);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        area.setBackground(cream);
        area.setBorder(new EmptyBorder(14, 16, 14, 16));
        JScrollPane summary = new JScrollPane(area);
        summary.setBorder(BorderFactory.createLineBorder(line));
        summary.getViewport().setBackground(cream);

        JButton done = solidButton("Done");
        done.addActionListener(e -> dialog.dispose());
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(pale);
        footer.setBorder(new EmptyBorder(10, 16, 10, 16));
        footer.add(done);

        dialog.add(header, BorderLayout.NORTH);
        dialog.add(summary, BorderLayout.CENTER);
        dialog.add(footer, BorderLayout.SOUTH);
        dialog.setSize(560, 500);
        dialog.setMinimumSize(new Dimension(480, 420));
        dialog.setLocationRelativeTo(frame);
        dialog.setVisible(true);
    }

    private double cartTotal() {
        double total = 0;
        for (CartItem item : cartItems) total += item.getTotal();
        return total;
    }

    private int cartQuantity() {
        int quantity = 0;
        for (CartItem item : cartItems) quantity += item.getQuantity();
        return quantity;
    }

    private void showOrders() {
        JDialog dialog = new JDialog(frame, "Your orders", true);
        dialog.setSize(650, 520);
        dialog.setLocationRelativeTo(frame);
        dialog.setLayout(new BorderLayout(12, 12));
        dialog.getContentPane().setBackground(cream);

        JPanel rows = new JPanel();
        rows.setBackground(cream);
        rows.setBorder(new EmptyBorder(18, 18, 18, 18));
        rows.setLayout(new BoxLayout(rows, BoxLayout.Y_AXIS));

        if (completedOrders.isEmpty()) {
            JLabel empty = new JLabel("You have no completed orders yet.", JLabel.CENTER);
            empty.setForeground(muted);
            rows.add(empty);
        } else {
            for (int i = completedOrders.size() - 1; i >= 0; i--) {
                ArrayList<OrderItem> orderItems = completedOrders.get(i);
                RoundedPanel order = new RoundedPanel(18, pale);
                order.setLayout(new BorderLayout(10, 8));
                order.setBorder(new EmptyBorder(12, 14, 12, 14));

                JLabel heading = new JLabel("Order #" + (i + 1));
                heading.setFont(new Font("Serif", Font.BOLD, 18));
                heading.setForeground(ink);
                order.add(heading, BorderLayout.NORTH);

                String paymentMode = i < orderPaymentModes.size()
                        ? orderPaymentModes.get(i) : "Not available";

                JPanel itemsPanel = new JPanel();
                itemsPanel.setOpaque(false);
                itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
                double orderTotal = 0;
                for (OrderItem item : orderItems) {
                    JLabel itemLabel = new JLabel("<html><b>" + item.getProductName()
                            + "</b> × " + item.getQuantity()
                            + " &nbsp; ₹ " + String.format(Locale.US, "%.2f", item.getUnitPrice())
                            + " each<br>Subtotal: ₹ "
                            + String.format(Locale.US, "%.2f", item.getTotal()) + "</html>");
                    itemLabel.setForeground(ink);
                    itemsPanel.add(itemLabel);
                    itemsPanel.add(Box.createVerticalStrut(6));
                    orderTotal += item.getTotal();
                }

                JLabel total = new JLabel("Total: ₹ "
                        + String.format(Locale.US, "%.2f", orderTotal));
                total.setFont(new Font("SansSerif", Font.BOLD, 14));
                total.setForeground(brownDark);
                itemsPanel.add(Box.createVerticalStrut(4));
                itemsPanel.add(total);
                JLabel payment = new JLabel("Payment mode: " + paymentMode);
                payment.setForeground(muted);
                itemsPanel.add(Box.createVerticalStrut(4));
                itemsPanel.add(payment);

                order.add(itemsPanel, BorderLayout.CENTER);
                rows.add(order);
                rows.add(Box.createVerticalStrut(12));
            }
        }

        dialog.add(new JScrollPane(rows), BorderLayout.CENTER);
        dialog.setVisible(true);
    }

    private void updateCartCount() {
        if (cartCountLabel != null) cartCountLabel.setText("(" + cartQuantity() + ")");
    }

    private void loginUser() {
        JTextField email = new JTextField(20);
        JPasswordField password = new JPasswordField(20);
        JPanel form = formPanel();
        form.add(formLabel("Email address"));
        form.add(email);
        form.add(formLabel("Password"));
        form.add(password);
        int result = JOptionPane.showConfirmDialog(frame, form, "Welcome back",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            if (email.getText().trim().isEmpty() || password.getPassword().length == 0) {
                JOptionPane.showMessageDialog(frame, "Please fill in both fields.");
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Demo login complete.\nConnect a database to verify real accounts.");
            }
        }
    }

    private void registerUser() {
        JTextField name = new JTextField(20);
        JTextField email = new JTextField(20);
        JPasswordField password = new JPasswordField(20);
        JPanel form = formPanel();
        form.add(formLabel("Your name"));
        form.add(name);
        form.add(formLabel("Email address"));
        form.add(email);
        form.add(formLabel("Create password"));
        form.add(password);
        int result = JOptionPane.showConfirmDialog(frame, form, "Create your KalaCart account",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            if (name.getText().trim().isEmpty() || email.getText().trim().isEmpty()
                    || password.getPassword().length == 0) {
                JOptionPane.showMessageDialog(frame, "Please complete all fields.");
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Registration form completed.\nConnect a database to save the account.");
            }
        }
    }

    private JPanel formPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.setBackground(cream);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));
        return panel;
    }

    private JLabel formLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(ink);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        return label;
    }

    private void showStory() {
        JPanel story = new JPanel(new GridBagLayout());
        story.setBackground(cream);
        RoundedPanel card = new RoundedPanel(24, pale);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(40, 50, 40, 50));
        JLabel title = sectionTitle("Every craft tells a story");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel text = new JLabel("<html><div style='text-align:center;width:520px'>KalaCart celebrates handmade art, thoughtful design and the people behind every creation. Discover unique pieces made with patience, skill and heart — and support local makers with every purchase.</div></html>");
        text.setFont(new Font("SansSerif", Font.PLAIN, 15));
        text.setForeground(muted);
        text.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton shop = solidButton("Shop handmade  →");
        shop.setAlignmentX(Component.CENTER_ALIGNMENT);
        shop.addActionListener(e -> showShop("All Categories"));
        card.add(title);
        card.add(Box.createVerticalStrut(20));
        card.add(text);
        card.add(Box.createVerticalStrut(25));
        card.add(shop);
        story.add(card);
        replaceContent(story);
    }

    private JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Serif", Font.BOLD, 27));
        label.setForeground(ink);
        return label;
    }

    private JButton textButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setForeground(terracotta);
        b.setBackground(cream);
        b.setBorder(new EmptyBorder(8, 10, 8, 10));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void replaceContent(Component component) {
        contentPanel.removeAll();
        contentPanel.add(component, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /** A simple rounded panel, painted without external libraries. */
    private static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color fill;

        RoundedPanel(int radius, Color fill) {
            this.radius = radius;
            this.fill = fill;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        new KalaCart();
    }
}
